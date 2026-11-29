package com.practicum.playlist_maker.creator

import android.app.Application
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import com.practicum.playlist_maker.di.dataModule
import com.practicum.playlist_maker.di.interactorModule
import com.practicum.playlist_maker.di.repositoryModule
import com.practicum.playlist_maker.di.viewModelModule
import com.practicum.playlist_maker.settings.domain.SettingsInteractor
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.android.ext.android.inject

class App : Application() {

    private val settingsInteractor: SettingsInteractor by inject()

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                dataModule,
                interactorModule,
                repositoryModule,
                viewModelModule
            )
        }

        val darkTheme = settingsInteractor.getThemeSettings().darkTheme

        AppCompatDelegate.setDefaultNightMode(
            if (darkTheme) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
        )
    }

}