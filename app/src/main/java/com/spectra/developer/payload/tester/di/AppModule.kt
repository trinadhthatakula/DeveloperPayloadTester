package com.spectra.developer.payload.tester.di

import com.spectra.developer.payload.tester.domain.usecase.Base64UseCase
import com.spectra.developer.payload.tester.domain.usecase.DecodeJwtUseCase
import com.spectra.developer.payload.tester.domain.usecase.FormatJsonUseCase
import com.spectra.developer.payload.tester.domain.usecase.RegexTesterUseCase
import com.spectra.developer.payload.tester.presentation.viewmodel.Base64ViewModel
import com.spectra.developer.payload.tester.presentation.viewmodel.JsonFormatterViewModel
import com.spectra.developer.payload.tester.presentation.viewmodel.JwtDecoderViewModel
import com.spectra.developer.payload.tester.presentation.viewmodel.RegexViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    // UseCases
    factoryOf(::FormatJsonUseCase)
    factoryOf(::DecodeJwtUseCase)
    factoryOf(::Base64UseCase)
    factoryOf(::RegexTesterUseCase)

    // ViewModels
    viewModelOf(::JsonFormatterViewModel)
    viewModelOf(::JwtDecoderViewModel)
    viewModelOf(::Base64ViewModel)
    viewModelOf(::RegexViewModel)
}
