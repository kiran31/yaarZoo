package com.kiran.yaarzoo.di

import android.content.Context
import com.kiran.yaarzoo.data.remote.ApiService
import com.kiran.yaarzoo.data.repository.PostRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providePostRepository(
        api: ApiService,
        @ApplicationContext context: Context
    ): PostRepository = PostRepository(api, context)

    @Provides
    fun provideAppContext(@ApplicationContext context: Context): Context = context
}