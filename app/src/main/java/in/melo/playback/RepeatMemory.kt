/*
 * Copyright (C) 2026 Melo Project
 *
 * Licensed under the GNU General Public License, version 3 or later.
 * You may obtain a copy of the License at
 *
 *      https://www.gnu.org/licenses/gpl-3.0.html
 */
package `in`.melo.playback

import android.content.Context
import androidx.media3.common.Player
import `in`.melo.data.preferences.SettingsStore

/** The repeat choice (off, one or all), kept so the next launch can start with it. */
internal object RepeatMemory {
    private const val PREFS = "player_state"
    private const val KEY = "repeat"

    /** The mode a new player starts in: the last one chosen, or off when the setting is off. */
    fun load(context: Context): Int {
        if (!SettingsStore.get(context).settings.value.persistentRepeat) return Player.REPEAT_MODE_OFF
        return when (val saved = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY, Player.REPEAT_MODE_OFF)) {
            Player.REPEAT_MODE_ONE, Player.REPEAT_MODE_ALL -> saved
            else -> Player.REPEAT_MODE_OFF
        }
    }

    fun save(context: Context, mode: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(KEY, mode).apply()
    }
}
