
import com.microsoft.playwright.Page.GetByRoleOptions
import com.microsoft.playwright.Playwright
import com.microsoft.playwright.options.AriaRole
import com.thoughtworks.gauge.Step


class Steps {
    @Step("I convert 100 JPY to USD")
    fun convertJPYToUSD() {
        Playwright.create().use { playwright ->
            val browser = playwright.chromium().launch()
            val page = browser.newPage()
            page.navigate("http://localhost:4000/money")
            page.getByLabel("amount").fill("100")
            page.getByRole(
                AriaRole.BUTTON,
                GetByRoleOptions().apply {
                    name = "convert"
                }
            ).click()
            page.getByLabel("USD is")
        }
    }
}