package it.bereadysoftware.assistant.onboarding.manual

import android.content.Context

interface ManualSetupPresenter {

    fun onNextClicked(context: Context, url: String)

    fun onFinish()
}
