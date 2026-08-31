package ro.csmf.blog.data

import retrofit2.HttpException
import ro.csmf.blog.model.Post
import ro.csmf.blog.network.ApiService
import ro.csmf.blog.result.ApiError
import ro.csmf.blog.result.ApiResult
import java.io.IOException

class PostRepository(private val apiService: ApiService) {

    suspend fun getPosts(): ApiResult<List<Post>> = safeApiCall { apiService.getPosts() }

    suspend fun createPost(post: Post): ApiResult<Post> = safeApiCall { apiService.createPost(post) }

    suspend fun updatePost(id: Int, post: Post): ApiResult<Post> = safeApiCall { apiService.updatePost(id, post) }

    suspend fun deletePost(id: Int): ApiResult<Unit> = safeApiCall {
        val response = apiService.deletePost(id)
        if (!response.isSuccessful) throw HttpException(response)
    }

    private suspend fun <T> safeApiCall(call: suspend () -> T): ApiResult<T> {
        return try {
            ApiResult.Success(call())
        } catch (e: HttpException) {
            ApiResult.Failure(ApiError.Http(e.code(), e.message()))
        } catch (e: IOException) {
            ApiResult.Failure(ApiError.Network(e))
        } catch (e: Exception) {
            ApiResult.Failure(ApiError.Unknown(e))
        }
    }
}
