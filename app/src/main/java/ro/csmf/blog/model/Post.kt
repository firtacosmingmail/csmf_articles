package ro.csmf.blog.model

data class Post(
    val id: Int? = null,
    val userId: Int,
    val title: String,
    val body: String
)
