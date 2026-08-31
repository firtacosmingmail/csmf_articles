package ro.csmf.blog.data

import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import ro.csmf.blog.model.Post
import ro.csmf.blog.network.ApiService
import ro.csmf.blog.result.ApiError
import ro.csmf.blog.result.ApiResult
import java.io.IOException

private class FakeApiService(
    private val posts: List<Post> = emptyList(),
    private val throwable: Throwable? = null
) : ApiService {

    override suspend fun getPosts(): List<Post> {
        throwable?.let { throw it }
        return posts
    }

    override suspend fun getPost(id: Int): Post = posts.first { it.id == id }

    override suspend fun createPost(post: Post): Post {
        throwable?.let { throw it }
        return post.copy(id = 101)
    }

    override suspend fun updatePost(id: Int, post: Post): Post {
        throwable?.let { throw it }
        return post.copy(id = id)
    }

    override suspend fun deletePost(id: Int): Response<Unit> {
        throwable?.let { throw it }
        return Response.success(Unit)
    }
}

class PostRepositoryTest {

    @Test
    fun `getPosts wraps a successful response`() = runBlocking {
        val posts = listOf(Post(id = 1, userId = 1, title = "Hello", body = "World"))
        val repository = PostRepository(FakeApiService(posts = posts))

        val result = repository.getPosts()

        assertEquals(ApiResult.Success(posts), result)
    }

    @Test
    fun `getPosts wraps a network failure as ApiError Network`() = runBlocking {
        val repository = PostRepository(FakeApiService(throwable = IOException("no connection")))

        val result = repository.getPosts()

        assertTrue(result is ApiResult.Failure && result.error is ApiError.Network)
    }

    @Test
    fun `getPosts wraps an HTTP error as ApiError Http with the status code`() = runBlocking {
        val errorBody = "".toResponseBody("application/json".toMediaType())
        val httpException = HttpException(Response.error<List<Post>>(404, errorBody))
        val repository = PostRepository(FakeApiService(throwable = httpException))

        val result = repository.getPosts()

        assertTrue(result is ApiResult.Failure)
        val error = (result as ApiResult.Failure).error
        assertTrue(error is ApiError.Http)
        assertEquals(404, (error as ApiError.Http).code)
    }

    @Test
    fun `createPost returns the created post with a server-assigned id`() = runBlocking {
        val repository = PostRepository(FakeApiService())
        val newPost = Post(userId = 1, title = "New", body = "Post")

        val result = repository.createPost(newPost)

        assertEquals(ApiResult.Success(newPost.copy(id = 101)), result)
    }
}
