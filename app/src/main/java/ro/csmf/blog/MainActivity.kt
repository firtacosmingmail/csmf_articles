package ro.csmf.blog

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import ro.csmf.blog.coroutines.CoroutineActivity
import ro.csmf.blog.foregroundservice.ForegroundServiceActivity
import ro.csmf.blog.oldway.OldWayActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.button_old_way).setOnClickListener {
            startActivity(Intent(this, OldWayActivity::class.java))
        }
        findViewById<Button>(R.id.button_coroutine).setOnClickListener {
            startActivity(Intent(this, CoroutineActivity::class.java))
        }
        findViewById<Button>(R.id.button_foreground_service).setOnClickListener {
            startActivity(Intent(this, ForegroundServiceActivity::class.java))
        }
    }
}
