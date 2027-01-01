package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ModuleDao {
    // Ordered by sequenceOrder (true pedagogical order), NOT by `number`: MOD_21/MOD_22 were inserted
    // later with number=21/22 to avoid renumbering, so sorting by `number` would wrongly push them to
    // the very end of the list instead of their real place in the Zéro Absolu → Plus Ultra path.
    @Query("SELECT * FROM modules ORDER BY sequenceOrder ASC")
    fun observeAll(): Flow<List<ModuleEntity>>

    @Query("SELECT * FROM modules ORDER BY sequenceOrder ASC")
    suspend fun getAll(): List<ModuleEntity>

    @Query("SELECT * FROM modules WHERE id = :id")
    fun observeById(id: String): Flow<ModuleEntity?>

    @Query("SELECT * FROM modules WHERE id = :id")
    suspend fun getById(id: String): ModuleEntity?

    @Query("SELECT COUNT(*) FROM modules")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(modules: List<ModuleEntity>)

    @Update
    suspend fun update(module: ModuleEntity)
}

@Dao
interface ChapterDao {
    @Query("SELECT * FROM chapters WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    fun observeByModule(moduleId: String): Flow<List<ChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(chapters: List<ChapterEntity>)
}

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    fun observeByModule(moduleId: String): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    suspend fun getByModule(moduleId: String): List<LessonEntity>

    @Query("SELECT * FROM lessons WHERE id = :lessonId")
    fun observeById(lessonId: String): Flow<LessonEntity?>

    @Query("SELECT * FROM lessons WHERE id = :lessonId")
    suspend fun getById(lessonId: String): LessonEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lessons: List<LessonEntity>)

    @Update
    suspend fun update(lesson: LessonEntity)

    @Query("SELECT COUNT(*) FROM lessons WHERE moduleId = :moduleId AND (masteryStatus = 'MASTERED' OR masteryStatus = 'CONSOLIDATED')")
    suspend fun countMasteredInModule(moduleId: String): Int

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun countAll(): Int

    // "Programme du jour" (31/12/2026) : le vrai calendrier jour par jour, indépendant du
    // classement par module. programDay > 0 = leçon affectée à un jour précis du parcours.
    @Query("SELECT * FROM lessons WHERE programDay > 0 ORDER BY programDay ASC")
    fun observeDailyProgram(): Flow<List<LessonEntity>>
}

@Dao
interface ActivityDao {
    @Query("SELECT * FROM activities WHERE lessonId = :lessonId ORDER BY orderIndex ASC")
    fun observeByLesson(lessonId: String): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities WHERE lessonId = :lessonId ORDER BY orderIndex ASC")
    suspend fun getByLesson(lessonId: String): List<ActivityEntity>

    @Query("SELECT * FROM activities WHERE moduleId = :moduleId ORDER BY orderIndex ASC")
    suspend fun getByModule(moduleId: String): List<ActivityEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(activities: List<ActivityEntity>)
}

@Dao
interface AttemptDao {
    @Query("SELECT * FROM attempts WHERE moduleId = :moduleId ORDER BY timestampMs DESC")
    suspend fun getByModule(moduleId: String): List<AttemptEntity>

    @Query("SELECT * FROM attempts ORDER BY timestampMs DESC LIMIT 50")
    fun observeRecent(): Flow<List<AttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attempt: AttemptEntity)

    @Query("DELETE FROM attempts")
    suspend fun clearAll()
}

@Dao
interface DiagnosticDao {
    @Query("SELECT * FROM diagnostic_results")
    fun observeAll(): Flow<List<DiagnosticResultEntity>>

    @Query("SELECT * FROM diagnostic_results")
    suspend fun getAll(): List<DiagnosticResultEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(results: List<DiagnosticResultEntity>)

    @Query("DELETE FROM diagnostic_results")
    suspend fun clear()
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun observeAll(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: ChatMessageEntity)

    @Query("DELETE FROM chat_messages")
    suspend fun clear()
}

@Dao
interface AvatarDao {
    @Query("SELECT * FROM avatar_profiles")
    fun observeAll(): Flow<List<AvatarProfileEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: AvatarProfileEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(profiles: List<AvatarProfileEntity>)

    @Query("UPDATE avatar_profiles SET isSelected = (id = :id)")
    suspend fun select(id: String)

    @Query("SELECT COUNT(*) FROM avatar_profiles")
    suspend fun count(): Int
}

@Dao
interface UserStatsDao {
    @Query("SELECT * FROM user_stats WHERE id = 1")
    fun observe(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1")
    suspend fun get(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(stats: UserStatsEntity)
}
