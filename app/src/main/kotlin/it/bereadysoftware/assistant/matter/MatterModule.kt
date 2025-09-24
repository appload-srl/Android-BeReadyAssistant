package it.bereadysoftware.assistant.matter

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import it.bereadysoftware.assistant.matter.MatterManagerImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MatterModule {

    @Binds
    @Singleton
    abstract fun bindMatterManager(matterManager: MatterManagerImpl): MatterManager
}
