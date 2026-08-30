package ro.csmf.blog

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import ro.csmf.blog.mvc.MvcCounterActivity
import ro.csmf.blog.mvi.MviCounterActivity
import ro.csmf.blog.mvp.MvpCounterActivity
import ro.csmf.blog.mvvm.MvvmCounterActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.button_mvc).setOnClickListener {
            startActivity(Intent(this, MvcCounterActivity::class.java))
        }
        findViewById<Button>(R.id.button_mvp).setOnClickListener {
            startActivity(Intent(this, MvpCounterActivity::class.java))
        }
        findViewById<Button>(R.id.button_mvvm).setOnClickListener {
            startActivity(Intent(this, MvvmCounterActivity::class.java))
        }
        findViewById<Button>(R.id.button_mvi).setOnClickListener {
            startActivity(Intent(this, MviCounterActivity::class.java))
        }
    }
}
