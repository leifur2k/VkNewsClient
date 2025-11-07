package com.leif2k.vknewsclient.di

import androidx.lifecycle.ViewModel
import com.leif2k.vknewsclient.presentation.screen.main.MainViewModel
import com.leif2k.vknewsclient.presentation.screen.newsfeed.NewsFeedViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ViewModelModule {

    @IntoMap
    @ViewModelKey(NewsFeedViewModel::class)
    @Binds
    fun bindNewsFeedViewModel(viewModel: NewsFeedViewModel): ViewModel

    @IntoMap
    @ViewModelKey(MainViewModel::class)
    @Binds
    fun bindMainViewModel(viewModel: MainViewModel): ViewModel
}