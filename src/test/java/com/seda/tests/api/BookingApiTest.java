package com.seda.tests.api;

import io.restassured.http.ContentType;
import io.restassured.internal.RequestSpecificationImpl;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;         // isteği başlatan metot
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import com.seda.api.models.Booking;
import com.seda.api.models.BookingDates;

import static org.testng.Assert.assertEquals;

import com.seda.framework.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookingApiTest {


    private static final RequestSpecification REQUEST_SPEC = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.getProperty("api.url"))
            .setContentType(ContentType.JSON)
            .build();


    // TEST 1: Rezervasyon listesi geliyor mu?
    @Test(groups = {"api", "smoke"})
    public void getBookingsReturnsList() {
        given()
                .spec(REQUEST_SPEC)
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
                .spec(REQUEST_SPEC)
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
                .spec(REQUEST_SPEC)
                .when()
                .get("/booking/99999")
                .then()
                .statusCode(404);
    }

    // TEST 4: Yeni rezervasyon oluşturuluyor ve kaydediliyor mu?
    @Test(groups = {"api", "smoke"})
    public void createBookingSavesNewBooking() {
        Booking booking = buildBooking();

        int bookingId = given()
                .spec(REQUEST_SPEC)
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Ayse"))
                .body("booking.lastname", equalTo("Test"))
                .body("booking.totalprice", equalTo(250))
                .body("booking.bookingdates.checkin", equalTo("2027-01-10"))
                .extract().path("bookingid");

        Booking savedBooking = given()
                .spec(REQUEST_SPEC)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract().as(Booking.class);

        assertEquals(savedBooking.getFirstname(), booking.getFirstname());
        assertEquals(savedBooking.getLastname(), booking.getLastname());
        assertEquals(savedBooking.getTotalprice(), booking.getTotalprice());
        assertEquals(savedBooking.getBookingdates().getCheckin(), booking.getBookingdates().getCheckin());
    }


    // TEST 5: Token ile rezervasyon güncelleniyor mu?
    @Test(groups = {"api", "smoke"})
    public void updateBookingWithTokenChangesBooking() {

        String token = createToken();
        int bookingId = createBooking();

        Booking updateBooking = buildBooking();
        updateBooking.setTotalprice(400);
        updateBooking.getBookingdates().setCheckout("2027-01-20");

        // 1) Güncelle
        given()
                .spec(REQUEST_SPEC)
                .cookie("token", token)                      // giriş kartımı göster
                .body(updateBooking)
                .when()
                .put("/booking/" + bookingId)                // PUT = var olan kaydı güncelle
                .then()
                .statusCode(200);

        // 2) Tekrar sor: değişiklik kaydedilmiş mi?
        given()
                .spec(REQUEST_SPEC)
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
                .spec(REQUEST_SPEC)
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
                .spec(REQUEST_SPEC)
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);


        given()
                .spec(REQUEST_SPEC)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(404);
    }

    //TEST 8: Cevabın yapısı şemaya uyuyor mu?
    @Test(groups = {"api", "smoke"})
    public void getBookingMatchesJsonSchema() {
        int bookingId = createBooking();

        given()
                .spec(REQUEST_SPEC)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));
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
                .spec(REQUEST_SPEC)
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

        return given()
                .spec(REQUEST_SPEC)
                .body(buildBooking())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().path("bookingid");
    }

    private Booking buildBooking() {
        BookingDates dates = new BookingDates();
        dates.setCheckin("2027-01-10");
        dates.setCheckout("2027-01-15");

        Booking booking = new Booking();
        booking.setFirstname("Ayse");
        booking.setLastname("Test");
        booking.setTotalprice(250);
        booking.setDepositpaid(true);
        booking.setBookingdates(dates);
        booking.setAdditionalneeds("Kahvalti");

        return booking;
    }
}