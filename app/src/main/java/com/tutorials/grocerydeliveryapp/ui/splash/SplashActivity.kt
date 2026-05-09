package com.tutorials.grocerydeliveryapp.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.tutorials.grocerydeliveryapp.R
import com.tutorials.grocerydeliveryapp.databinding.ActivitySplashBinding
import com.tutorials.grocerydeliveryapp.ui.login.LoginActivity

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Fade in animation for logo
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.root.startAnimation(fadeIn)

        // Animate progress bar over 4 seconds
        val handler = Handler(Looper.getMainLooper())
        var progressStatus = 0
        
        Thread {
            while (progressStatus < 100) {
                progressStatus += 1
                handler.post {
                    binding.splashProgress.progress = progressStatus
                }
                try {
                    // 4000ms / 100 = 40ms per tick
                    Thread.sleep(40)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }
            
            // Navigate to appropriate screen after 4 seconds
            handler.post {
                val sharedPrefs = getSharedPreferences("AuthPrefs", android.content.Context.MODE_PRIVATE)
                val isLoggedIn = sharedPrefs.getBoolean("isLoggedIn", false)
                
                if (isLoggedIn) {
                    startActivity(Intent(this@SplashActivity, com.tutorials.grocerydeliveryapp.ui.home.HomeActivity::class.java))
                } else {
                    startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
                }
                finish()
            }
        }.start()
    }
}
