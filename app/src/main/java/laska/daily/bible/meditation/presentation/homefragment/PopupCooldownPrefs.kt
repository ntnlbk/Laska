package laska.daily.bible.meditation.presentation.homefragment

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PopupCooldownPrefs @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var lastShownTimestamp: Long
        get() = prefs.getLong(KEY_LAST_SHOWN_MS, 0L)
        set(value) {
            if (value > 0L) {
                prefs.edit().putLong(KEY_LAST_SHOWN_MS, value).commit()
            }
        }

    companion object {
        private const val PREFS_NAME = "popup_cooldown_prefs"
        private const val KEY_LAST_SHOWN_MS = "last_shown_ms"
    }
}