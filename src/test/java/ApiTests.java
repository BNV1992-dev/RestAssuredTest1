import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTests {

    @BeforeAll
    public static void setup() {
        // Отключаем проверку SSL для всех запросов в этом классе
        RestAssured.useRelaxedHTTPSValidation();
        // Базовый URI тоже можно задать один раз
        RestAssured.baseURI = "https://qa-stand-login.inzhenerka.tech/api";
    }

    @Test
    void getUserTestuser2() {

        given()
                .queryParam("API_KEY", "API_KEY123")
                .when()
                .get("/users/testuser2")
                .then()
                .log().all()
                .statusCode(200)
                .body("username", equalTo("testuser2"));
    }

    @Test
    void getAdminUser() {

        given()
                .queryParam("API_KEY", "API_KEY123")
                .when()
                .get("/users/admin")
                .then()
                .log().all()
                .statusCode(200)
                .body("username", equalTo("admin"));
    }

    @Test
    void updateUserTestuser2() {
        String requestBody = """
    {
        "admin": false,
        "age": 45,
        "description": "Привет! Я - счастливый студент ИнженеркаТех и я сегодня изучил REST API",
        "jobtitle": "Старший Тестировщик",
        "name": "Владимир Тестировович",
        "password": "password123",
        "username": "testuser2"
    }
    """;


        given()
                .contentType("application/json")
                .queryParam("API_KEY", "API_KEY123")
                .body(requestBody)
                .when()
                .put("/users/testuser2")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    void createNewUser() {
        String requestBody = """
    {
        "admin": false,
        "age": 45,
        "description": "Привет! Я - студент ИнженеркаТех",
        "jobtitle": "Старший Тестировщик",
        "name": "Владимир Тестировович",
        "password": "password123",
        "username": "testuser11"
    }
    """;


        given()
                .contentType("application/json")
                .queryParam("API_KEY", "API_KEY123")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(200);
    }
}
