package com.karunada.vanya

import android.app.Application
import androidx.preference.PreferenceManager
import androidx.room.Room
import com.karunada.vanya.data.local.AppDatabase
import com.karunada.vanya.data.repository.WikiRepository
import org.osmdroid.config.Configuration

class VanyaApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Initialize OpenStreetMap configuration
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))
        // Set a custom User-Agent to avoid being blocked by OSM servers
        Configuration.getInstance().userAgentValue = packageName
    }

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "vanya_database"
        ).fallbackToDestructiveMigration().build()
    }

    val wikiRepository: WikiRepository by lazy {
        WikiRepository(database.wildlifeDao())
    }
}
