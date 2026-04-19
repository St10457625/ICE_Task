package com.example.iceactivity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // ✅ THIS is where itemList belongs
        val itemList = listOf(
            Item(R.drawable.gallery, "Drakensberg", "Drakensberg Land"),
            Item(R.drawable.resort, "Resort", "Drakensberg Resorts and Activites"),
            Item(R.drawable.camping, "Camping", "Drakensberg Camping")
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ItemAdapter(this, itemList)
    }
}