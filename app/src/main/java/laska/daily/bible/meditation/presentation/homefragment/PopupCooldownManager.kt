package laska.daily.bible.meditation.presentation.homefragment

import java.util.Calendar
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PopupCooldownManager @Inject constructor(
    private val cooldownPrefs: PopupCooldownPrefs
) {

    fun canShowPopup(nowMs: Long = System.currentTimeMillis()): Boolean {
        val lastShownMs = cooldownPrefs.lastShownTimestamp
        if (lastShownMs <= 0L) return true

        if (isSameCalendarDay(lastShownMs, nowMs)) {
            return false
        }

        return (nowMs - lastShownMs) >= COOLDOWN_MILLIS
    }

    fun onPopupShown(shownAtMs: Long = System.currentTimeMillis()) {
        cooldownPrefs.lastShownTimestamp = shownAtMs
    }

    private fun isSameCalendarDay(firstMs: Long, secondMs: Long): Boolean {
        val cal1 = Calendar.getInstance().apply { timeInMillis = firstMs }
        val cal2 = Calendar.getInstance().apply { timeInMillis = secondMs }

        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }

    companion object {
        private const val COOLDOWN_DAYS = 5L
        val COOLDOWN_MILLIS: Long = TimeUnit.DAYS.toMillis(COOLDOWN_DAYS)
    }
}