package com.kho.glass

import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.kho.glass.ui.KhoRoot

class MainActivity : ComponentActivity() {
    private val sharedImageUri = mutableStateOf<Uri?>(null)
    private val sharedFileUri = mutableStateOf<Uri?>(null)
    private val sharedText = mutableStateOf<String?>(null)
    private val shortcutAction = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyImmersiveMode(
            resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
        )
        sharedImageUri.value = extractSharedImage(intent)
        sharedFileUri.value = extractSharedFile(intent)
        sharedText.value = extractSharedText(intent)
        shortcutAction.value = extractShortcutAction(intent)
        setContent {
            KhoRoot(
                sharedImageUri = sharedImageUri.value,
                sharedFileUri = sharedFileUri.value,
                onSharedFileHandled = { sharedFileUri.value = null },
                onSharedImageHandled = { sharedImageUri.value = null },
                sharedText = sharedText.value,
                onSharedTextHandled = { sharedText.value = null },
                shortcutAction = shortcutAction.value,
                onShortcutHandled = { shortcutAction.value = null }
            )
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        applyImmersiveMode(newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE)
    }

    private fun applyImmersiveMode(landscape: Boolean) {
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        if (landscape) {
            controller.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            controller.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        sharedImageUri.value = extractSharedImage(intent)
        sharedFileUri.value = extractSharedFile(intent)
        sharedText.value = extractSharedText(intent)
        shortcutAction.value = extractShortcutAction(intent)
    }

    private fun extractShortcutAction(intent: Intent?): String? =
        intent?.getStringExtra(EXTRA_SHORTCUT_ACTION)?.takeIf { it.isNotBlank() }

    companion object {
        const val EXTRA_SHORTCUT_ACTION = "com.kho.glass.extra.SHORTCUT_ACTION"
    }

    private fun extractSharedImage(intent: Intent?): Uri? {
        if (intent == null) return null
        if (intent.action != Intent.ACTION_SEND &&
            intent.action != Intent.ACTION_SEND_MULTIPLE
        ) return null
        if (intent.type?.startsWith("image/") != true) return null
        val shared = when (intent.action) {
            Intent.ACTION_SEND -> {
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getParcelableExtra(Intent.EXTRA_STREAM) as? Uri
                }
            }
            Intent.ACTION_SEND_MULTIPLE -> {
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    intent.getParcelableArrayListExtra(Intent.EXTRA_STREAM, Uri::class.java)?.firstOrNull()
                } else {
                    @Suppress("DEPRECATION")
                    intent.getParcelableArrayListExtra<Uri>(Intent.EXTRA_STREAM)?.firstOrNull()
                }
            }
            else -> null
        }
        val uri = shared ?: intent.data
            ?: intent.clipData?.takeIf { it.itemCount > 0 }?.getItemAt(0)?.uri
        return uri
    }

    private fun extractSharedText(intent: Intent?): String? {
        if (intent?.action != Intent.ACTION_SEND || intent.type != "text/plain") return null
        return intent.getCharSequenceExtra(Intent.EXTRA_TEXT)?.toString()
    }

    private fun extractSharedFile(intent: Intent?): Uri? {
        if (intent?.action != Intent.ACTION_SEND || intent.type == "text/plain" ||
            intent.type?.startsWith("image/") == true
        ) return null
        return if (android.os.Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(Intent.EXTRA_STREAM) as? Uri
        } ?: intent.data ?: intent.clipData?.takeIf { it.itemCount > 0 }?.getItemAt(0)?.uri
    }
}
