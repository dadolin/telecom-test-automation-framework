package com.seda.tests.api;

import org.testng.annotations.Test;

// "import static": metodu sınıf adını yazmadan kullanmamızı sağlar.
// RestAssured.given() yerine kısaca given() yazarız.
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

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
        given().baseUri(BASE_URI)
                .when()
                .get("/booking/99999")
                .then().statusCode(404);
    }
}

