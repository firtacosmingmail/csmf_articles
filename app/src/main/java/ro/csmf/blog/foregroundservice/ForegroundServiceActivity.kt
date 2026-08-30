package ro.csmf.blog.foregroundservice

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import ro.csmf.blog.R

class ForegroundServiceActivity : ComponentActivity() {

    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { startMessageLoadingService() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_foreground_service)

        findViewById<TextView>(R.id.status_text).text = getString(R.string.foreground_service_idle)

        findViewById<Button>(R.id.start_button).setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                startMessageLoadingService()
            }
        }
    }

    private fun startMessageLoadingService() {
        findViewById<TextView>(R.id.status_text).text = getString(R.string.foreground_service_running)
        ContextCompat.startForegroundService(this, Intent(this, MessageLoadingService::class.java))
    }
}
