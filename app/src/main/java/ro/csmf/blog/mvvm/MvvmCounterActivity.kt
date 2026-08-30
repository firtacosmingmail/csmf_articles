package ro.csmf.blog.mvvm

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
 * MVVM: the ViewModel holds no reference to the Activity at all. The Activity
 * observes [CounterViewModel.count] and renders whatever it receives; it never
 * pushes state into the ViewModel except by calling [CounterViewModel.increment].
 */
class MvvmCounterActivity : ComponentActivity() {

    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_counter)

        findViewById<TextView>(R.id.pattern_label).text = "MVVM"
        val countText = findViewById<TextView>(R.id.count_text)

        findViewById<Button>(R.id.increment_button).setOnClickListener {
            viewModel.increment()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.count.collect { count ->
                    countText.text = count.toString()
                }
            }
        }
    }
}
