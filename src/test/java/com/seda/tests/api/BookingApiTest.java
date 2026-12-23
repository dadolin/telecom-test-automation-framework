package com.seda.tests.api;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;         // isteği başlatan metot
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class BookingApiTest {


    private static final String BASE_URI = "http://localhost:3001";



    // TEST 1: Rezervasyon listesi geliyor mu?
    @Test(groups = {"api", "smoke"})
    public void getBookingsReturnsList() {
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].bookingid", notNullValue());
    }

    // TEST 2: Tek rezervasyonun detayı geliyor mu?
    @Test(groups = {"api", "smoke"})
    public void getBookingByIdReturnsDetails() {
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking/1")
                .then()
                .log().body()
                .statusCode(200)
                .body("firstname", notNullValue())
                .body("totalprice", notNullValue())
                .body("bookingdates.checkin", notNullValue());
    }

    // TEST 3: Olmayan rezervasyon istenirse 404 dönüyor mu?
    @Test(groups = {"api", "smoke"})
    public void getBookingWithUnknownIdReturns404() {
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking/99999")
                .then()
                .statusCode(404);
    }

    // TEST 4: Yeni rezervasyon oluşturuluyor ve kaydediliyor mu?
    @Test(groups = {"api", "smoke"})
    public void createBookingSavesNewBooking() {
        String requestBody = """
                {
                  "firstname": "Ayse",
                  "lastname": "Test",
                  "totalprice": 250,
                  "depositpaid": true,
                  "bookingdates": {
                    "checkin": "2027-01-10",
                    "checkout": "2027-01-15"
                  },
                  "additionalneeds": "Kahvalti"
                }
                """;

        // 1) Oluştur ve numarasını sakla
        int bookingId =
                given()
                        .baseUri(BASE_URI)
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .body("booking.firstname", equalTo("Ayse"))
                        .body("booking.lastname", equalTo("Test"))
                        .body("booking.totalprice", equalTo(250))
                        .body("booking.bookingdates.checkin", equalTo("2027-01-10"))
                        .extract().path("bookingid");

        // 2) Tekrar sor: gerçekten kaydedilmiş mi?
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Ayse"))
                .body("lastname", equalTo("Test"))
                .body("totalprice", equalTo(250))
                .body("bookingdates.checkin", equalTo("2027-01-10"));
    }



    // TEST 5: Token ile rezervasyon güncelleniyor mu?
    @Test(groups = {"api", "smoke"})
    public void updateBookingWithTokenChangesBooking() {

        String token = createToken();
        int bookingId = createBooking();

        // PUT kaydın tamamını değiştirir, bu yüzden bütün alanları gönderiyoruz
        String updatedBody = """
                {
                  "firstname": "Ayse",
                  "lastname": "Test",
                  "totalprice": 400,
                  "depositpaid": true,
                  "bookingdates": {
                    "checkin": "2027-01-10",
                    "checkout": "2027-01-20"
                  },
                  "additionalneeds": "Kahvalti"
                }
                """;

        // 1) Güncelle
        given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .cookie("token", token)                      // giriş kartımı göster
                .body(updatedBody)
                .when()
                .put("/booking/" + bookingId)                // PUT = var olan kaydı güncelle
                .then()
                .statusCode(200);

        // 2) Tekrar sor: değişiklik kaydedilmiş mi?
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("totalprice", equalTo(400))            // 250 idi, 400 olmalı
                .body("bookingdates.checkout", equalTo("2027-01-20"));
    }

    // TEST 6: Token olmadan güncelleme engelleniyor mu?
    @Test(groups = {"api", "smoke"})
    public void updateBookingWithoutTokenReturns403() {
        int bookingId = createBooking();

        given()
                .baseUri(BASE_URI)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }

    // TEST 7: Token ile rezervasyon siliniyor mu?
    @Test(groups = {"api", "smoke"})
    public void deleteBookingWithTokenRemovesBooking() {
        String token = createToken();
        int bookingId = createBooking();


        given()
                .baseUri(BASE_URI)
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);


        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(404);
    }



    // Giriş yapar ve token'ı geri verir
    private String createToken() {
        String loginBody = """
                {
                  "username": "admin",
                  "password": "password123"
                }
                """;

        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(loginBody)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("token", notNullValue())               // token gelmezse burada dur
                .extract().path("token");
    }

    // Yeni rezervasyon oluşturur ve numarasını geri verir
    private int createBooking() {
        String requestBody = """
                {
                  "firstname": "Ayse",
                  "lastname": "Test",
                  "totalprice": 250,
                  "depositpaid": true,
                  "bookingdates": {
                    "checkin": "2027-01-10",
                    "checkout": "2027-01-15"
                  },
                  "additionalneeds": "Kahvalti"
                }
                """;

        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().path("bookingid");
    }
}