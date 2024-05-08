package com.maggiver.fruverapp.appCore.di

import androidx.compose.ui.text.input.VisualTransformation
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object ModuleProvideObject {

    @Provides
    fun NumberRegisterTransformation(fixedCursorAtTheEnd: Boolean): VisualTransformation {
        return NumberRegisterTransformation(fixedCursorAtTheEnd = true)
    }

}