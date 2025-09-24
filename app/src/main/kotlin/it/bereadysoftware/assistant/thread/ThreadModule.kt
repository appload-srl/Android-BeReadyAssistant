package it.bereadysoftware.assistant.thread

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import it.bereadysoftware.assistantthread.ThreadManagerImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ThreadModule {
    @Binds
    @Singleton
    abstract fun bindThreadManager(threadManager: ThreadManagerImpl): ThreadManager
}
