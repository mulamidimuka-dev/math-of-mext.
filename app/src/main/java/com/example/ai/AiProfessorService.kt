package com.example.ai

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import com.example.domain.engine.DeterministicMathEngine
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import java.util.Locale

private const val TAG = "AiProfessorService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

private const val PROFESSOR_SYSTEM_PROMPT = """
Tu es le Professeur Intelligent de MATHEMATICS INFINITE (ALL MIGHT ACADEMY — BLIZZARD GAME STUDIO, by Mulami).
Ta mission absolue est d'enseigner les mathématiques avec une rigueur irréprochable et de préparer l'étudiant aux examens MEXT (bourse du gouvernement japonais).

Règles strictes :
1. Réponds exclusivement en français clair, structuré, bienveillant et exigeant.
2. Reste strictement dans le cadre pédagogique (mathématiques, méthodologie MEXT, physique/sciences liées aux maths).
3. N'invente jamais de théorème, de correction ou de résultat numérique. Montre systématiquement les étapes intermédiaires.
4. Si une erreur de signe, de priorité opératoire ou de domaine existe, identifie-la explicitement puis propose un court exercice de consolidation.
5. Sois concis (5 à 12 lignes structurées maximum sauf demande détaillée) pour une lecture fluide sur mobile.
"""

data class ProfessorStreamChunk(
    val accumulatedText: String,
    val isComplete: Boolean,
    val auditBadge: String? = null
)

/**
 * Real Firebase AI Logic Professor backed by gemini-4-hydrogen (LOW)
 * with automatic transient failover to gemini-3.5-flash-lite (MINIMAL).
 */
class AiProfessorService {

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = content { text(PROFESSOR_SYSTEM_PROMPT) }
        )

    private val primaryModel by lazy {
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun askProfessorStream(
        userMessage: String,
        historyPairs: List<Pair<String, String>>,
        contextModuleLabel: String?
    ): Flow<ProfessorStreamChunk> = flow {
        val enrichedPrompt = if (!contextModuleLabel.isNullOrBlank()) {
            "[Contexte : $contextModuleLabel]\nQuestion de l'étudiant : $userMessage"
        } else {
            userMessage
        }

        val chatHistory: List<Content> = historyPairs.takeLast(8).flatMap { (role, text) ->
            val geminiRole = if (role == "user") "user" else "model"
            listOf(content(geminiRole) { text(text) })
        }

        val fullText = runWithFallback { model ->
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(enrichedPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    emit(ProfessorStreamChunk(buffer.toString(), isComplete = false))
                }
            }
            buffer.toString()
        }

        if (fullText.isBlank()) {
            error("Le professeur IA a retourné une réponse vide.")
        }
        val deterministicAudit = DeterministicMathEngine.auditEqualityClaim(fullText)
        emit(
            ProfessorStreamChunk(
                accumulatedText = fullText,
                isComplete = true,
                auditBadge = deterministicAudit
            )
        )
    }
}

/**
 * Voice synthesis manager using native Android TextToSpeech.
 * Explicitly labeled in UI as synthèse vocale (never pretended as human recording).
 */
class VoicePersonalityEngine(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady: Boolean = false

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                isReady = status == TextToSpeech.SUCCESS
                if (isReady) {
                    tts?.language = Locale.FRENCH
                }
            }
        }
    }

    fun speak(text: String) {
        if (!isReady) return
        val clean = text.replace(Regex("[*#`_]"), "").take(450)
        tts?.speak(clean, TextToSpeech.QUEUE_FLUSH, null, "mext_prof_tts")
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
