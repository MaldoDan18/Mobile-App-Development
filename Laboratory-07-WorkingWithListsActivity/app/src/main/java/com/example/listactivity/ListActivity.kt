package com.example.listactivity

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listactivity.databinding.ActivityListBinding

class ListActivity : AppCompatActivity() {

    private val listOfFlowers = ArrayList<String>()
    private lateinit var binding: ActivityListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initFlowerList()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_expandable_list_item_1,
            listOfFlowers
        )
        binding.flowerList.adapter = adapter
    }

    private fun initFlowerList() {
        listOfFlowers.add("Rose")
        listOfFlowers.add("Tulip")
        listOfFlowers.add("Daisy")
    }
}