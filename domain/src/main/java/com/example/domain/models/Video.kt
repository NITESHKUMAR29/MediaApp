package com.example.domain.models

data class Video(
    val id: Long,
    val width: Int,
    val height: Int,
    val duration: Int,
    val url: String,
    val thumbnail: String,
    val userName: String,
    val userUrl: String,
    val videoFiles: List<VideoFile>
)

data class VideoFile(
    val id: Long,
    val quality: String,
    val fileType: String,
    val width: Int,
    val height: Int,
    val fps: Float,
    val link: String,
    val size: Long
)
