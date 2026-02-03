import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class UserCrudTest {

    private final String BASE_URL = "https://jsonplaceholder.typicode.com/users";

    @Test
    public void testCreateUser() {
        String newUserJson = "{\"name\": \"John Doe\", \"username\": \"johndoe\"}";

        given().
                contentType("application/json").
                body(newUserJson).
        when().
                post(BASE_URL).
        then().
                statusCode(201). // 201 Created
                body("name", equalTo("John Doe"));
    }

    @Test
    public void testUpdateUser() {
        String updatedBody = "{\"name\": \"John Updated\"}";

        given().
                contentType("application/json").
                body(updatedBody).
        when().
                put(BASE_URL + "/1").
        then().
                statusCode(200).
                body("name", equalTo("John Updated"));
    }

    @Test
    public void testDeleteUser() {
        when().
                delete(BASE_URL + "/1").
        then().
                statusCode(200);
    }
}