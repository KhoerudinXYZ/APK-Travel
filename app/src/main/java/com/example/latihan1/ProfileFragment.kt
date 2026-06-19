package com.example.latihan1

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.latihan1.helper.Constant
import com.example.latihan1.helper.PreferencesHelper
import com.google.android.material.button.MaterialButton

class ProfileFragment : Fragment() {

    lateinit var sharedpref: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedpref = PreferencesHelper(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val welcome = view.findViewById<TextView>(R.id.welcome)

        // Mengambil username dari shared preferences
        val username = sharedpref.getString(Constant.PREF_USERNAME)

        // Membuat pesan sambutan yang menggabungkan "Hello" dengan username
        val greeting = "Hello, $username!"

        // Set teks pada TextView welcome
        welcome.text = greeting

        // Menambahkan setOnClickListener pada tombol logout
        val buttonLogout = view.findViewById<MaterialButton>(R.id.buttonLogout)
        buttonLogout.setOnClickListener {
            logout(it)
        }

        return view
    }

    private fun logout(view: View) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Peringatan!")
        builder.setMessage("Apakah anda ingin logout?")

        builder.setPositiveButton("Ya") { dialog: DialogInterface?, which: Int ->
            sharedpref.clear()
            Toast.makeText(requireContext(), "Keluar", Toast.LENGTH_SHORT).show()
            startActivity(Intent(requireContext(), MainActivity::class.java))
            activity?.finish()
        }

        builder.setNegativeButton("Tidak") { dialog: DialogInterface?, which: Int ->
            dialog?.dismiss()
        }

        builder.show()
    }
}
