package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static api.SpecBuilder.getRequestSpec;
import static api.SpecBuilder.getResponseSpec;


// Re-usable methods across all features like PlaylistAPI ,AlbumAPI,ArtistAPI ..etc.
public class BaseApi {

    public static Response post(Object requestPlaylist,String path,String token){
        return RestAssured.given()
                .spec(getRequestSpec())
                .auth().oauth2(token)
//                .header("Authorization","Bearer "+token)
                .body(requestPlaylist)
                .when()
                .post(path)
                .then()
                .spec(getResponseSpec())
                .extract()
                .response();

    }

    public static Response get(String path,String token){
        return RestAssured.given()
                .spec(getRequestSpec())
                .auth().oauth2(token)
//                .header("Authorization","Bearer "+token)
                .when()
                .get(path)
                .then()
                .spec(getResponseSpec())
                .extract()
                .response();

    }

    public static Response put(Object requestPlaylist,String path,String token){
        return RestAssured.given()
                .spec(getRequestSpec())
                .auth().oauth2(token)
//                .header("Authorization","Bearer "+token)
                .body(requestPlaylist)
                .when()
                .put(path)
                .then()
                .extract().response();

    }
// used for token manager class
    public static Response postAccessToken(Map<String,String > formParams){
        return RestAssured.given()
                .spec(SpecBuilder.getAccountRequestSpec())
                .formParams(formParams)
                .when()
                .post(ROUTES.API.value+ROUTES.TOKEN.value)
                .then()
                .spec(getResponseSpec())
                .extract().response();
    }
}
