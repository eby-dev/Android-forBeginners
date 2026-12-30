package com.ahmadabuhasan.dicoding.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.ahmadabuhasan.dicoding.R
import com.ahmadabuhasan.dicoding.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyEdgeToEdgeInsets(binding.root)

        supportActionBar?.apply {
            title = getString(R.string.about_me)
            setDisplayHomeAsUpEnabled(true)
        }

        binding.btnToDicoding.setOnClickListener {
            val profileIntent = Intent(Intent.ACTION_VIEW, Uri.parse(DICODING_PROFILE_URL))
            startActivity(profileIntent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        android.R.id.home -> {
            finish()
            true
        }

        else -> super.onOptionsItemSelected(item)
    }

    companion object {
        private const val DICODING_PROFILE_URL = "https://www.dicoding.com/users/ahmadabuhasan"
    }
}
