package it.bereadysoftware.assistant.viewHolders

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import it.bereadysoftware.assistant.R
import it.bereadysoftware.assistant.onboarding.HomeAssistantInstance
import timber.log.Timber

class InstanceViewHolder(
    v: View,
    val onClick: (it.bereadysoftware.assistant.onboarding.HomeAssistantInstance) -> Unit,
) : RecyclerView.ViewHolder(v),
    View.OnClickListener {

    private val name: TextView = v.findViewById(R.id.txt_name)
    var server: it.bereadysoftware.assistant.onboarding.HomeAssistantInstance? = null
        set(value) {
            name.text = value?.name
            field = value
        }

    init {
        v.setOnClickListener {
            server?.let { onClick(it) }
        }
    }

    override fun onClick(v: View) {
        Timber.tag("ServerListAdapter").d("Clicked")
    }
}
