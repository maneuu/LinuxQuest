package br.com.linuxquest.app

import android.app.Application
import br.com.linuxquest.app.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class LinuxQuestApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@LinuxQuestApplication)
            modules(appModule)
        }
    }
}
