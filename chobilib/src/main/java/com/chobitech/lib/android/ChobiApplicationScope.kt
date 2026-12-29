package com.chobitech.lib.android

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Qualifier
import javax.inject.Singleton
import kotlin.coroutines.EmptyCoroutineContext


fun createChobiApplicationScope(
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    exceptionHandler: CoroutineExceptionHandler? = null
): CoroutineScope {
    val job = SupervisorJob()
    val ctxt = job + dispatcher + (exceptionHandler ?: EmptyCoroutineContext)
    return CoroutineScope(ctxt)
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ChobiApplicationScope


@Module
@InstallIn(SingletonComponent::class)
object ChobiAppCoroutineModule {
    @Provides
    @Singleton
    @ChobiApplicationScope
    fun provideApplicationScope(): CoroutineScope = createChobiApplicationScope()
}
