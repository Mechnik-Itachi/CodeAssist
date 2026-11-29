package dev.ide.android

object FullScreenAdGate {
    fun adShown() {}
    fun adClosed() {}
    fun runWhenClear(action: () -> Unit) = action()
}
