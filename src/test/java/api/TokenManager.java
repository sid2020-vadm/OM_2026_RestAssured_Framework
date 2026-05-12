package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.ConfigLoader;


import java.io.IOException;
import java.time.Instant;
import java.util.HashMap;

public class TokenManager {
    private static String access_token;
    private static Instant expiry_time;

    public synchronized static String getToken(){
  try {
      if(access_token == null || Instant.now().isAfter(expiry_time)){
          System.out.println("Renewing Token");
          Response response = renewToken();
          access_token = response.path("access_token");
          int expiryDurationInSeconds = response.path("expires_in");
          expiry_time = Instant.now().plusSeconds(expiryDurationInSeconds-300);
      }else {
          System.out.println("Token is good to use");
      }
  }catch (Exception e){
      throw new RuntimeException("Abort! Failed to renew token..");
  }
        return access_token;
    }

    private static Response renewToken() throws IOException {
        HashMap<String,String> formParams = new HashMap<>();
        formParams.put("client_id", ConfigLoader.getInstance().getClientId());
        formParams.put("client_secret",ConfigLoader.getInstance().getClientSecret());
        formParams.put("refresh_token",ConfigLoader.getInstance().getRefreshToken());
        formParams.put("grant_type",ConfigLoader.getInstance().getGrantType());

//        formParams.put("client_id","a515b18dfccb437281e5c728310b9cef");
//        formParams.put("client_secret","70ec79d8ee714f4c8ededbf72620f594");
//        formParams.put("refresh_token","AQDLLxfA_ILroQFcP-UXEp46Zet83LesS83P38R6TshbxXMHjGQW0BqU_kP73n6HlhzZURxJskF5HCOlHxr5Yxl9_Z5JKiZWpw3osAYaiuPk5ga8gybapLj_FTMQl6z3klc");
//        formParams.put("grant_type","refresh_token");

        Response response = BaseApi.postAccessToken(formParams);

//        Response response= RestAssured.given()
//                .baseUri("https://accounts.spotify.com")
//                .contentType(ContentType.URLENC)
//                .formParams(formParams)
//                .log().all()
//                .when()
//                .post("/api/token")
//                .then()
//                .spec(SpecBuilder.getResponseSpec())
//                .extract().response();

        if(response.statusCode() != 200){
            throw new RuntimeException("Abort! renew Token failed");
        }
        return response;




    }
}
