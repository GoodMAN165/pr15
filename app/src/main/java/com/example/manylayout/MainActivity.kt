package com.example.manylayout

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

        val layoutId: Int

        if (currentHour < 14) {
            layoutId = R.layout.activity_main
        } else {
            layoutId = R.layout.second
        }

        setContentView(layoutId)
    }
}