package spotify.oauth.Tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import test.java.Pojo.playlist.Playlist;
import test.java.api.ApplicationApi.PlayListAPI;
import test.java.utils.DataLoader;

import java.io.IOException;

public class PlaylistTests {

//    RequestSpecification requestSpecification;
//    ResponseSpecification responseSpecification;
//    String accessToken = "BQAIh7eZzSEcUdfQr1EhKwDD2JtNViEFSth-Q7oDdWi5pEUGAbF5qlvVGnto_aRn9XNg6sOpxLzC_sJZEbjXP1FHH3f7reLeYF39e2hOay_EZTICKb-mBLYRs8hkuypIL66hHPIhy-Nvstbu8ejOE1TTJ4EYOpu_r_RyE8hTVt3muW8XqAckNHlhpjDvP_Gt1s-heGqWqoBmw-hRk9-dMID7-tk0ErQJmMQTzQZPGjjg9RyYgay7nM0OBXRDYQbdNtgYmgWVtTCjDCk2kefu928gw6ZD36FsTG5XuwUMFin29-TuCLxT0vFCi0EM";

//    @BeforeClass
//    public void beforeClass(){
//        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
//        requestSpecBuilder.setBaseUri("https://api.spotify.com")
//                .setBasePath("/v1")
//                .addHeader("Authorization","Bearer "+accessToken)
//                .setContentType(ContentType.JSON)
//                .log(LogDetail.ALL);
//        requestSpecification = requestSpecBuilder.build();
//
//       Response specifiacaion
//        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
//        responseSpecBuilder
//                .expectContentType(ContentType.JSON)
//                .log(LogDetail.ALL);
//
//        responseSpecification = responseSpecBuilder.build();
//    }
    public Playlist playlistBuilder(String name, String description,boolean _public){
        Playlist requestPlaylist = new Playlist();
        requestPlaylist.setName(name);
        requestPlaylist.setDescription(description);
        requestPlaylist.setJsonMemberPublic(_public);
        return requestPlaylist;
    }

    public void assertPlaylistEqual(Playlist responsePlaylist,Playlist requestPlaylist){
        MatcherAssert.assertThat(responsePlaylist.getName(),
                Matchers.is(Matchers.equalTo(requestPlaylist.getName())));
        MatcherAssert.assertThat(responsePlaylist.getDescription(),
                Matchers.is(Matchers.equalTo(requestPlaylist.getDescription())));
    }

    public void assertStatusCode(int actualStatusCode,int expectedStatusCode){
        MatcherAssert.assertThat(actualStatusCode, Matchers.is(Matchers.equalTo(expectedStatusCode)));
    }

    @Test
    public void createPlaylistTest() throws IOException {
//        String paylosd = "{\n" +
//                "    \"name\": \"New Playlist 21-01-2026\",\n" +
//                "    \"description\": \"New playlist description 21-01-2026\",\n" +
//                "    \"public\": false\n" +
//                "}";
        Playlist requestPlaylist = playlistBuilder("Pojo Playlist 2026","new Pojo desc",false);
//        Playlist requestPlaylist = new Playlist();
//        requestPlaylist.setName("Pojo Playlist 2026");
//        requestPlaylist.setDescription("new Pojo desc");
//        requestPlaylist.setJsonMemberPublic(false);

        Response response =PlayListAPI.post(requestPlaylist);

//        MatcherAssert.assertThat(response.statusCode(), Matchers.is(Matchers.equalTo(201)));
        assertStatusCode(response.statusCode(),201);

        Playlist responsePlaylist = response.as(Playlist.class);

//         Playlist responsePlaylist= RestAssured.given()
//                .spec(getRequestSpec())
//                .body(requestPlaylist)
//                .when()
//                .post("/users/31ku2vepsy3k2zo5sfpqtardsq64/playlists")
//                .then()
//                .spec(getResponseSpec())
//                .assertThat()
//                .statusCode(201)
//                .extract()
//                .response()
//                .as(Playlist.class);
            assertPlaylistEqual(responsePlaylist,requestPlaylist);

//        MatcherAssert.assertThat(responsePlaylist.getName(),
//                Matchers.is(Matchers.equalTo(requestPlaylist.getName())));
//        MatcherAssert.assertThat(responsePlaylist.getDescription(),
//                Matchers.is(Matchers.equalTo(requestPlaylist.getDescription())));

    }

    @Test
    public void getPlaylistTest() throws IOException {

        Playlist requestPlaylist = new Playlist();
        requestPlaylist.setName("Pojo Playlist 2026");
        requestPlaylist.setDescription("new Pojo desc");
        requestPlaylist.setJsonMemberPublic(false);
//        String playlistId = "6RFP1qyIj54HM5Sh2GxRnY";
        Response response = PlayListAPI.get(DataLoader.getInstance().getPlaylistId());
        MatcherAssert.assertThat(response.statusCode(),Matchers.is(Matchers.equalTo(200)));

        Playlist responsePlaylist = response.as(Playlist.class);

//        RestAssured.given()
//                .spec(getRequestSpec())
//                .when()
//                .get("/playlists/6RFP1qyIj54HM5Sh2GxRnY")
//                .then()
//                .spec(getResponseSpec())
//                .assertThat()
//                .statusCode(200)
//                .body("name", Matchers.is(Matchers.equalTo("Updated New Playlist 21-01-2026")));

    }

    @Test
    public void updatePlaylistTest() throws IOException {
//        String paylosd1 = "{\n" +
//                "    \"name\": \"abcd 21-01-2026\",\n" +
//                "    \"description\": \"New description 21-01-2026\",\n" +
//                "    \"public\": false\n" +
//                "}";

        Playlist requestPlaylist = new Playlist();
        requestPlaylist.setName("updated pojo name");
        requestPlaylist.setDescription("updated Pojo desc");
        requestPlaylist.setJsonMemberPublic(false);
//        String playlistId = "631pLu0lRn65CrIgBcdG4j";
        Response response= PlayListAPI.put(requestPlaylist, DataLoader.getInstance().getUpdatePlaylistId());
        MatcherAssert.assertThat(response.statusCode(),Matchers.is(Matchers.equalTo(200)));

//        RestAssured.given()
//                .spec(getRequestSpec())
//                .body(requestPlaylist)
//                .when()
//                .put("/playlists/631pLu0lRn65CrIgBcdG4j")
//                .then()
//                .log().all()
//                .assertThat()
//                .statusCode(200);

    }
//  Below test cases are Negative test scenarios
    @Test
    public void CreatePlaylistTestWithoutNameField() throws IOException {
//        String paylosd = "{\n" +
//                "    \"name\": \"\",\n" +
//                "    \"description\": \"New playlist description 21-01-2026\",\n" +
//                "    \"public\": false\n" +
//                "}";

        Playlist requestPlaylist = new Playlist();
        requestPlaylist.setName("");
        requestPlaylist.setDescription("new Pojo desc");
        requestPlaylist.setJsonMemberPublic(false);


        Response response =PlayListAPI.post(requestPlaylist);
        MatcherAssert.assertThat(response.statusCode(), Matchers.is(Matchers.equalTo(400)));

        ErrorRoot responsePojo = response.as(ErrorRoot.class);

//        ErrorRoot responsePojo = RestAssured.given()
//                .spec(getRequestSpec())
//                .body(requestPlaylist)
//                .when()
//                .post("/users/31ku2vepsy3k2zo5sfpqtardsq64/playlists")
//                .then()
//                .spec(getResponseSpec())
//                .assertThat()
//                .statusCode(400)
//                .extract()
//                .as(ErrorRoot.class);
//                .body("error.status", Matchers.is(Matchers.equalTo(400)))
//                .body("error.message", Matchers.is(Matchers.equalTo("Missing required field: name")));

        MatcherAssert.assertThat(responsePojo.getError().getMessage(),
                Matchers.is(Matchers.equalTo("Missing required field: name")));
        MatcherAssert.assertThat(responsePojo.getError().getStatus(),
                Matchers.is(Matchers.equalTo(400)));


    }

    @Test
    public void CreatePlaylistTestExpiredToken() throws IOException {
//        String paylosd = "{\n" +
//                "    \"name\": \"\",\n" +
//                "    \"description\": \"New playlist description 21-01-2026\",\n" +
//                "    \"public\": false\n" +
//                "}";

        Playlist requestPlaylist = new Playlist();
        requestPlaylist.setName("Pojo Playlist 2026");
        requestPlaylist.setDescription("new Pojo desc");
        requestPlaylist.setJsonMemberPublic(false);
        String invliadToken = "123";
        Response response =PlayListAPI.post(requestPlaylist,invliadToken);
        MatcherAssert.assertThat(response.statusCode(), Matchers.is(Matchers.equalTo(401)));

        ErrorRoot responsePojo = response.as(ErrorRoot.class);

//        ErrorRoot responsePojo = RestAssured.given()
//                .baseUri("https://api.spotify.com")
//                .basePath("/v1")
//                .header("Authorization","Bearer "+"12345")
//                .contentType(ContentType.JSON)
//                .log().all()
//                .body(requestPlaylist)
//                .when()
//                .post("/users/31ku2vepsy3k2zo5sfpqtardsq64/playlists")
//                .then()
//                .spec(getResponseSpec())
//                .assertThat()
//                .statusCode(401)
//                        .extract()
//                                .as(ErrorRoot.class);
//                .body("error.status", Matchers.is(Matchers.equalTo(401)))
//                .body("error.message", Matchers.is(Matchers.equalTo("Invalid access token")));

        MatcherAssert.assertThat(responsePojo.getError().getMessage(),
                Matchers.is(Matchers.equalTo("Invalid access token")));
        MatcherAssert.assertThat(responsePojo.getError().getStatus(),
                Matchers.is(Matchers.equalTo(401)));


    }
}
