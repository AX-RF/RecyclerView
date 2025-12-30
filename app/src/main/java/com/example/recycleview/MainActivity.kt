package com.example.recycleview

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvTodo = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvTodo)
        val btnAdd = findViewById<Button>(R.id.btn)

        val todos = mutableListOf<Todo>(
            Todo("Buy milk", false),
            Todo("Buy eggs", false),
            Todo("Buy bread", false)
        )

        val adapter = TodoAdapter(todos)
        rvTodo.adapter = adapter
        rvTodo.layoutManager = LinearLayoutManager(this)

        btnAdd.setOnClickListener {
            val title = findViewById<EditText>(R.id.editText).text.toString()
            val checkDone = findViewById<CheckBox>(R.id.checkDone).isChecked
            val todo = Todo(title, checkDone)

            todos.add(todo)
            adapter.notifyItemInserted(todos.size - 1)

            findViewById<EditText>(R.id.editText).text.clear()


        }
    }

}
