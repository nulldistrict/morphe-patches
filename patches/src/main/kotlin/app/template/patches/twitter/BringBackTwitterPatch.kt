package app.template.patches.twitter

import app.morphe.patcher.patch.resourcePatch
import app.morphe.patcher.patch.patch

private const val TWITTER_BLUE = "#1d9bf0"

private val TWITTER_BIRD_PATH =
    "M23.643,4.937c-0.835,0.37 -1.732,0.62 -2.675,0.733 0.962,-0.576 1.7,-1.49 " +
    "2.048,-2.578 -0.9,0.534 -1.897,0.922 -2.958,1.13 -0.85,-0.904 -2.06,-1.47 " +
    "-3.4,-1.47 -2.572,0 -4.658,2.086 -4.658,4.66 0,0.364 0.042,0.718 0.12,1.06 " +
    "-3.873,-0.195 -7.304,-2.05 -9.602,-4.868 -0.4,0.69 -0.63,1.49 -0.63,2.342 " +
    "0,1.616 0.823,3.043 2.072,3.878 -0.764,-0.025 -1.482,-0.234 -2.11,-0.583v0.06" +
    "c0,2.257 1.605,4.14 3.737,4.568 -0.392,0.106 -0.803,0.162 -1.227,0.162 -0.3," +
    "0 -0.593,-0.028 -0.877,-0.082 0.593,1.85 2.313,3.198 4.352,3.234 -1.595,1.25 " +
    "-3.604,1.995 -5.786,1.995 -0.376,0 -0.747,-0.022 -1.112,-0.065 2.062,1.323 " +
    "4.51,2.093 7.14,2.093 8.57,0 13.255,-7.098 13.255,-13.254 0,-0.2 -0.005,-0.402 " +
    "-0.014,-0.602 0.91,-0.658 1.7,-1.477 2.323,-2.41z"

private val TWITTER_BIRD_SPLASH_PATH =
    "M205.66,112.13c-4.254,1.885 -8.823,3.158 -13.627,3.734 4.9,-2.934 8.66,-7.59 " +
    "10.432,-13.132 -4.584,2.72 -9.663,4.696 -15.067,5.756 -4.33,-4.605 -10.493,-7.488 " +
    "-17.32,-7.488 -13.1,0 -23.726,10.626 -23.726,23.737 0,1.854 0.214,3.657 0.61,5.4 " +
    "-19.727,-0.994 -37.204,-10.443 -48.91,-24.797 -2.036,3.515 -3.208,7.59 -3.208,11.93 " +
    "0,8.23 4.192,15.5 10.554,19.754 -3.892,-0.127 -7.55,-1.192 -10.748,-2.97v0.306" +
    "c0,11.497 8.175,21.088 19.035,23.268 -1.997,0.54 -4.09,0.825 -6.25,0.825 -1.528," +
    "0 -3.02,-0.143 -4.467,-0.418 3.02,9.423 11.782,16.29 22.168,16.473 -8.125,6.367 " +
    "-18.358,10.162 -29.472,10.162 -1.915,0 -3.805,-0.112 -5.664,-0.33 10.503,6.738 " +
    "22.973,10.66 36.37,10.66 43.652,0 67.517,-36.155 67.517,-67.513 0,-1.02 -0.025," +
    "-2.048 -0.07,-3.066 4.634,-3.35 8.658,-7.522 11.832,-12.275l0.01,-0.015z"

private fun twitterBirdVector(size: String, viewportSize: String, pathData: String, fillColor: String = "#ffffffff") =
    """
    <?xml version="1.0" encoding="utf-8"?>
    <vector xmlns:android="http://schemas.android.com/apk/res/android"
        android:height="${size}dp"
        android:width="${size}dp"
        android:viewportWidth="$viewportSize"
        android:viewportHeight="$viewportSize">
        <path
            android:fillColor="$fillColor"
            android:pathData="$pathData"/>
    </vector>
    """.trimIndent()

private val bringBackTwitterResourcePatch = resourcePatch {
    execute {
        // Replace app name
        val strings = get("res/values/strings.xml")
        strings.writeText(
            strings.readText().replace(
                "<string name=\"APP_NAME\">X</string>",
                "<string name=\"APP_NAME\">Twitter</string>"
            )
        )

        // Replace launcher foreground icon (X logo → Twitter bird)
        get("res/drawable/ic_launcher_foreground.xml", copy = false).writeText(
            twitterBirdVector("108", "288", TWITTER_BIRD_SPLASH_PATH)
        )

        // Replace notification icon
        get("res/drawable/ic_stat_x.xml", copy = false).writeText(
            twitterBirdVector("24", "24", TWITTER_BIRD_PATH)
        )

        // Replace splash screen icon
        get("res/drawable/splash_screen_icon.xml", copy = false).writeText(
            twitterBirdVector("192", "288", TWITTER_BIRD_SPLASH_PATH)
        )

        // Replace animated splash icon path with bird
        val animatedSplash = get("res/drawable/_splash_screen_icon_animated__0_res_0x7f0800dc.xml")
        val splashXml = animatedSplash.readText()
        val xPathRegex = Regex("""android:pathData="[^"]*"""")
        animatedSplash.writeText(
            xPathRegex.replaceFirst(splashXml, """android:pathData="$TWITTER_BIRD_SPLASH_PATH"""")
        )

        // Change launcher background color to Twitter blue
        val colors = get("res/values/colors.xml")
        colors.writeText(
            colors.readText().replace(
                "<color name=\"ic_launcher_background\">#000000</color>",
                "<color name=\"ic_launcher_background\">$TWITTER_BLUE</color>"
            )
        )

        // Replace pull-to-refresh Lottie logo
        val lottieFile = get("res/raw/x_refresh_logo.json")
        if (lottieFile.exists()) {
            val lottieResource = this::class.java.classLoader
                ?.getResourceAsStream("twitter/bringbacktwitter/raw/x_refresh_logo.json")
            if (lottieResource != null) {
                lottieFile.writeBytes(lottieResource.readBytes())
            }
        }
    }
}

@Suppress("unused")
val bringBackTwitterPatch = patch(
    name = "Bring back Twitter",
    description = "Restores Twitter branding: bird logo, app name, splash screen, and blue color scheme.",
    default = true,
) {
    compatibleWith(TWITTER_COMPATIBILITY)
    category("Twitter")

    dependsOn(bringBackTwitterResourcePatch)

    execute {}
}
