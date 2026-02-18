package com.example.roomnoteapp

import android.content.Context
import com.example.roomnoteapp.room.NoteDao
import com.example.roomnoteapp.room.NoteDatabase
import com.example.roomnoteapp.mvvm.NoteRepository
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
    fun provideDatabase(@ApplicationContext context: Context): NoteDatabase =
        NoteDatabase.getDatabase(context)

    @Provides
    @Singleton
    fun provideNoteDao(db: NoteDatabase): NoteDao = db.noteDao()

    @Provides
    @Singleton
    fun provideRepository(noteDao: NoteDao): NoteRepository =
        NoteRepository(noteDao)
}