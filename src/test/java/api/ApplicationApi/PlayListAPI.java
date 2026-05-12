package api.ApplicationApi;

import Pojo.playlist.Playlist;
import api.BaseApi;
import api.ROUTES;
import api.TokenManager;
import io.restassured.response.Response;
import utils.ConfigLoader;

import java.io.IOException;

public class PlayListAPI {
//    static String accessToken = "BQAIh7eZzSEcUdfQr1EhKwDD2JtNViEFSth-Q7oDdWi5pEUGAbF5qlvVGnto_aRn9XNg6sOpxLzC_sJZEbjXP1FHH3f7reLeYF39e2hOay_EZTICKb-mBLYRs8hkuypIL66hHPIhy-Nvstbu8ejOE1TTJ4EYOpu_r_RyE8hTVt3muW8XqAckNHlhpjDvP_Gt1s-heGqWqoBmw-hRk9-dMID7-tk0ErQJmMQTzQZPGjjg9RyYgay7nM0OBXRDYQbdNtgYmgWVtTCjDCk2kefu928gw6ZD36FsTG5XuwUMFin29-TuCLxT0vFCi0EM";
    public static Response post(Playlist requestPlaylist) throws IOException {
        return BaseApi.post(requestPlaylist, ROUTES.USERS.value+ "/"+ utils.ConfigLoader.getInstance().getUserId() +ROUTES.PLAYLISTS.value, TokenManager.getToken());
//        return RestAssured.given()
//                .spec(getRequestSpec())
//                .header("Authorization","Bearer "+accessToken)
//                .body(requestPlaylist)
//                .when()
//                .post("/users/31ku2vepsy3k2zo5sfpqtardsq64/playlists")
//                .then()
//                .spec(getResponseSpec())
//                .extract()
//                .response();

    }
//    used for expiredToken testcase
    public static Response post(Playlist requestPlaylist,String Token) throws IOException {

        return BaseApi.post(requestPlaylist,ROUTES.USERS.value+ "/"+ utils.ConfigLoader.getInstance().getUserId() +ROUTES.PLAYLISTS.value,Token);
//        return RestAssured.given()
//                .spec(getRequestSpec())
//                .header("Authorization","Bearer "+Token)
//                .body(requestPlaylist)
//                .when()
//                .post("/users/31ku2vepsy3k2zo5sfpqtardsq64/playlists")
//                .then()
//                .spec(getResponseSpec())
//                .extract()
//                .response();

    }

    public static Response get(String playlistId){
        return BaseApi.get(ROUTES.PLAYLISTS.value+ "/" +playlistId,TokenManager.getToken());
//        return RestAssured.given()
//                .spec(getRequestSpec())
//                .header("Authorization","Bearer "+accessToken)
//                .when()
//                .get("/playlists/"+playlistId)
//                .then()
//                .spec(getResponseSpec())
//                .extract()
//                .response();

    }

    public static Response put(Playlist requestPlaylist,String playlistId){
        return BaseApi.put(requestPlaylist,ROUTES.PLAYLISTS.value+ "/" +playlistId,TokenManager.getToken());
//       return RestAssured.given()
//                .spec(getRequestSpec())
//               .header("Authorization","Bearer "+accessToken)
//                .body(requestPlaylist)
//                .when()
//                .put("/playlists/"+playlistId)
//                .then()
//                .extract().response();

    }
}
