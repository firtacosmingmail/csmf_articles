package ro.csmf.blog.oldway

import android.os.AsyncTask
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import ro.csmf.blog.MessageLoader
import ro.csmf.blog.R

class OldWayActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker)

        findViewById<TextView>(R.id.pattern_label).text = "AsyncTask"
        val resultText = findViewById<TextView>(R.id.result_text)

        findViewById<Button>(R.id.load_button).setOnClickListener {
            resultText.text = "Loading..."
            @Suppress("DEPRECATION")
            LoadMessageTask(resultText).execute()
        }
    }

    @Suppress("DEPRECATION")
    private class LoadMessageTask(
        private val resultText: TextView
    ) : AsyncTask<Unit, Unit, String>() {

        override fun doInBackground(vararg params: Unit): String = MessageLoader.loadMessage()

        override fun onPostExecute(result: String) {
            resultText.text = result
        }
    }
}
