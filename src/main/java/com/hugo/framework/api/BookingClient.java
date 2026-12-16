package com.hugo.framework.api;

import com.hugo.framework.api.models.Booking;
import com.hugo.framework.config.ConfigReader;
import io.qameta.allure.Step;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BookingClient {

    private final RequestSpecification spec = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.get("api.base.url"))
            .setContentType(ContentType.JSON)
            .setAccept("application/json")
            .build();

    @Step("Create booking for {booking.firstname} {booking.lastname}")
    public Response createBooking(Booking booking){
        return given().spec(spec).body(booking).post("/booking");
    }

    @Step("Get booking {id}")
    public Response getBooking(int id) {
        return given().spec(spec).pathParam("id", id).get("/booking/{id}");
    }
}
