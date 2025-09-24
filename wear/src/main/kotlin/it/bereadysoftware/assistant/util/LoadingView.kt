package it.bereadysoftware.assistant.util

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import androidx.core.content.withStyledAttributes
import it.bereadysoftware.assistant.R
import it.bereadysoftware.assistant.databinding.ViewLoadingBinding

class LoadingView @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null) :
    android.widget.LinearLayout(context, attrs) {

    init {
        val binding = ViewLoadingBinding.inflate(LayoutInflater.from(context), this, true)

        context.withStyledAttributes(attrs, R.styleable.LoadingView) {
            binding.loadingText.text = getString(R.styleable.LoadingView_loading_text)
        }
    }
}
