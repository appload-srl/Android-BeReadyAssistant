package it.bereadysoftware.assistant.onboarding.integration

interface MobileAppIntegrationPresenter {
    fun onRegistrationAttempt(serverId: Int, deviceName: String)
    fun onFinish()
}
