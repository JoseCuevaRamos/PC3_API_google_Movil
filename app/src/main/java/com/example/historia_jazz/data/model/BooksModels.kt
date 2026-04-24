package com.example.historia_jazz.data.model


data class Book(
    val title: String,
    val thumbnailUrl: String?
)

data class BooksResponseDto(
    val items: List<VolumeItemDto>?
)
data class VolumeItemDto(
    val volumeInfo: VolumeInfoDto?
)
data class VolumeInfoDto(
    val title: String?,
    val imageLinks: ImageLinksDto?
)

data class ImageLinksDto(
    val thumbnail: String?
)

