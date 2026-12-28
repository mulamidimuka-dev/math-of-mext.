package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiProfessorService
import com.example.ai.VoicePersonalityEngine
import com.example.data.local.AppPreferences
import com.example.data.local.ChatMessageEntity
import com.example.data.local.MathOfMextDatabase
import com.example.data.repository.LearningRepository
import com.example.domain.model.ProfessorMood
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "ProfessorViewModel"

sealed interface ProfessorUiState {
    data object Idle : ProfessorUiState
    data object Loading : ProfessorUiState
    data class Streaming(val partialText: String) : ProfessorUiState
    data class Error(val messageFr: String) : ProfessorUiState
}

class ProfessorViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LearningRepository(
        MathOfMextDatabase.getInstance(application),
        AppPreferences(application)
    )
    private val aiService = AiProfessorService()
    private val voiceEngine = VoicePersonalityEngine(application)

    val messages: StateFlow<List<ChatMessageEntity>> = repository.chatMessages
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _aiState = MutableStateFlow<ProfessorUiState>(ProfessorUiState.Idle)
    val aiState: StateFlow<ProfessorUiState> = _aiState.asStateFlow()

    private val _mood = MutableStateFlow(ProfessorMood.CALM)
    val mood: StateFlow<ProfessorMood> = _mood.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    fun sendQuestion(
        question: String,
        contextModuleLabel: String? = null,
        speakResponse: Boolean = false
    ) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || _aiState.value is ProfessorUiState.Loading || _aiState.value is ProfessorUiState.Streaming) {
            return
        }

        val priorHistory = messages.value.map { it.role to it.contentFr }

        viewModelScope.launch {
            _aiState.value = ProfessorUiState.Loading
            _mood.value = ProfessorMood.ANALYTICAL
            repository.insertChatMessage(role = "user", contentFr = trimmed)

            try {
                var finalContent = ""
                var auditBadge: String? = null

                aiService.askProfessorStream(
                    userMessage = trimmed,
                    historyPairs = priorHistory,
                    contextModuleLabel = contextModuleLabel
                ).collect { chunk ->
                    if (chunk.accumulatedText.isNotBlank()) {
                        _aiState.value = ProfessorUiState.Streaming(chunk.accumulatedText)
                        finalContent = chunk.accumulatedText
                        auditBadge = chunk.auditBadge
                    }
                }

                if (finalContent.isNotBlank()) {
                    val moodResolved = if (auditBadge?.startsWith("Alerte") == true) {
                        ProfessorMood.FOCUSED
                    } else {
                        ProfessorMood.ENCOURAGING
                    }
                    _mood.value = moodResolved
                    repository.insertChatMessage(
                        role = "professor",
                        contentFr = finalContent,
                        mood = moodResolved.name,
                        verifiedBadge = auditBadge
                    )
                    _aiState.value = ProfessorUiState.Idle
                    if (speakResponse) {
                        voiceEngine.speak(finalContent)
                        _isSpeaking.value = true
                    }
                } else {
                    _aiState.value = ProfessorUiState.Error("Le professeur IA n’a renvoyé aucun texte. Veuillez réessayer.")
                    _mood.value = ProfessorMood.FOCUSED
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Professor request timed out", e)
                _aiState.value = ProfessorUiState.Error("Délai dépassé : vérifiez votre connexion et réessayez.")
                _mood.value = ProfessorMood.FOCUSED
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Professor inference failed", e)
                _aiState.value = ProfessorUiState.Error(
                    e.localizedMessage ?: "Impossible de contacter le Professeur IA (vérifiez la connexion réseau)."
                )
                _mood.value = ProfessorMood.FOCUSED
            }
        }
    }

    fun speakMessage(text: String) {
        voiceEngine.speak(text)
        _isSpeaking.value = true
    }

    fun stopSpeaking() {
        voiceEngine.stop()
        _isSpeaking.value = false
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearChatHistory()
            _aiState.value = ProfessorUiState.Idle
        }
    }

    fun dismissError() {
        _aiState.value = ProfessorUiState.Idle
    }

    override fun onCleared() {
        voiceEngine.shutdown()
        super.onCleared()
    }
}
