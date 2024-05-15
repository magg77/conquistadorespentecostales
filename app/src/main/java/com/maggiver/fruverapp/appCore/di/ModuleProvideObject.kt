package com.maggiver.fruverapp.appCore.di

import android.content.Context
import androidx.compose.ui.text.input.VisualTransformation
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ModuleProvideObject {

    /* provide context
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/

    /*@Provides
    @Singleton
    fun providesApplication(): Application{
        return  Application()
    }

    @Provides
    @Singleton
    fun provideApplicationContext(application: Application): Context {
        return application.applicationContext
    }*/

    @Provides
    @Singleton
    fun provideApplicationContext(@ApplicationContext appContext: Context): Context {
        return appContext.applicationContext
    }

    @Provides
    fun NumberRegisterTransformation(fixedCursorAtTheEnd: Boolean): VisualTransformation {
        return NumberRegisterTransformation(fixedCursorAtTheEnd = true)
    }


    /* firebase auth
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return Firebase.auth
    }

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore {
        return Firebase.firestore
    }

    /*@UsersCollection
    @Provides
    @Singleton
    fun provideUsersCollection(
        firestore: FirebaseFirestore
    ): CollectionReference {
        return firestore.collection(USERS_COLLECTION)
    }

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class UsersCollection*/




}