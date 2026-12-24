package com.seda.api.clients;

import com.seda.api.models.Booking;
import com.seda.framework.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BookingClient {

    private static final RequestSpecification REQUEST_SPEC = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.getProperty("api.url"))
            .setContentType(ContentType.JSON)
            .build();

    public Response createBooking(Booking booking){
        return given()
                .spec(REQUEST_SPEC)
                .body(booking)
                .when()
                .post("/booking");
    }

    public Response getBooking(int bookingId) {
        return given()
                .spec(REQUEST_SPEC)
                .when()
                .get("/booking/" + bookingId);
    }
}
