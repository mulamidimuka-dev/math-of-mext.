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
    version = 3, // v3 (30/12/2026): contenu "Zéro Absolu" corrigé (MOD_00 = vrai niveau 0 : compter/
    // comparer ; MOD_01/MOD_02 scindés pour partir de zéro) + nouveau MOD_23 (logique relocalisée
    // depuis l'ancien MOD_00). fallbackToDestructiveMigration réinitialise la base locale pour que
    // ce nouveau contenu soit bien reseedé (sans ce bump, une base déjà seedée en v2 garderait
    // l'ancien contenu malgré la mise à jour de l'APK, car ensureSeeded() ne reseed que si vide).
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
