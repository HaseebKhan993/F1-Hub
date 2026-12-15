package pitwall.android

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

/** A real Android activity with simulated Android services, running on the test JVM. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w390dp-h844dp-xhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class PhoneTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun tap(text: String) = ui.onNodeWithText(text).performClick()
    private fun visible(text: String) = ui.onNodeWithText(text).assertIsDisplayed()
    private fun search(term: String) = ui.onNodeWithTag("search").performTextReplacement(term)
    private fun waitFor(text: String) {
        ui.waitUntil(20000) {
            ui.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
        }
    }

    // Capture only the app window, using the native Android graphics renderer.
    private fun capture(name: String) {
        ui.waitForIdle()
        ui.runOnIdle {
            val view = ui.activity.window.decorView
            val image = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
            view.draw(Canvas(image))
            val folder = File("build/phone-preview").apply { mkdirs() }
            File(folder, "$name.png").outputStream().use { image.compress(Bitmap.CompressFormat.PNG, 100, it) }
            image.recycle()
        }
    }

    @Test fun fanJourney() {
        waitFor("Race calendar")
        visible("2026")
        capture("calendar")
        tap("2026")
        tap("2024")
        waitFor("24 OF 24 ROUNDS   /   UTC DATES")
        search("monaco")
        visible("Monaco Grand Prix")
        capture("search")
        tap("Monaco Grand Prix")
        visible("P1")
        visible("P3")
        capture("race")
        ui.onNodeWithTag("details").performScrollToNode(hasText("20"))
        visible("20")
        ui.runOnIdle { ui.activity.onBackPressedDispatcher.onBackPressed() }
        visible("Race calendar")
        tap("Grid")
        tap("Max Verstappen")
        visible("437")
        visible("14")
        capture("driver")
        ui.onNodeWithContentDescription("Back to list").performClick()
        tap("Constructors")
        tap("McLaren")
        visible("666")
        visible("21")
        capture("constructor")
        tap("Standings")
        visible("437 pts")
        capture("standings")
        tap("Constructors")
        visible("666 pts")
        visible("652 pts")
        capture("constructors")
        tap("Titles")
        search("2020")
        visible("Lewis Hamilton")
        visible("7 titles")
        capture("titles")
        tap("Results")
        search("xyz")
        visible("No matches. Try another search.")
        ui.onNodeWithContentDescription("Clear").performClick()
        search("monaco")
        visible("Winner   Charles Leclerc")
        visible("2024")
        capture("results")
    }
}
