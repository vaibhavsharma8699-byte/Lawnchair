package app.lawnchair.qsb.providers

import android.content.Intent
import app.lawnchair.qsb.ThemingMethod
import app.lawnchair.resolveIntent
import com.android.launcher3.Launcher
import com.android.launcher3.R

data object OneSpot : QsbSearchProvider(
    id = "onespot",
    name = R.string.search_provider_onespot,
    icon = R.drawable.ic_search,
    themedIcon = R.drawable.ic_search,
    themingMethod = ThemingMethod.TINT,
    packageName = "com.onespot.launcher",
    action = "com.onespot.action.LAUNCH_SEARCH",
    website = "https://github.com/vaibhavsharma8699-byte/OneSpot",
    type = QsbSearchProviderType.APP,
) {
    override suspend fun launch(launcher: Launcher, forceWebsite: Boolean) {
        val intent = Intent("com.onespot.action.LAUNCH_SEARCH")
            .setPackage(packageName)
            .addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP,
            )
        if (launcher.resolveIntent(intent) != null) {
            launcher.startActivity(intent)
        } else {
            super.launch(launcher, forceWebsite)
        }
    }
}
