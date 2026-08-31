package ro.csmf.blog

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import ro.csmf.blog.data.PostRepository
import ro.csmf.blog.model.Post
import ro.csmf.blog.network.NetworkModule
import ro.csmf.blog.result.ApiResult

class MainActivity : ComponentActivity() {

    private val repository = PostRepository(NetworkModule.createApiService())
    private lateinit var adapter: PostAdapter
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.status_text)
        adapter = PostAdapter(onUpdateClick = ::updatePost, onDeleteClick = ::deletePost)

        findViewById<RecyclerView>(R.id.recycler_view).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }

        findViewById<Button>(R.id.create_button).setOnClickListener { createPost() }

        loadPosts()
    }

    private fun loadPosts() {
        lifecycleScope.launch {
            statusText.text = getString(R.string.loading)
            when (val result = repository.getPosts()) {
                is ApiResult.Success -> {
                    adapter.submitList(result.data.take(10))
                    statusText.text = getString(R.string.loaded_count, result.data.size)
                }
                is ApiResult.Failure -> statusText.text = getString(R.string.failed, result.error)
            }
        }
    }

    private fun createPost() {
        lifecycleScope.launch {
            val newPost = Post(userId = 1, title = "New post", body = "Created from the sample app")
            when (val result = repository.createPost(newPost)) {
                is ApiResult.Success -> {
                    statusText.text = getString(R.string.created_post, result.data.id)
                    loadPosts()
                }
                is ApiResult.Failure -> statusText.text = getString(R.string.failed, result.error)
            }
        }
    }

    private fun updatePost(post: Post) {
        val id = post.id ?: return
        lifecycleScope.launch {
            val updated = post.copy(title = "${post.title} (updated)")
            when (val result = repository.updatePost(id, updated)) {
                is ApiResult.Success -> statusText.text = getString(R.string.updated_post, id)
                is ApiResult.Failure -> statusText.text = getString(R.string.failed, result.error)
            }
        }
    }

    private fun deletePost(post: Post) {
        val id = post.id ?: return
        lifecycleScope.launch {
            when (val result = repository.deletePost(id)) {
                is ApiResult.Success -> {
                    statusText.text = getString(R.string.deleted_post, id)
                    loadPosts()
                }
                is ApiResult.Failure -> statusText.text = getString(R.string.failed, result.error)
            }
        }
    }
}
