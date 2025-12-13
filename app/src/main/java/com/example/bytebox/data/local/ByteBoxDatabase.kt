package com.example.bytebox.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.UserEntity

@Database(entities = [UserEntity::class, CartEntity::class], version = 1, exportSchema = false)
abstract class ByteBoxDatabase : RoomDatabase() {
    abstract fun dao(): ByteBoxDao

    companion object {
        @Volatile
        private var INSTANCE: ByteBoxDatabase? = null

        fun getDatabase(context: Context): ByteBoxDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ByteBoxDatabase::class.java,
                    "bytebox_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}