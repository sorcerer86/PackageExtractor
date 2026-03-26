package com.example.packageextractor

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import java.util.regex.Pattern

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        when (intent?.action) {
            Intent.ACTION_SEND -> {
                if ("text/plain" == intent.type) {
                    handleSharedText(intent)
                }
            }
            else -> {
                Toast.makeText(this, "Share a Play Store link to this app", Toast.LENGTH_SHORT).show()
            }
        }
        finish()
    }

    private fun handleSharedText(intent: Intent) {
        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT) ?: return
        val packageName = extractPackageName(sharedText)

        if (packageName != null) {
            copyToClipboard(packageName)
            Toast.makeText(this, "Package ID copied: $packageName", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "No package ID found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun extractPackageName(text: String): String? {
        val pattern = Pattern.compile("id=([a-zA-Z0-9._]+)")
        val matcher = pattern.matcher(text)
        return if (matcher.find()) matcher.group(1) else null
    }

    private fun copyToClipboard(text: String) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Package ID", text)
        clipboard.setPrimaryClip(clip)
    }
}