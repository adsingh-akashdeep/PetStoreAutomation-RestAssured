package api.endpoints;

import api.payloads.UserPOJO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndpoint {
    public static Response createUsers(UserPOJO payload){
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post(Routes.post_url);
        return response;
    }
    public static Response readUser(String username){
        Response response = given()
                .pathParams("username",username)
                .when()
                .get(Routes.get_url);
        return response;
    }
    public static Response updateUser(String username, UserPOJO payload){
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", username)
                .body(payload)
                .when()
                .put(Routes.update_url);
        return response;
    }
    public static Response deleteUser(String username){
        Response response = given()
                .pathParam("username", username)
                .when()
                .delete(Routes.delete_url);
        return response;
    }
}
