package com.example.latihan1.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.latihan1.data.dao.MahasiswaDao
import com.example.latihan1.data.dao.UserDao
import com.example.latihan1.data.entity.Mahasiswa
import com.example.latihan1.data.entity.User

@Database(entities = [User::class, Mahasiswa::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun mahasiswaDao(): MahasiswaDao

    companion object {
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(context, AppDatabase::class.java, "app-database")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build()
            }
            return instance!!
        }
    }
}
