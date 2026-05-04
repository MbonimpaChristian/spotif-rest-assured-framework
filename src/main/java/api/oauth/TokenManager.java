package api.oauth;

import api.builders.SpecBuilder;
import api.utils.ConfigLoader;
import io.restassured.response.Response;

import java.time.Instant;
import java.util.Base64;

import static io.restassured.RestAssured.given;

public class TokenManager {

    private static String accessToken;
    private static Instant expiryTime;

    public static String getToken() {
        try {
            if (accessToken == null || expiryTime == null || Instant.now().isAfter(expiryTime)) {
                System.out.println("Generating new Spotify access token...");
                Response response = renewToken();

                accessToken = response.path("access_token");

                Integer expiresIn = response.path("expires_in");
                expiryTime = Instant.now().plusSeconds(expiresIn - 300);
            } else {
                System.out.println("Using existing Spotify access token...");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to get Spotify access token", e);
        }

        return accessToken;
    }

    private static Response renewToken() {

        String clientId = ConfigLoader.getInstance().getClientId();
        String clientSecret = ConfigLoader.getInstance().getClientSecret();

        System.out.println("CLIENT ID FROM CONFIG = " + clientId);
        System.out.println("CLIENT SECRET FROM CONFIG = " + clientSecret);

        String auth = clientId + ":" + clientSecret;
//        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

//        System.out.println("BASIC AUTH ENCODED = " + encodedAuth);

        Response response =
                given()
                        .spec(SpecBuilder.getAccountRequestSpec())
//                        .header("Authorization", "Basic " + encodedAuth)
                        .formParam("grant_type", ConfigLoader.getInstance().getGrantType())
                        .formParam("refresh_token", ConfigLoader.getInstance().getRefreshToken())
                        .formParam("client_id", "3b269e26d154471e883de2c81a719af1")
                        .formParam("client_secret", "68cafc8c2fff42cbbc8285e98dab9e17")


                        .when()
                        .post("/token")
                        .then()
                        .extract()
                        .response();

        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to renew token. Response: " + response.asString());
        }

        return response;
    }
}