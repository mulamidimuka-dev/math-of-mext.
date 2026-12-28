package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.PerformanceTier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.mextDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "math_of_mext_prefs"
)

data class AppPreferencesState(
    val onboardingCompleted: Boolean = false,
    val diagnosticCompleted: Boolean = false,
    val diagnosticLevelFr: String = "Non évalué",
    val performanceTier: PerformanceTier = PerformanceTier.STANDARD,
    val voiceEnabled: Boolean = true,
    val offlinePackDownloaded: Boolean = true,
    val studentName: String = "Étudiant MEXT"
)

class AppPreferences(private val context: Context) {
    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val DIAGNOSTIC_COMPLETED = booleanPreferencesKey("diagnostic_completed")
        val DIAGNOSTIC_LEVEL = stringPreferencesKey("diagnostic_level_fr")
        val PERFORMANCE_TIER = stringPreferencesKey("performance_tier")
        val VOICE_ENABLED = booleanPreferencesKey("voice_enabled")
        val OFFLINE_PACK = booleanPreferencesKey("offline_pack_downloaded")
        val STUDENT_NAME = stringPreferencesKey("student_name")
    }

    val state: Flow<AppPreferencesState> = context.mextDataStore.data.map { prefs ->
        val tierName = prefs[Keys.PERFORMANCE_TIER] ?: PerformanceTier.STANDARD.name
        val tier = runCatching { PerformanceTier.valueOf(tierName) }
            .getOrDefault(PerformanceTier.STANDARD)
        AppPreferencesState(
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            diagnosticCompleted = prefs[Keys.DIAGNOSTIC_COMPLETED] ?: false,
            diagnosticLevelFr = prefs[Keys.DIAGNOSTIC_LEVEL] ?: "Non évalué",
            performanceTier = tier,
            voiceEnabled = prefs[Keys.VOICE_ENABLED] ?: true,
            offlinePackDownloaded = prefs[Keys.OFFLINE_PACK] ?: true,
            studentName = prefs[Keys.STUDENT_NAME] ?: "Étudiant MEXT"
        )
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.mextDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun setDiagnosticResult(completed: Boolean, levelFr: String) {
        context.mextDataStore.edit {
            it[Keys.DIAGNOSTIC_COMPLETED] = completed
            it[Keys.DIAGNOSTIC_LEVEL] = levelFr
        }
    }

    suspend fun setPerformanceTier(tier: PerformanceTier) {
        context.mextDataStore.edit { it[Keys.PERFORMANCE_TIER] = tier.name }
    }

    suspend fun setVoiceEnabled(enabled: Boolean) {
        context.mextDataStore.edit { it[Keys.VOICE_ENABLED] = enabled }
    }

    suspend fun setStudentName(name: String) {
        context.mextDataStore.edit { it[Keys.STUDENT_NAME] = name.trim().ifBlank { "Étudiant MEXT" } }
    }
}
