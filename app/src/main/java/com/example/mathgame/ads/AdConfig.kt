package com.example.mathgame.ads

object AdConfig {
    // Ad Placement Switches
    const val SHOW_HOME_BANNER = true
    const val SHOW_GAME_BANNER = false
    const val SHOW_GAME_OVER_BANNER = false
    const val SHOW_STATS_BANNER = false

    // Environment Switch
    const val USE_TEST_ADS = false

    // Ad Unit IDs
    private const val TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111"
    private const val PROD_BANNER_ID = "ca-app-pub-8037253802838898/9487990009"

    /**
     * Returns the appropriate banner Ad Unit ID based on the current environment.
     */
    fun getBannerAdUnitId(): String {
        return if (USE_TEST_ADS) TEST_BANNER_ID else PROD_BANNER_ID
    }
}
