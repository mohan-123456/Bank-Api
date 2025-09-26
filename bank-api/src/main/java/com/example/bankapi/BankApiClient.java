import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BankApiClient {
    private static final String BASE_URL = "http://localhost:8080/api/accounts";

    public static void main(String[] args) {
        // Create Account
        Response postResponse = RestAssured.given()
                .contentType("application/json")
                .body("{\"accountNumber\":\"55555\",\"accountHolder\":\"Alice\",\"balance\":2500.0}")
                .post(BASE_URL);
        System.out.println("POST Response: " + postResponse.asString());

        // Get All Accounts
        Response getResponse = RestAssured.get(BASE_URL);
        System.out.println("GET Response: " + getResponse.asString());

        // Get Account by ID
        Response getByIdResponse = RestAssured.get(BASE_URL + "/1");
        System.out.println("GET By ID Response: " + getByIdResponse.asString());

        // Update Account
        Response updateResponse = RestAssured.given()
                .contentType("application/json")
                .body("{\"accountNumber\":\"77777\",\"accountHolder\":\"Bob\",\"balance\":8000.0}")
                .put(BASE_URL + "/1");
        System.out.println("PUT Response: " + updateResponse.asString());

        // Delete Account
        Response deleteResponse = RestAssured.delete(BASE_URL + "/1");
        System.out.println("DELETE Response: " + deleteResponse.getStatusCode());
    }
}
