package com.ornek.foldpairs

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "⚡ Fold Hızlı Çiftler\n\nAna ekrana uzun bas → Widget'lar → " +
                   "\"Fold Hızlı Çiftler\" widget'ını ekle.\n\n" +
                   "En iyi sonuç için telefon AÇIKKEN kullan."
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        })
    }
}
