package com.example.latihan1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.latihan1.helper.Constant
import com.example.latihan1.helper.PreferencesHelper


class MainActivity : AppCompatActivity() {

    lateinit var sharedpref : PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sharedpref = PreferencesHelper(this)
    }

    override fun onStart() {
        super.onStart()
        if (sharedpref.getBoolean(Constant.PREF_IS_LOGIN)){
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
    fun Pindah(view: View){
        val editusername = findViewById<EditText>(R.id.username)
        val editpassword = findViewById<EditText>(R.id.password)
        val username = editusername.text.toString()
        val password = editpassword.text.toString()

        //  Pengecekan kondisi username dan password
        if (isValidCredentials(username, password)) {

            sharedpref.put(Constant.PREF_USERNAME, username)
            sharedpref.put(Constant.PREF_PASSWORD, password)
            sharedpref.put(Constant.PREF_IS_LOGIN, true)


            Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }else{
            Toast.makeText(this, "Username atau password salah", Toast.LENGTH_SHORT).show()
        }
    }

    private fun isValidCredentials(username: String, password: String): Boolean {
        // Contoh validasi sederhana
        val validUsername = "admin"
        val validPassword = "123"
        return username == validUsername && password == validPassword
    }

}