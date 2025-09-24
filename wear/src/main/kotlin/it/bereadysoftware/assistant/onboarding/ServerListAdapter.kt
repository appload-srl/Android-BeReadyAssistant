package it.bereadysoftware.assistant.onboarding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import it.bereadysoftware.assistant.R
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistantviewHolders.HeaderViewHolder
import it.bereadysoftware.assistantviewHolders.InstanceViewHolder
import it.bereadysoftware.assistantviewHolders.LoadingViewHolder
import it.bereadysoftware.assistantviewHolders.ManualSetupViewHolder
import kotlin.math.min

class ServerListAdapter(val servers: ArrayList<HomeAssistantInstance>) : RecyclerView.Adapter<ViewHolder>() {

    lateinit var onInstanceClicked: (HomeAssistantInstance) -> Unit
    lateinit var onManualSetupClicked: () -> Unit

    companion object {
        private const val TYPE_INSTANCE = 1
        private const val TYPE_HEADER = 2
        private const val TYPE_LOADING = 3
        private const val TYPE_MANUAL = 4
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return when (viewType) {
            TYPE_INSTANCE -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.listitem_instance, parent, false)
                _root_ide_package_.it.bereadysoftware.assistant.viewHolders.InstanceViewHolder(
                    view,
                    onInstanceClicked,
                )
            }
            TYPE_HEADER -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.listitem_header, parent, false)
                _root_ide_package_.it.bereadysoftware.assistant.viewHolders.HeaderViewHolder(view)
            }
            TYPE_MANUAL -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.listitem_instance, parent, false)
                _root_ide_package_.it.bereadysoftware.assistant.viewHolders.ManualSetupViewHolder(
                    view,
                    onManualSetupClicked,
                )
            }
            else -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.listitem_loading, parent, false)
                _root_ide_package_.it.bereadysoftware.assistant.viewHolders.LoadingViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (holder is it.bereadysoftware.assistant.viewHolders.InstanceViewHolder && position <= servers.size) {
            holder.server = servers[position - 1]
        } else if (holder is it.bereadysoftware.assistant.viewHolders.ManualSetupViewHolder) {
            holder.text.setText(commonR.string.manual_setup)
        } else if (holder is it.bereadysoftware.assistant.viewHolders.HeaderViewHolder) {
            if (position == 0) {
                holder.headerTextView.setText(commonR.string.list_header_instances)
            } else {
                holder.headerTextView.setText(commonR.string.other)
            }
        }
    }

    override fun getItemCount() = min(
        servers.size + 3,
        4,
    )

    override fun getItemViewType(position: Int): Int {
        return when {
            position == 0 || position == this.itemCount - 2 -> TYPE_HEADER
            position == this.itemCount - 1 -> TYPE_MANUAL
            servers.size > 0 -> TYPE_INSTANCE
            else -> TYPE_LOADING
        }
    }
}
