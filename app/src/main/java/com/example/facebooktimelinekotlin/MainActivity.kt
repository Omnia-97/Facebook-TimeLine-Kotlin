package com.example.facebooktimelinekotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.facebooktimelinekotlin.dto.Post

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostsAdapter
    private val posts = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        posts.addAll(getSamplePosts())
        adapter = PostsAdapter(posts)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun getSamplePosts(): List<Post> {
        return listOf(
            Post(
                "1",
                "Unblast",
                "",
                "2 hrs",
                "Buckle up, because change is coming to WordPress",
                "yellow_image",
                "http://ublast.com/color-schemes",
                12,
                1
            ),
            Post(
                "2",
                "Unblast",
                "",
                "2 hrs",
                "Another amazing post about design and creativity",
                "yellow_image",
                null,
                25,
                3
            ),
            Post(
                "3",
                "Tech News",
                "",
                "5 hrs",
                "Latest updates in mobile development",
                "yellow_image",
                "http://technews.com/mobile",
                45,
                8
            )
        )
    }
}