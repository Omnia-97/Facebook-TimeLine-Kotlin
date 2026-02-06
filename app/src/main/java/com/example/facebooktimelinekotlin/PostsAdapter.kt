package com.example.facebooktimelinekotlin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.facebooktimelinekotlin.dto.Post

class PostsAdapter(
    private val posts: List<Post>
) : RecyclerView.Adapter<PostsAdapter.PostViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        holder.tvName.text = post.authorName
        holder.tvTime.text = post.timeAgo
        holder.tvPostText.text = post.text
        holder.tvLink.text = post.linkUrl

        // Show / hide link
        holder.tvLink.visibility =
            if (!post.linkUrl.isNullOrEmpty()) View.VISIBLE else View.GONE

        // Show / hide image
        holder.imgPost.visibility =
            if (!post.imageUrl.isNullOrEmpty()) View.VISIBLE else View.GONE
    }

    override fun getItemCount(): Int = posts.size

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfile: ImageView = itemView.findViewById(R.id.imgProfile)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val tvPostText: TextView = itemView.findViewById(R.id.tvPostText)
        val tvLink: TextView = itemView.findViewById(R.id.tvLink)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
    }
}