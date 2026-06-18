import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;

class GeneratedRestAssuredFunctionalTest {
    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "http://localhost:57061");

    @Test
    void POST__api_register_returns_success_UserController() {
        // Tests: UserController → POST /api/register
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/api/register")
        .then()
            .statusCode(200);
    }

    @Test
    void POST__api_login_returns_success_UserController() {
        // Tests: UserController → POST /api/login
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/api/login")
        .then()
            .statusCode(200);
    }

    @Test
    void DELETE__api_delete_returns_success_UserController() {
        // Tests: UserController → DELETE /api/delete
        given()
            .baseUri(BASE_URL)
        .when()
            .delete("/api/delete")
        .then()
            .statusCode(200);
    }

    @Test
    void Spring_Boot_actuator_health_endpoint_responds() {
        // Tests: SpringBootActuator → GET /actuator/health
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/actuator/health")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }
}
