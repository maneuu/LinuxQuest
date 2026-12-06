package br.com.linuxquest.app.di

import androidx.room.Room
import br.com.linuxquest.app.data.local.AppDatabase
import br.com.linuxquest.app.data.remote.FirestoreProvider
import br.com.linuxquest.app.data.remote.api.RetrofitProvider
import br.com.linuxquest.app.data.repository.AchievementRepository
import br.com.linuxquest.app.data.repository.AuthRepository
import br.com.linuxquest.app.data.repository.CommandRepository
import br.com.linuxquest.app.data.repository.DictionaryRepository
import br.com.linuxquest.app.data.repository.LessonRepository
import br.com.linuxquest.app.data.repository.LevelRepository
import br.com.linuxquest.app.data.repository.MissionRepository
import br.com.linuxquest.app.data.repository.NoteRepository
import br.com.linuxquest.app.data.repository.ProgressRepository
import br.com.linuxquest.app.ui.screens.command.CommandDetailViewModel
import br.com.linuxquest.app.ui.screens.dictionary.DictionaryViewModel
import br.com.linuxquest.app.ui.screens.mission.MissionViewModel
import br.com.linuxquest.app.ui.screens.profile.AuthViewModel
import br.com.linuxquest.app.ui.screens.profile.NotesViewModel
import br.com.linuxquest.app.ui.screens.profile.ProfileViewModel
import br.com.linuxquest.app.ui.screens.progress.ProgressViewModel
import br.com.linuxquest.app.ui.screens.track.TrackViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    // Provedores remotos (Firebase e Retrofit)
    single { FirestoreProvider.db }
    single { RetrofitProvider.mankierApi }

    // Room Local Database & DAO
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "linuxquest_database"
        ).fallbackToDestructiveMigration().build()
    }
    single { get<AppDatabase>().noteDao() }

    // Repositórios (Singletons)
    singleOf(::LevelRepository)
    singleOf(::LessonRepository)
    singleOf(::MissionRepository)
    singleOf(::CommandRepository)
    singleOf(::AchievementRepository)
    singleOf(::DictionaryRepository)
    singleOf(::AuthRepository)
    singleOf(::ProgressRepository)
    singleOf(::NoteRepository)

    // ViewModels
    viewModelOf(::TrackViewModel)
    viewModelOf(::MissionViewModel)
    viewModelOf(::DictionaryViewModel)
    viewModel { CommandDetailViewModel(pageId = get(), repository = get()) }
    viewModelOf(::ProgressViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::AuthViewModel)
    viewModelOf(::NotesViewModel)
}
