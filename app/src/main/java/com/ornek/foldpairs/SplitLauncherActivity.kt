package com.ornek.foldpairs

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

class SplitLauncherActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pkgA = intent.getStringExtra("a") ?: return finish()
        val pkgB = intent.getStringExtra("b") ?: return finish()

        val intentA = packageManager.getLaunchIntentForPackage(pkgA)
        val intentB = packageManager.getLaunchIntentForPackage(pkgB)

        val missing = when {
            intentA == null -> pkgA
            intentB == null -> pkgB
            else -> null
        }
        if (missing != null) {
            Toast.makeText(this, "Uygulama yüklü değil: $missing", Toast.LENGTH_LONG).show()
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$missing"))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
            finish()
            return
        }

        intentA!!.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intentA)

        intentB!!.addFlags(
            Intent.FLAG_ACTIVITY_LAUNCH_ADJACENT or
            Intent.FLAG_ACTIVITY_NEW_TASK or
            Intent.FLAG_ACTIVITY_MULTIPLE_TASK
        )
        startActivity(intentB)

        finish()
    }
}
