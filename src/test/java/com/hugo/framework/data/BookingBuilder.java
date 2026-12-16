package com.hugo.framework.data;

import com.hugo.framework.api.models.Booking;
import com.hugo.framework.api.models.BookingDates;
import java.time.LocalDate;

public final class BookingBuilder {

    private final String firstname = "Hugo";
    private final String lastname = "Chavez";
    private final int totalprice = 150;
    private boolean depositpaid = true;
    private final LocalDate checkin = LocalDate.now().plusDays(30);
    private final LocalDate checkout = checkin.plusDays(5);
    private final String additionalneeds = "Breakfast";

    private BookingBuilder() {
        // Use aBooking() to start
    }

    public static BookingBuilder aBooking() {
        return new BookingBuilder();
    }

    public BookingBuilder withDepositPaid(boolean depositpaid) {
        this.depositpaid = depositpaid;
        return this;
    }

    public Booking build() {
        return new Booking(firstname, lastname, totalprice, depositpaid,
                new BookingDates(checkin.toString(), checkout.toString()), additionalneeds);
    }

}
