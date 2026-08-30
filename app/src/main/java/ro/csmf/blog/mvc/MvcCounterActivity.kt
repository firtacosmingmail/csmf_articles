package ro.csmf.blog.mvc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import ro.csmf.blog.R

/**
 * MVC as it actually shows up on Android: the Activity is both View and Controller.
 * It reads and mutates the Model directly and pushes the result into the views by hand.
 */
class MvcCounterActivity : ComponentActivity() {

    private val model = CounterModel()
    private lateinit var countText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_counter)

        findViewById<TextView>(R.id.pattern_label).text = "MVC"
        countText = findViewById(R.id.count_text)
        renderCount()

        findViewById<Button>(R.id.increment_button).setOnClickListener {
            model.increment()
            renderCount()
        }
    }

    private fun renderCount() {
        countText.text = model.count.toString()
    }
}
