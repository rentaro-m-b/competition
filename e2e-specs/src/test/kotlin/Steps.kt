
import com.microsoft.playwright.Page.ScreenshotOptions
import com.microsoft.playwright.Playwright
import com.thoughtworks.gauge.Step
import org.assertj.core.api.Assertions
import java.nio.file.Paths


class Steps {
    private var vowels: HashSet<Char?>? = null

    @Step("try playwright")
    fun tryPlaywright() {
        Playwright.create().use { playwright ->
            val browser = playwright.webkit().launch()
            val page = browser.newPage()
            page.navigate("https://playwright.dev/")
            page.screenshot(
                ScreenshotOptions().apply {
                    path = Paths.get("example.png")
                }
            )
        }
    }

    @Step("Vowels in English language are <vowelString>.")
    fun setLanguageVowels(vowelString: String) {
        vowels = HashSet<Char?>()
        for (ch in vowelString.toCharArray()) {
            vowels!!.add(ch)
        }
    }

    @Step("The word <word> has <expectedCount> vowels.")
    fun verifyVowelsCountInWord(word: String, expectedCount: Int) {
        val actualCount = countVowels(word)
        Assertions.assertThat(expectedCount).isEqualTo(actualCount)
    }

    @Step("Almost all words have vowels <wordsTable>")
    fun verifyVowelsCountInMultipleWords(wordsTable: com.thoughtworks.gauge.Table) {
        for (row in wordsTable.getTableRows()) {
            val word: String = row.getCell("Word")
            val expectedCount: Int = row.getCell("Vowel Count").toInt()
            val actualCount = countVowels(word)

            Assertions.assertThat(expectedCount).isEqualTo(actualCount)
        }
    }

    private fun countVowels(word: String): Int {
        var count = 0
        for (ch in word.toCharArray()) {
            if (vowels!!.contains(ch)) {
                count++
            }
        }
        return count
    }
}