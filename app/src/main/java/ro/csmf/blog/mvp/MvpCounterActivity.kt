package ro.csmf.blog.mvp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import ro.csmf.blog.R

/**
 * MVP moves the counting logic out of the Activity into a Presenter that
 * only knows about the [CounterContract.View] interface, not the concrete
 * Activity. That's what makes [CounterPresenter] testable with a fake view.
 */
class MvpCounterActivity : ComponentActivity(), CounterContract.View {

    private lateinit var countText: TextView
    private lateinit var presenter: CounterContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_counter)

        findViewById<TextView>(R.id.pattern_label).text = "MVP"
        countText = findViewById(R.id.count_text)
        presenter = CounterPresenter(this)

        findViewById<Button>(R.id.increment_button).setOnClickListener {
            presenter.onIncrementClicked()
        }
    }

    override fun showCount(count: Int) {
        countText.text = count.toString()
    }
}
