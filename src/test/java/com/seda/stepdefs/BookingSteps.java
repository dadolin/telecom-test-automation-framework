package com.seda.stepdefs;

import com.seda.api.clients.BookingClient;
import com.seda.api.models.Booking;
import com.seda.api.models.BookingDates;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class BookingSteps {

    private final BookingClient bookingClient = new BookingClient();
    private Booking booking;
    private Response response;


    @Given("{string} {string} adına {int} fiyatlı rezervasyon hazırlanır")
    public void rezervasyonHazirlanir(String firstname, String lastname, int totalprice) {
        BookingDates dates = new BookingDates();
        dates.setCheckin("2027-01-10");
        dates.setCheckout("2027-01-15");

        booking = new Booking();
        booking.setFirstname(firstname);
        booking.setLastname(lastname);
        booking.setTotalprice(totalprice);
        booking.setDepositpaid(true);
        booking.setBookingdates(dates);
        booking.setAdditionalneeds("Kahvalti");
    }

    @When("rezervasyon servise gönderilir")
    public void rezervasyonServiseGonderilir() {
        response = bookingClient.createBooking(booking);
    }

    @Then("servis {int} durum kodu döner")
    public void servisDurumKodunuDoner(int durumKodu) {

        Assert.assertEquals(response.statusCode(), durumKodu);
    }

    @Then("kaydedilen rezervasyonun fiyatı {int} olur")
    public void kaydedilenRezervasyonunFiyatiOlur(int expectedPrice) {
        int bookingId = response.path("bookingid");
        Booking savedBooking = bookingClient.getBooking(bookingId).as(Booking.class);
        Assert.assertEquals(savedBooking.getTotalprice(), expectedPrice);
    }
}