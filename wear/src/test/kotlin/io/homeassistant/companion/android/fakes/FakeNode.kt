package it.bereadysoftware.assistantfakes

import com.google.android.gms.wearable.Node

class FakeNode(
    @JvmField
    val displayName: String,
    @JvmField
    val id: String,
    @JvmField
    val isNearby: Boolean,
) : Node {
    override fun getDisplayName(): String = displayName

    override fun getId(): String = id

    override fun isNearby(): Boolean = isNearby
}
