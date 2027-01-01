package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "modules")
data class ModuleEntity(
    @PrimaryKey val id: String,
    val number: Int,
    val code: String,
    val titleFr: String,
    val subtitleFr: String,
    val prerequisitesCsv: String, // e.g. "MOD_00,MOD_01"
    val masteryStatus: String,    // MasteryStatus name
    val accuracy: Float = 0f,
    val comprehension: Float = 0f,
    val autonomy: Float = 0f,
    val application: Float = 0f,
    val stability: Float = 0f,
    val completedLessons: Int = 0,
    val totalLessons: Int = 0,
    val estimatedMinutes: Int = 45,
    val isMextCore: Boolean = false,
    val phase: Int = 0, // 0 = Zéro absolu, 1 = Bases de tout (8 piliers MEXT), 2 = Maîtrise MEXT réelle
    // True pedagogical display/progression order (0..22). Distinct from `number`/`code` (which stay
    // fixed as MOD_21/MOD_22 to avoid renumbering already-shipped modules). ALWAYS use this field to
    // sort or decide "what comes next" — never `number`, which is just the module's fixed label.
    val sequenceOrder: Int = number
)

@Entity(
    tableName = "chapters",
    foreignKeys = [
        ForeignKey(
            entity = ModuleEntity::class,
            parentColumns = ["id"],
            childColumns = ["moduleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("moduleId")]
)
data class ChapterEntity(
    @PrimaryKey val id: String,
    val moduleId: String,
    val orderIndex: Int,
    val titleFr: String,
    val summaryFr: String
)

@Entity(
    tableName = "lessons",
    foreignKeys = [
        ForeignKey(
            entity = ChapterEntity::class,
            parentColumns = ["id"],
            childColumns = ["chapterId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("chapterId"), Index("moduleId")]
)
data class LessonEntity(
    @PrimaryKey val id: String,
    val chapterId: String,
    val moduleId: String,
    val orderIndex: Int,
    val titleFr: String,
    // 11 mandatory pedagogical stages
    val introductionFr: String,
    val objectiveFr: String,
    val explanationFr: String,
    val illustratedExampleFr: String,
    val interactiveDemoPromptFr: String,
    val interactiveDemoFormula: String,
    val guidedExerciseFr: String,
    val guidedSolutionFr: String,
    val independentExerciseFr: String,
    val detailedCorrectionFr: String,
    val evaluationSummaryFr: String,
    val summaryFr: String,
    val revisionTipFr: String,
    val masteryStatus: String = "LOCKED",
    val lastScore: Float = 0f,
    // Ajout du 31/12/2026 — "Programme du jour" (réforme façon Brilliant/Duolingo) : quand
    // programDay > 0, cette leçon fait partie du parcours calendaire jour par jour (Mois 1 en
    // cours de construction). 0 = leçon non encore programmée dans le calendrier (ancien système
    // par module uniquement, toujours valable en parallèle).
    val programDay: Int = 0,
    val programWeek: Int = 0,
    val programMonth: Int = 0,
    val dayLabelFr: String = ""
)

@Entity(
    tableName = "activities",
    foreignKeys = [
        ForeignKey(
            entity = LessonEntity::class,
            parentColumns = ["id"],
            childColumns = ["lessonId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("lessonId"), Index("moduleId")]
)
data class ActivityEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val moduleId: String,
    val orderIndex: Int,
    val type: String,          // ActivityType name
    val promptFr: String,
    val optionsCsv: String,    // pipe-delimited options for MCQ/ordering/matching
    val expectedAnswer: String,
    val explanationFr: String,
    val hintFr: String,
    val timeLimitSeconds: Int = 0
)

@Entity(tableName = "attempts")
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lessonId: String,
    val moduleId: String,
    val activityId: String,
    val userAnswer: String,
    val isCorrect: Boolean,
    val usedHint: Boolean,
    val durationSeconds: Int,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "diagnostic_results")
data class DiagnosticResultEntity(
    @PrimaryKey val topicName: String,
    val isCorrect: Boolean,
    val isFundamental: Boolean,
    val userAnswer: String,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val role: String, // "user" | "professor" | "system"
    val contentFr: String,
    val mood: String = "CALM",
    val verifiedBadge: String? = null,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "avatar_profiles")
data class AvatarProfileEntity(
    @PrimaryKey val id: String,
    val displayName: String,
    val archetype: String,   // "Masculin" | "Féminin" | "Neutre"
    val hairStyle: String,
    val accentColorHex: String,
    val outfitName: String,
    val accessory: String,
    val pose: String,
    val expression: String,
    val isSelected: Boolean = false
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    // Strictly Game/RPG progression (cannot unlock academic chapters)
    val xp: Int = 0,
    val rpgLevel: Int = 1,
    val rpgTitle: String = "Apprenti des Nombres",
    val dailyStreak: Int = 1,
    val totalCorrectAnswers: Int = 0,
    val totalExercisesCompleted: Int = 0,
    val mockExamsPassed: Int = 0,
    val lastSyncTimestampMs: Long = 0L,
    val pendingSyncEvents: Int = 0,
    // Ajout du 31/12/2026 : `dailyStreak` existait déjà mais n'était jamais mis à jour nulle part
    // dans le code (champ mort depuis la génération AI Studio). Il est maintenant réellement
    // incrémenté (LearningRepository.recordAttempt) à chaque jour calendaire où une activité du
    // "Programme du jour" est pratiquée ; ce champ retient le dernier jour (epoch day) compté.
    val lastStreakEpochDay: Long = 0L,
    // Dernier jour du "Programme du jour" réellement terminé (dernière activité de la leçon
    // répondue correctement) — pilote le verrouillage linéaire des jours dans l'écran Programme.
    val lastCompletedProgramDay: Int = 0
)
