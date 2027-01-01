package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppPreferences
import com.example.data.local.MathOfMextDatabase
import com.example.data.repository.LearningRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {
    private lateinit var db: MathOfMextDatabase
    private lateinit var repository: LearningRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, MathOfMextDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = LearningRepository(db, AppPreferences(context))
    }

    @After
    fun tearDown() {
        db.close()
    }

    // Renommé le 31/12/2026 : fusion du plan "Maths" avec la vision long terme "ALL MIGHT
    // ACADEMY" — le produit concret devient "Mathematics Infinite", la plateforme/marque
    // au-dessus devient "ALL MIGHT ACADEMY" (BGS reste le vrai studio de développement).
    @Test
    fun appResources_matchMathematicsInfiniteIdentity() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Mathematics Infinite", context.getString(R.string.app_name))
        assertEquals("MATHEMATICS INFINITE", context.getString(R.string.brand_title))
        assertEquals("ALL MIGHT ACADEMY", context.getString(R.string.brand_academy))
        assertEquals("BLIZZARD GAME STUDIO", context.getString(R.string.brand_studio))
        assertEquals("BY MULAMI", context.getString(R.string.brand_author))
    }

    @Test
    fun offlineDatabase_seedsAll24ModulesAndDefaultAvatars() = runTest {
        repository.ensureSeeded()
        val modules = repository.modules.first()
        val avatars = repository.avatars.first()
        // 24 modules: les 21 modules d'origine + MOD_21 (Formes géométriques de base) et
        // MOD_22 (Vecteurs), ajoutés lors de la 1ère reconstruction "Zéro Absolu → Plus Ultra",
        // + MOD_23 (Logique et raisonnement), relocalisé depuis l'ancien MOD_00 le 30/12/2026.
        assertEquals(24, modules.size)
        assertTrue(avatars.size >= 3)
        assertEquals("AVAILABLE", modules.first { it.id == "MOD_00" }.masteryStatus)
        assertEquals("LOCKED", modules.first { it.id == "MOD_01" }.masteryStatus)
    }
}
