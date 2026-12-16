package com.example.listactivity

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.core.content.ContextCompat
import com.example.listactivity.databinding.FlowerListItem1Binding

class FlowerNameAdapter : BaseAdapter {

    lateinit var context: Context
    lateinit var flowerNames: ArrayList<String>
    lateinit var flowerImages: ArrayList<Int>

    constructor(
        context: Context,
        flowerNames: ArrayList<String>,
        flowerImages: ArrayList<Int>
    ) : super() {
        this.context = context
        this.flowerNames = flowerNames
        this.flowerImages = flowerImages
    }

    override fun getCount(): Int {
        return flowerNames.size
    }

    override fun getItem(position: Int): Any {
        return flowerNames[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View? {
        val binding: FlowerListItem1Binding
        val itemView = if (convertView == null) {
            binding = FlowerListItem1Binding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
            binding.root.tag = binding
            binding.root
        } else {
            binding = convertView.tag as FlowerListItem1Binding
            convertView
        }

        binding.flowerName.text = getItem(position).toString()
        binding.flowerImage.setImageResource(flowerImages[position])

        val rowColor = if (position % 2 == 1) {
            Color.parseColor("#D4EA9E")
        } else {
            ContextCompat.getColor(context, android.R.color.holo_green_light)
        }
        binding.root.setBackgroundColor(rowColor)

        return itemView
    }
}