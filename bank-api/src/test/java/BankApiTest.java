import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BankApiTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost:8080/api/accounts";
    }

    @Test
    public void testCreateAccount() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"accountNumber\":\"12345\",\"accountHolder\":\"John Doe\",\"balance\":5000.0}")
        .when()
            .post()
        .then()
            .statusCode(200)
            .body("accountNumber", equalTo("12345"))
            .body("accountHolder", equalTo("John Doe"))
            .body("balance", equalTo(5000.0f));
    }

    @Test
    public void testGetAllAccounts() {
        when()
            .get()
        .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(0));
    }

    @Test
    public void testGetAccountById() {
        given()
            .pathParam("id", 1)
        .when()
            .get("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    public void testUpdateAccount() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"accountNumber\":\"67890\",\"accountHolder\":\"Jane Doe\",\"balance\":10000.0}")
            .pathParam("id", 1)
        .when()
            .put("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(404)));
    }

    @Test
    public void testDeleteAccount() {
        given()
            .pathParam("id", 1)
        .when()
            .delete("/{id}")
        .then()
            .statusCode(anyOf(is(200), is(204), is(404)));
    }
}
