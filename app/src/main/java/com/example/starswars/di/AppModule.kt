package com.example.starswars.di

import android.content.Context
import android.content.res.Resources
import com.example.starswars.data.StarsWarsDatabase
import com.example.starswars.data.dao.PeopleDAO
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
//? Todos los modulos a los que haga referencia terminaran su ciclo de vida a la par con la de la clase Application
object AppModule {
    // Quiero establecer recursos
    // Se hace a través de funciones

    @Provides
    @Singleton
    fun provideResources ( @ApplicationContext context: Context ) : Resources {
        return context.resources
    }

    @Provides
    @Singleton
    fun provideStarsWarsDatabase ( @ApplicationContext context: Context ) : StarsWarsDatabase {
        return StarsWarsDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun providePeopleDao ( starsWarsDatabase: StarsWarsDatabase ) : PeopleDAO {
        return starsWarsDatabase.getPeopleDAO()
    }
}