
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class UserApiTest {
    private final String BASE_URL = "https://jsonplaceholder.typicode.com/users";

    @Test
    public void testStatusCode() {
        given().
        when().get(BASE_URL).
        then().
                assertThat().
                    statusCode(200);
    }

    @Test
    public void testResponseHeaders() {
        given().
        when().
                get(BASE_URL).
        then().
                assertThat().
                    header("Content-Type", "application/json; charset=utf-8");

    }

    @Test
    public void testResponseBodySize() {
        given().
        when().
            get(BASE_URL).
        then().
            assertThat().
                body("size()", equalTo(10));
    }
}