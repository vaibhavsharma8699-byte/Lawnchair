package app.lawnchair.gestures.handlers

import android.content.Context
import android.content.Intent
import app.lawnchair.LawnchairLauncher
import app.lawnchair.qsb.LawnQsbLayout
import app.lawnchair.qsb.providers.OneSpot

class OpenOneSpotGestureHandler(context: Context) : GestureHandler(context) {

    override suspend fun onTrigger(launcher: LawnchairLauncher) {
        val intent = Intent("com.onespot.action.LAUNCH_SEARCH")
            .setPackage("com.onespot.launcher")
            .addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP,
            )
        if (LawnQsbLayout.resolveIntent(launcher, intent)) {
            launcher.startActivity(intent)
        } else {
            OneSpot.launch(launcher)
        }
    }
}
