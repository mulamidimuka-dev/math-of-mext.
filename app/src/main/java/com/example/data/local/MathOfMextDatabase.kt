package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ModuleEntity::class,
        ChapterEntity::class,
        LessonEntity::class,
        ActivityEntity::class,
        AttemptEntity::class,
        DiagnosticResultEntity::class,
        ChatMessageEntity::class,
        AvatarProfileEntity::class,
        UserStatsEntity::class
    ],
    version = 4, // v4 (31/12/2026): réforme "Programme du jour" — LessonEntity gagne programDay/
    // programWeek/programMonth/dayLabelFr (calendrier Mois 1 en cours de construction) et
    // UserStatsEntity gagne lastStreakEpochDay (le champ dailyStreak existait déjà mais n'était
    // jamais mis à jour). fallbackToDestructiveMigration réinitialise la base locale pour reseeder
    // ce nouveau contenu (sans ce bump, une base déjà seedée garderait l'ancien schéma/contenu
    // malgré la mise à jour de l'APK, car ensureSeeded() ne reseed que si la base est vide).
    exportSchema = false
)
abstract class MathOfMextDatabase : RoomDatabase() {
    abstract fun moduleDao(): ModuleDao
    abstract fun chapterDao(): ChapterDao
    abstract fun lessonDao(): LessonDao
    abstract fun activityDao(): ActivityDao
    abstract fun attemptDao(): AttemptDao
    abstract fun diagnosticDao(): DiagnosticDao
    abstract fun chatDao(): ChatDao
    abstract fun avatarDao(): AvatarDao
    abstract fun userStatsDao(): UserStatsDao

    companion object {
        @Volatile
        private var instance: MathOfMextDatabase? = null

        fun getInstance(context: Context): MathOfMextDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    MathOfMextDatabase::class.java,
                    "math_of_mext_v3.db"
                ).fallbackToDestructiveMigration(true)
                    .build()
                    .also { instance = it }
            }
    }
}
