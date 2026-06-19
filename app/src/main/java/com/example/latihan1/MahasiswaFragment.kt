package com.example.latihan1

import android.annotation.SuppressLint
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan1.adapter.UserAdapter
import com.example.latihan1.data.AppDatabase
import com.example.latihan1.data.entity.User
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MahasiswaFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fab: FloatingActionButton
    private var list = mutableListOf<User>()
    private lateinit var adapter: UserAdapter
    private lateinit var database: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_mahasiswa, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_view)
        fab = view.findViewById(R.id.fab)

        database = AppDatabase.getInstance(requireContext())
        adapter = UserAdapter(list)

        adapter.setDialog(object : UserAdapter.Dialog {
            override fun onClick(position: Int) {
                // membuat dialog view
                val builder = AlertDialog.Builder(requireContext())
                builder.setTitle(list[position].fullName)
                builder.setItems(R.array.item_option) { dialog, which ->
                    when (which) {
                        0 -> {
                            // kodingan ubah
                            val intent = Intent(requireContext(), EditorActivity::class.java)
                            intent.putExtra("id", list[position].uid)
                            startActivity(intent)
                        }
                        1 -> {
                            // kodingan delete
                            database.userDao().delete(list[position])
                            getData()
                        }
                        else -> {
                            // kodingan batal
                            dialog.dismiss()
                        }
                    }
                }
                // menampilkan dialog view
                val alertDialog = builder.create()
                alertDialog.show()
            }
        })

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        recyclerView.addItemDecoration(DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL))

        fab.setOnClickListener {
            startActivity(Intent(requireActivity(), EditorActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        getData()
    }

    @SuppressLint("NotifyDataSetChanged")
    fun getData() {
        list.clear()
        list.addAll(database.userDao().getAll())
        adapter.notifyDataSetChanged()
    }
}
