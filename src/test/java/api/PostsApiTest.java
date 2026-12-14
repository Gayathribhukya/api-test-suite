package api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * REST API tests against the public JSONPlaceholder API.
 * Covers status codes, response bodies, create/update/delete requests,
 * query filtering, and edge cases.
 */
public class PostsApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test(description = "GET /posts/1 returns the expected post")
    public void getSinglePost_returnsCorrectData() {
        given()
            .when().get("/posts/1")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1));
    }

    @Test(description = "GET /posts returns the full list of 100 posts")
    public void getAllPosts_returns100Items() {
        given()
            .when().get("/posts")
            .then()
            .statusCode(200)
            .body("$", hasSize(100));
    }

    @Test(description = "POST /posts creates a resource and echoes the data")
    public void createPost_returns201AndEchoesTitle() {
        String body = "{\"title\":\"hello\",\"body\":\"world\",\"userId\":1}";

        given()
            .contentType(ContentType.JSON)
            .body(body)
            .when().post("/posts")
            .then()
            .statusCode(201)
            .body("title", equalTo("hello"))
            .body("userId", equalTo(1));
    }

    @Test(description = "GET for a post that does not exist returns 404 (edge case)")
    public void getMissingPost_returns404() {
        given()
            .when().get("/posts/99999")
            .then()
            .statusCode(404);
    }

    @DataProvider(name = "validPostIds")
    public Object[][] validPostIds() {
        return new Object[][] {{1}, {25}, {50}, {100}};
    }

    @Test(dataProvider = "validPostIds", description = "Valid ids all return matching posts")
    public void getPostById_returnsMatchingId(int id) {
        given()
            .when().get("/posts/" + id)
            .then()
            .statusCode(200)
            .body("id", equalTo(id));
    }

    @Test(description = "PUT /posts/1 updates the post")
    public void updatePost_returns200AndUpdatedTitle() {
        String body = "{\"id\":1,\"title\":\"updated\",\"body\":\"text\",\"userId\":1}";

        given()
            .contentType(ContentType.JSON)
            .body(body)
            .when().put("/posts/1")
            .then()
            .statusCode(200)
            .body("title", equalTo("updated"));
    }

    @Test(description = "DELETE /posts/1 returns 200")
    public void deletePost_returns200() {
        given()
            .when().delete("/posts/1")
            .then()
            .statusCode(200);
    }

    @Test(description = "Filtering posts by userId returns 10 posts")
    public void filterPostsByUser_returns10Items() {
        given()
            .queryParam("userId", 1)
            .when().get("/posts")
            .then()
            .statusCode(200)
            .body("$", hasSize(10));
    }

    @Test(description = "GET /users/1 returns the expected user")
    public void getUser_returnsCorrectName() {
        given()
            .when().get("/users/1")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("username", equalTo("Bret"));
    }
}