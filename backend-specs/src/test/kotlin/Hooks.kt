import com.thoughtworks.gauge.BeforeSuite
import io.restassured.RestAssured

class Hooks {
    @BeforeSuite
    fun beforeSuite() {
        RestAssured.baseURI = "http://localhost"
        RestAssured.port = 4000
    }
}