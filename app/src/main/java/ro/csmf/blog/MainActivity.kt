package ro.csmf.blog

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.FragmentActivity

private const val TAG = "ActivityLifecycle"

class MainActivity : FragmentActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "Activity#onCreate")

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LifecycleLoggingFragment())
                .commit()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Activity#onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Activity#onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Activity#onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Activity#onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Activity#onDestroy")
    }
}
