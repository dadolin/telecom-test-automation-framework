package com.seda.tests.api;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.equalTo;

public class BookingApiTest {

    private static final String BASE_URI = "http://localhost:3001";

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

    @Test(groups = {"api", "smoke"})
    public void getBookingWithUnknownIdReturns404(){
        given()
                .baseUri(BASE_URI)
        .when()
                .get("/booking/99999")
        .then()
                .statusCode(404);
    }
    @Test(groups = {"api", "smoke"})
    public void createBookingSavesNewBooking(){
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
                .body("booking.totalprice", equalTo(250))
                .body("booking.lastname",equalTo("Test"))
                .body("booking.bookingdates.checkin", equalTo("2027-01-10"))
                .extract().path("bookingid");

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
}

