package com.freeiptv

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MobileActivity : AppCompatActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    val tv = TextView(this)
    tv.text = "TEST 1: App opened OK"
    tv.textSize = 24f
    setContentView(tv)
  }
}
