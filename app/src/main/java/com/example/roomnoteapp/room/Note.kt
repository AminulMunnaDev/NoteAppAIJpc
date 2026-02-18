package com.example.roomnoteapp.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "note_table")
data class Note (
    @PrimaryKey(autoGenerate = true)
    val id :Int = 0,
    val title: String,
    val description: String,
    val createdAt: Long
)