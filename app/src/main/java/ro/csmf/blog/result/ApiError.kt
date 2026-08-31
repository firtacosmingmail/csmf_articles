package ro.csmf.blog.result

import java.io.IOException

sealed class ApiError {
    data class Http(val code: Int, val message: String) : ApiError()
    data class Network(val cause: IOException) : ApiError()
    data class Unknown(val cause: Throwable) : ApiError()
}
