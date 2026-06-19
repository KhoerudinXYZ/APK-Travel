package com.example.latihan1.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mahasiswa")
data class Mahasiswa(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    @ColumnInfo(name = "nama") var nama: String?,
    @ColumnInfo(name = "nim") var nim: String?,
    @ColumnInfo(name = "jurusan") var jurusan: String?
)
