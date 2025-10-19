package id.antasari.p4appnavigation_230104040057

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.core.view.WindowCompat
import id.antasari.p4appnavigation_230104040057.nav.NavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Biar bisa ubah warna status bar manual
        WindowCompat.setDecorFitsSystemWindows(window, true)

        // ✅ Ubah warna status bar (di sini putih)
        window.statusBarColor = android.graphics.Color.WHITE

        // ✅ Biar ikon status bar jadi gelap (biar keliatan di background terang)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility =
                window.decorView.systemUiVisibility or
                        android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }

        setContent {
            id.antasari.p4appnavigation_230104040057.ui.theme.P4appnavigation_230104040057Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    NavGraph()
                }
            }
        }
    }
}
