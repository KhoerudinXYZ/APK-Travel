package com.example.latihan1.data.dao

import androidx.room.*
import com.example.latihan1.data.entity.Mahasiswa

@Dao
interface MahasiswaDao {
    @Insert
    fun insert(mahasiswa: Mahasiswa)

    @Update
    fun update(mahasiswa: Mahasiswa)

    @Delete
    fun delete(mahasiswa: Mahasiswa)

    @Query("SELECT * FROM mahasiswa")
    fun getAll(): List<Mahasiswa>
}
