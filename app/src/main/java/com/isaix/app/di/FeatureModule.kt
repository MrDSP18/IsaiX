package com.isaix.app.di

import com.isaix.feature.home.HomeViewModel
import com.isaix.feature.player.PlayerViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val featureModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { PlayerViewModel(get()) }
}
