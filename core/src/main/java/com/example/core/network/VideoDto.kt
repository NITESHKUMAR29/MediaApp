package com.example.core.network
import com.google.gson.annotations.SerializedName

data class VideoResponseDto(
    val page: Int,
    @SerializedName("per_page") val perPage: Int,
    val videos: List<VideoDto>,
    @SerializedName("total_results") val totalResults: Int,
    @SerializedName("next_page") val nextPage: String?,
    val url: String
)

data class VideoDto(
    val id: Long,
    val width: Int,
    val height: Int,
    val duration: Int,
    val url: String,
    val image: String,
    val avg_color: String?,
    val user: UserDto,
    @SerializedName("video_files") val videoFiles: List<VideoFileDto>,
    @SerializedName("video_pictures") val videoPictures: List<VideoPictureDto>
)

data class UserDto(
    val id: Long,
    val name: String,
    val url: String
)

data class VideoFileDto(
    val id: Long,
    val quality: String,
    @SerializedName("file_type") val fileType: String,
    val width: Int,
    val height: Int,
    val fps: Float,
    val link: String,
    val size: Long
)

data class VideoPictureDto(
    val id: Long,
    val nr: Int,
    val picture: String
)