package com.beymen.trello;

import com.beymen.util.TrelloConfig;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

/**
 * Trello API için basit smoke testi.
 */
public class TrelloSmokeTest {

    @Test
    public void getMyProfile_shouldReturn200() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .get("/members/me")
                .then()
                .statusCode(200)
                .log().body();
    }
}