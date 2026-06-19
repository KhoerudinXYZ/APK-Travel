package com.example.latihan1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.latihan1.data.AppDatabase
import com.example.latihan1.data.entity.User

class EditorActivity : AppCompatActivity() {

    private lateinit var fullName: EditText
    private lateinit var email: EditText
    private lateinit var phone: EditText
    private lateinit var btnsave: Button
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editor)

        fullName = findViewById(R.id.full_name)
        email = findViewById(R.id.email)
        phone = findViewById(R.id.phone)
        btnsave = findViewById(R.id.btn_save)

        database = AppDatabase.getInstance(applicationContext)

        val intent = intent.extras
        if (intent != null){
            val user = database.userDao().get(intent.getInt("id"))

            fullName.setText(user.fullName)
            email.setText(user.email)
            phone.setText(user.phone)
        }

        btnsave.setOnClickListener {
                // pengecekan inputan tidak boleh kosong
                if (fullName.text.isNotEmpty() && email.text.isNotEmpty() && phone.text.isNotEmpty()) {

                    if (intent != null){
                        // kodingan edit
                        database.userDao().update(
                            User(
                                intent.getInt("id", 0),
                                fullName.text.toString(),
                                email.text.toString(),
                                phone.text.toString()
                            )
                        )
                    }else{
                        // kodingan tambah data
                        database.userDao().insertAll(
                            User(
                                0,
                                fullName.text.toString(),
                                email.text.toString(),
                                phone.text.toString()
                            )
                        )
                    }
                finish()
            } else {
                Toast.makeText(applicationContext, "Silahkan Isi semua data", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
}
