package ro.csmf.blog.mvi

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ro.csmf.blog.R

/**
 * MVI: the Activity's only way to affect state is dispatching a [CounterIntent].
 * There is exactly one state stream to render, never several fields that could
 * drift out of sync with each other.
 */
class MviCounterActivity : ComponentActivity() {

    private val viewModel: MviCounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_counter)

        findViewById<TextView>(R.id.pattern_label).text = "MVI"
        val countText = findViewById<TextView>(R.id.count_text)

        findViewById<Button>(R.id.increment_button).setOnClickListener {
            viewModel.dispatch(CounterIntent.Increment)
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    countText.text = state.count.toString()
                }
            }
        }
    }
}
