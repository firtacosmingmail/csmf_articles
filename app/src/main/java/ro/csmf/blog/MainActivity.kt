package ro.csmf.blog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import ro.csmf.blog.ui.theme.CsmfArticlesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CsmfArticlesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TokenShowcaseScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
