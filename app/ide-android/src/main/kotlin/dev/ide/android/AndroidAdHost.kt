package dev.ide.android

import android.app.Activity
import android.os.SystemClock
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.ide.ui.backend.AdHost
import dev.ide.ui.backend.AdPlacement

internal object UserPresence {
    @Volatile var lastTouchMs: Long = SystemClock.elapsedRealtime()
        private set

    fun touched() {
        lastTouchMs = SystemClock.elapsedRealtime()
    }
}

class AndroidAdHost(
    privacyOptionsRequiredProvider: () -> Boolean = { false },
    onShowPrivacyOptions: () -> Unit = {},
    activityProvider: () -> Activity? = { null },
    installStamp: String? = null,
) : AdHost {
    override val available: Boolean = false

    @Composable
    override fun NativeAd(placement: AdPlacement, modifier: Modifier) = Unit

    fun start() {}
    fun close() {}
}
