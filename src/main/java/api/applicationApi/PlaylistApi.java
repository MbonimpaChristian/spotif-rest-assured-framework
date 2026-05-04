package api.applicationApi;

import api.builders.SpecBuilder;
import api.constants.Routes;
import api.models.Playlist;
import api.oauth.TokenManager;
import api.utils.ConfigLoader;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PlaylistApi {

    public static Response createPlaylist(Playlist payload) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .body(payload)
                .when()
                .post(Routes.CREATE_PLAYLIST)
                .then()
                .extract()
                .response();
    }
//public static Response createPlaylist(Playlist payload) {
//    return given()
//            .spec(SpecBuilder.getRequestSpec())
//            // This line maps the value from your config to the placeholder in the Route
//            .pathParam("user_id", ConfigLoader.getInstance().getUser())
//            .header("Authorization", "Bearer " + TokenManager.getToken())
//            .body(payload)
//            .when()
//            .post(Routes.CREATE_PLAYLIST)
//            .then()
//            .log().all()
//            .extract()
//            .response();
//}

    public static Response getPlaylist(String playlistId) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .pathParam("playlist_id", playlistId)
                .when()
                .get(Routes.GET_PLAYLIST)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response updatePlaylist(String playlistId, Playlist payload) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .pathParam("playlist_id", playlistId)
                .body(payload)
                .when()
                .put(Routes.UPDATE_PLAYLIST)
                .then()
                .log().all()
                .extract()
                .response();
    }
}