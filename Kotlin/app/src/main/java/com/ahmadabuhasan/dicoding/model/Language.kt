package com.ahmadabuhasan.dicoding.model

import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

@Parcelize
data class Language(
    val name: String,
    val description: String,
    val requiredSkills: String,
    val learningUrl: String,
    @DrawableRes val imageResId: Int
) : Parcelable
