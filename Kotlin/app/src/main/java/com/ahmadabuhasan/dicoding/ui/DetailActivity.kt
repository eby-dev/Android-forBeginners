package com.ahmadabuhasan.dicoding.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.ahmadabuhasan.dicoding.R
import com.ahmadabuhasan.dicoding.databinding.ActivityDetailBinding
import com.ahmadabuhasan.dicoding.model.Language
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var shareText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyEdgeToEdgeInsets(binding.root)

        val language = IntentCompat.getParcelableExtra(
            intent,
            EXTRA_LANGUAGE,
            Language::class.java
        ) ?: run {
            finish()
            return
        }

        supportActionBar?.apply {
            title = getString(R.string.detail_title, language.name)
            setDisplayHomeAsUpEnabled(true)
        }

        Glide.with(binding.imgDetailPhoto)
            .load(language.imageResId)
            .into(binding.imgDetailPhoto)

        binding.tvDetailName.text = language.name
        binding.tvDetailDetail.text = language.description
        binding.tvDetailSkill.text = language.requiredSkills
        shareText = language.description

        binding.btnDetailLink.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(language.learningUrl)))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_share -> {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_TEXT, shareText)
                type = "text/plain"
            }
            startActivity(Intent.createChooser(sendIntent, getString(R.string.share)))
            true
        }

        android.R.id.home -> {
            finish()
            true
        }

        else -> super.onOptionsItemSelected(item)
    }

    companion object {
        const val EXTRA_LANGUAGE = "extra_language"
    }
}
