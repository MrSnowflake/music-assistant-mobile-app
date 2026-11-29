package io.music_assistant.client.watch

import io.music_assistant.client.watch.data.UserDefaultsPreferences
import io.music_assistant.client.watch.data.WatchPreferences
import platform.WatchKit.WKInterfaceDevice

/** What the preferences look like on watchOS: this watch's own `NSUserDefaults`. */
internal fun defaultWatchPreferences(): WatchPreferences = UserDefaultsPreferences()

/** Shown in the server's session list, so the user can tell the watch from the phone. */
internal fun watchDeviceName(): String =
    "${WKInterfaceDevice.currentDevice().name} (watchOS)"
