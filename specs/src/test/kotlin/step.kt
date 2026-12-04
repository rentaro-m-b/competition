import com.thoughtworks.gauge.Step
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import org.hamcrest.Matchers.`is`

class StepImplementationKt {
    @Step("Say pong then ping")
    fun healthCheck() {
        When {
            get("/v1/ping")
        } Then {
            body("ping", `is`("pong"))
        }
    }
}