package it.bereadysoftware.assistant.launch

interface LaunchPresenter {

    suspend fun onViewReady(serverUrlToOnboard: String? = null)

    suspend fun setSessionExpireMillis(value: Long)

    fun hasMultipleServers(): Boolean
}
