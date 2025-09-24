package it.bereadysoftware.assistant.android.settings

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import it.bereadysoftware.assistant.android.settings.developer.DeveloperSettingsPresenter
import it.bereadysoftware.assistant.android.settings.developer.DeveloperSettingsPresenterImpl
import it.bereadysoftware.assistant.android.settings.server.ServerSettingsPresenter
import it.bereadysoftware.assistant.android.settings.server.ServerSettingsPresenterImpl

@Module
@InstallIn(ActivityComponent::class)
abstract class SettingsModule {

    @Binds
    abstract fun developerSettingsPresenter(
        developerSettingsPresenterImpl: DeveloperSettingsPresenterImpl,
    ): DeveloperSettingsPresenter

    @Binds
    abstract fun serverSettingsPresenter(
        serverSettingsPresenterImpl: ServerSettingsPresenterImpl,
    ): ServerSettingsPresenter

    @Binds
    abstract fun settingsPresenter(settingsPresenterImpl: SettingsPresenterImpl): SettingsPresenter
}
