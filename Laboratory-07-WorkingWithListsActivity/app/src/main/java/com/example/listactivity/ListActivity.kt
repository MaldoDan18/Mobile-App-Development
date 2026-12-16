package com.example.listactivity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listactivity.databinding.ActivityListBinding

class ListActivity : AppCompatActivity() {

    private val listOfFlowers = ArrayList<String>()
    private val listOfFlowerImages = ArrayList<Int>()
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

        val flowerAdapter = FlowerNameAdapter(
            context = this,
            flowerNames = listOfFlowers,
            flowerImages = listOfFlowerImages
        )
        binding.flowerList.adapter = flowerAdapter
    }

    private fun initFlowerList() {
        val entries = listOf(
            "Rose" to R.drawable.rose,
            "Tulip" to R.drawable.tulip,
            "Daisy" to R.drawable.daisy,
            "Garden Rose" to R.drawable.gardenrose,
            "Spring Tulip" to R.drawable.springtulip,
            "Wild Daisy" to R.drawable.wilddaisy,
            "Red Rose" to R.drawable.redrose,
            "Dutch Tulip" to R.drawable.dutchtulip,
            "Meadow Daisy" to R.drawable.meadowdaisy,
            "Pink Rose" to R.drawable.pinkrose,
            "Yellow Tulip" to R.drawable.ytulip,
            "Sun Daisy" to R.drawable.sundaisy,
            "Lavender" to R.drawable.lavender,
            "Cempasuchil" to R.drawable.cempasuchil,
            "Sunflower" to R.drawable.sunflower
        )

        listOfFlowers.clear()
        listOfFlowerImages.clear()

        for ((name, imageRes) in entries) {
            listOfFlowers.add(name)
            listOfFlowerImages.add(imageRes)
        }
    }
}