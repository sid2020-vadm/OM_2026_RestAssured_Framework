package api;

import api.ROUTES;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {


    public static RequestSpecification getRequestSpec(){
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
     return    requestSpecBuilder
             .setBaseUri(System.getProperty("BASE_URL","https://api.spotify.com")) // TO ENABLE multiple env support via Maven command
//            command to run --> mvn clean test-DBASE_URL="https://api.spotify.com"
//             .setBaseUri("https://api.spotify.com")
                .setBasePath(ROUTES.BASE_PATH.value)
             .addFilter(new AllureRestAssured()) //allure report
//                .addHeader("Authorization","Bearer "+accessToken)
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL).build();
    }

    public static ResponseSpecification getResponseSpec(){
        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
       return responseSpecBuilder
                .expectContentType(ContentType.JSON)
                .log(LogDetail.ALL).build();
    }
// used for token manager class
    public static RequestSpecification getAccountRequestSpec(){
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
        return    requestSpecBuilder
                .setBaseUri(System.getProperty("ACCOUNT_BASE_URI","https://accounts.spotify.com")) // TO ENABLE multiple env support via Maven command
//                mvn clean test-DACCOUNT_BASE_URI="https://accounts.spotify.com"
//                .setBaseUri("https://accounts.spotify.com")
                .addFilter(new AllureRestAssured())  //allure report
                .setContentType(ContentType.URLENC)
                .log(LogDetail.ALL).build();
    }
}
