package ro.csmf.blog.coroutines

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ro.csmf.blog.MessageLoader
import ro.csmf.blog.R

class CoroutineActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker)

        findViewById<TextView>(R.id.pattern_label).text = "Coroutine"
        val resultText = findViewById<TextView>(R.id.result_text)

        findViewById<Button>(R.id.load_button).setOnClickListener {
            resultText.text = "Loading..."
            lifecycleScope.launch {
                val message = withContext(Dispatchers.IO) {
                    MessageLoader.loadMessage()
                }
                resultText.text = message
            }
        }
    }
}
