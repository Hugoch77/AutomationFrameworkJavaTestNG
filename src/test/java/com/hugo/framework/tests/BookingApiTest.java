package com.hugo.framework.tests;

import com.hugo.framework.api.BookingClient;
import com.hugo.framework.api.models.Booking;
import com.hugo.framework.api.models.BookingDates;
import com.hugo.framework.api.models.CreatedBooking;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingApiTest {

    private final BookingClient bookingClient = new BookingClient();

    @Test(groups = {"smoke", "regression"})
    public void shouldCreateAndRetrieveBooking(){
        Booking booking = new Booking("Hugo", "Chavez", 150, true,
                new BookingDates("2026-01-10", "2026-02-02"), "Breakfast");

        Response createResponse = bookingClient.createBooking(booking);
        Assert.assertEquals(createResponse.statusCode(), 200, "Create booking status code");
        CreatedBooking created = createResponse.as(CreatedBooking.class);
        Assert.assertEquals(created.booking(), booking, "Created booking should match the request");

        Response getResponse = bookingClient.getBooking(created.bookingid());
        Assert.assertEquals(getResponse.statusCode(), 200, "Get booking status code");
        Assert.assertEquals(getResponse.as(Booking.class), booking, "Retrieved booking should match the created one");
    }

    @Test(groups = {"regression"})
    public void shouldReturnNotFoundForUnknownBooking() {
        Response response = bookingClient.getBooking(999999999);
        Assert.assertEquals(response.statusCode(), 404, "Unknown booking status code");
    }
}
