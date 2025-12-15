package com.beymen.trello;

import com.beymen.util.TrelloConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Trello üzerinde board, liste ve kart işlemleri test edilecek.
 * Not : Senaryonun tamamını içeren test en sondadır : " fullScenario_createUpdateDeleteCardsAndBoard "
 */
public class TrelloBoardTest {

    @Test
    public void createBoard_shouldReturn200_andId() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        Response response =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Test Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .log().body()
                        .extract().response();

        String boardId = response.jsonPath().getString("id");
        assertNotNull(boardId, "Board id boş olmamalı");

        System.out.println("Oluşturulan board id = " + boardId);
    }

    @Test
    public void createAndDeleteBoard_shouldReturn200() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        String boardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Geçici Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(boardId, "Board id boş olmamalı");

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/boards/" + boardId)
                .then()
                .statusCode(200);
    }

    @Test
    public void createBoardListAndCard_shouldReturnIds() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        String boardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Kart Test Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(boardId, "Board id boş olmamalı");

        String listId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Yapılacaklar")
                        .queryParam("idBoard", boardId)
                        .when()
                        .post("/lists")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(listId, "Liste id boş olmamalı");

        String cardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Test Kartı")
                        .queryParam("idList", listId)
                        .queryParam("desc", "Rest-Assured ile oluşturulan kart")
                        .when()
                        .post("/cards")
                        .then()
                        .statusCode(200)
                        .log().body()
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(cardId, "Kart id boş olmamalı");

        System.out.println("boardId = " + boardId);
        System.out.println("listId  = " + listId);
        System.out.println("cardId  = " + cardId);
    }

    @Test
    public void updateCard_shouldChangeName() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        String boardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Kart Güncelleme Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(boardId, "Board id boş olmamalı");

        String listId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Güncelleme Listesi")
                        .queryParam("idBoard", boardId)
                        .when()
                        .post("/lists")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(listId, "Liste id boş olmamalı");

        String cardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Eski Kart Adı")
                        .queryParam("idList", listId)
                        .when()
                        .post("/cards")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(cardId, "Kart id boş olmamalı");

        String newName = "Güncellenmiş Kart Adı";

        String responseName =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", newName)
                        .when()
                        .put("/cards/" + cardId)
                        .then()
                        .statusCode(200)
                        .log().body()
                        .extract()
                        .jsonPath()
                        .getString("name");

        assertEquals(newName, responseName, "Kart adı beklenen şekilde güncellenmedi");

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/boards/" + boardId)
                .then()
                .statusCode(200);
    }

    @Test
    public void createAndDeleteCard_shouldReturn200() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        String boardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Kart Silme Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(boardId);

        String listId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Silme Listesi")
                        .queryParam("idBoard", boardId)
                        .when()
                        .post("/lists")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(listId);

        String cardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Silinecek Kart")
                        .queryParam("idList", listId)
                        .when()
                        .post("/cards")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(cardId);

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/cards/" + cardId)
                .then()
                .statusCode(200);

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/boards/" + boardId)
                .then()
                .statusCode(200);
    }

    @Test
    public void fullScenario_createUpdateDeleteCardsAndBoard() {
        RestAssured.baseURI = TrelloConfig.getBaseUrl();

        // Tüm senaryo adımları bu testte gerçekleştiriliyor.


        String boardId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Senaryo Board")
                        .when()
                        .post("/boards/")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(boardId);

        String listId =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Senaryo Listesi")
                        .queryParam("idBoard", boardId)
                        .when()
                        .post("/lists")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(listId);

        String cardId1 =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Kart 1")
                        .queryParam("idList", listId)
                        .when()
                        .post("/cards")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        String cardId2 =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", "Kart 2")
                        .queryParam("idList", listId)
                        .when()
                        .post("/cards")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("id");

        assertNotNull(cardId1);
        assertNotNull(cardId2);

        java.util.Random random = new java.util.Random();
        String cardToUpdate = random.nextBoolean() ? cardId1 : cardId2;
        String newName = "Rastgele Güncellenen Kart";

        String responseName =
                given()
                        .queryParam("key", TrelloConfig.getKey())
                        .queryParam("token", TrelloConfig.getToken())
                        .queryParam("name", newName)
                        .when()
                        .put("/cards/" + cardToUpdate)
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("name");

        assertEquals(newName, responseName);

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/cards/" + cardId1)
                .then()
                .statusCode(200);

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/cards/" + cardId2)
                .then()
                .statusCode(200);

        given()
                .queryParam("key", TrelloConfig.getKey())
                .queryParam("token", TrelloConfig.getToken())
                .when()
                .delete("/boards/" + boardId)
                .then()
                .statusCode(200);
    }
}