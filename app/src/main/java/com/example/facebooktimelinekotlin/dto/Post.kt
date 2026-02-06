package com.example.facebooktimelinekotlin.dto

data class Post(
    val id: String,
    val authorName: String,
    val authorImage: String,
    val timeAgo: String,
    val text: String,
    val imageUrl: String?,
    val linkUrl: String?,
    val likeCount: Int,
    val shareCount: Int
)