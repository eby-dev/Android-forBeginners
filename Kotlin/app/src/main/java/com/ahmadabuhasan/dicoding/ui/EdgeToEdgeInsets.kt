package com.ahmadabuhasan.dicoding.ui

import android.app.Activity
import android.os.Build
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

/** Keeps legacy system-bar fitting below Android 15 and applies explicit insets on API 35+. */
internal fun Activity.applyEdgeToEdgeInsets(content: View) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) return

    WindowCompat.setDecorFitsSystemWindows(window, false)

    val decorView = window.decorView as? ViewGroup ?: return
    val statusBarBackground = View(this).apply {
        isClickable = false
        setBackgroundColor(window.statusBarColor)
    }
    decorView.addView(
        statusBarBackground,
        FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            0,
            Gravity.TOP
        )
    )
    ViewCompat.setOnApplyWindowInsetsListener(statusBarBackground) { view, insets ->
        val topInset = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
        view.layoutParams = view.layoutParams.apply { height = topInset }
        insets
    }

    val initialPaddingLeft = content.paddingLeft
    val initialPaddingTop = content.paddingTop
    val initialPaddingRight = content.paddingRight
    val initialPaddingBottom = content.paddingBottom

    ViewCompat.setOnApplyWindowInsetsListener(content) { view, insets ->
        val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
        view.setPadding(
            initialPaddingLeft + systemBars.left,
            initialPaddingTop + systemBars.top,
            initialPaddingRight + systemBars.right,
            initialPaddingBottom + maxOf(systemBars.bottom, imeBottom)
        )
        WindowInsetsCompat.CONSUMED
    }

    ViewCompat.requestApplyInsets(decorView)
}
