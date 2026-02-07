package org.freedu.activitylifecycleb7

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MOVIE", "Projector ready (onCreate)")

    }

    override fun onStart() {
        super.onStart()
        Log.d("MOVIE", "Curtains open (onStart)")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MOVIE", "Movie playing (onResume)")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MOVIE", "Viewer distracted (onPause)")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MOVIE", "Viewer left theatre (onStop)")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("MOVIE", "Viewer returned (onRestart)")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MOVIE", "Theatre closed (onDestroy)")
    }

}