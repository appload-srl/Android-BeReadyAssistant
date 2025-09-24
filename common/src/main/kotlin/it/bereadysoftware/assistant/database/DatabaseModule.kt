package it.bereadysoftware.assistant.database

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import it.bereadysoftware.assistant.database.authentication.AuthenticationDao
import it.bereadysoftware.assistant.database.location.LocationHistoryDao
import it.bereadysoftware.assistant.database.notification.NotificationDao
import it.bereadysoftware.assistant.database.qs.TileDao
import it.bereadysoftware.assistant.database.sensor.SensorDao
import it.bereadysoftware.assistant.database.server.ServerDao
import it.bereadysoftware.assistant.database.settings.SettingsDao
import it.bereadysoftware.assistant.database.wear.CameraTileDao
import it.bereadysoftware.assistant.database.wear.EntityStateComplicationsDao
import it.bereadysoftware.assistant.database.wear.FavoriteCachesDao
import it.bereadysoftware.assistant.database.wear.FavoritesDao
import it.bereadysoftware.assistant.database.wear.ThermostatTileDao
import it.bereadysoftware.assistant.database.widget.ButtonWidgetDao
import it.bereadysoftware.assistant.database.widget.CameraWidgetDao
import it.bereadysoftware.assistant.database.widget.MediaPlayerControlsWidgetDao
import it.bereadysoftware.assistant.database.widget.StaticWidgetDao
import it.bereadysoftware.assistant.database.widget.TemplateWidgetDao
import it.bereadysoftware.assistant.database.widget.TodoWidgetDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase = AppDatabase.getInstance(context)

    @Provides
    fun provideAuthenticationDao(database: AppDatabase): AuthenticationDao = database.authenticationDao()

    @Provides
    fun provideSensorDao(database: AppDatabase): SensorDao = database.sensorDao()

    @Provides
    fun provideButtonWidgetDao(database: AppDatabase): ButtonWidgetDao = database.buttonWidgetDao()

    @Provides
    fun provideCameraWidgetDao(database: AppDatabase): CameraWidgetDao = database.cameraWidgetDao()

    @Provides
    fun provideMediaPlayCtrlWidgetDao(database: AppDatabase): MediaPlayerControlsWidgetDao =
        database.mediaPlayCtrlWidgetDao()

    @Provides
    fun provideStaticWidgetDao(database: AppDatabase): StaticWidgetDao = database.staticWidgetDao()

    @Provides
    fun provideTodoWidgetDao(database: AppDatabase): TodoWidgetDao = database.todoWidgetDao()

    @Provides
    fun provideTemplateWidgetDao(database: AppDatabase): TemplateWidgetDao = database.templateWidgetDao()

    @Provides
    fun provideLocationHistoryDao(database: AppDatabase): LocationHistoryDao = database.locationHistoryDao()

    @Provides
    fun provideNotificationDao(database: AppDatabase): NotificationDao = database.notificationDao()

    @Provides
    fun provideTileDao(database: AppDatabase): TileDao = database.tileDao()

    @Provides
    fun provideFavoritesDao(database: AppDatabase): FavoritesDao = database.favoritesDao()

    @Provides
    fun provideFavoriteCachesDao(database: AppDatabase): FavoriteCachesDao = database.favoriteCachesDao()

    @Provides
    fun provideServerDao(database: AppDatabase): ServerDao = database.serverDao()

    @Provides
    fun provideSettingsDao(database: AppDatabase): SettingsDao = database.settingsDao()

    @Provides
    fun provideCameraTileDao(database: AppDatabase): CameraTileDao = database.cameraTileDao()

    @Provides
    fun provideThermostatTileDao(database: AppDatabase): ThermostatTileDao = database.thermostatTileDao()

    @Provides
    fun provideEntityStateComplicationsDao(database: AppDatabase): EntityStateComplicationsDao =
        database.entityStateComplicationsDao()
}
