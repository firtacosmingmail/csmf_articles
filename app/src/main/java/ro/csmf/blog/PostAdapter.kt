package ro.csmf.blog

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ro.csmf.blog.model.Post

class PostAdapter(
    private val onUpdateClick: (Post) -> Unit,
    private val onDeleteClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var posts: List<Post> = emptyList()

    fun submitList(newPosts: List<Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(posts[position], onUpdateClick, onDeleteClick)
    }

    override fun getItemCount(): Int = posts.size

    class PostViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val titleText: TextView = itemView.findViewById(R.id.item_title)
        private val bodyText: TextView = itemView.findViewById(R.id.item_body)
        private val updateButton: Button = itemView.findViewById(R.id.item_update_button)
        private val deleteButton: Button = itemView.findViewById(R.id.item_delete_button)

        fun bind(post: Post, onUpdateClick: (Post) -> Unit, onDeleteClick: (Post) -> Unit) {
            titleText.text = post.title
            bodyText.text = post.body
            updateButton.setOnClickListener { onUpdateClick(post) }
            deleteButton.setOnClickListener { onDeleteClick(post) }
        }
    }
}
