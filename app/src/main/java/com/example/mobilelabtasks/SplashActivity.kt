package com.example.mobilelabtasks

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import com.example.mobilelabtasks.fragments.WelcomeFragment

class SplashActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, WelcomeFragment())
                .commit()
        }
    }
}