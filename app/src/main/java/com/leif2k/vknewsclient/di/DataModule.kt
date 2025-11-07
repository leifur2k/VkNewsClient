package com.leif2k.vknewsclient.di

import com.leif2k.vknewsclient.data.remote.ApiFactory
import com.leif2k.vknewsclient.data.remote.ApiService
import com.leif2k.vknewsclient.data.repository.NewsFeedRepositoryImpl
import com.leif2k.vknewsclient.domain.repository.NewsFeedRepository
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
interface DataModule {

    @ApplicationScope
    @Binds
    fun bindRepository(impl: NewsFeedRepositoryImpl): NewsFeedRepository


    companion object {

        @ApplicationScope
        @Provides
        fun provideApiService(): ApiService {
            return ApiFactory.apiService
        }
    }
}