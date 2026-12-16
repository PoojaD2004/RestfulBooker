package com.booking.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;

import com.booking.payloads.Booking;
import com.booking.payloads.BookingDates;
import com.github.javafaker.Faker;

public class Base {

	public static Faker faker;
	public static Booking bookingPayLoad;
	public  Logger logger;
	@BeforeMethod
	public void setup() {
		
		logger=LogManager.getLogger(this.getClass());
		logger.info("setup start..");
		faker = new Faker();

	    bookingPayLoad = new Booking();

	    bookingPayLoad.setFirstname(faker.name().firstName());
	    bookingPayLoad.setLastname(faker.name().lastName());
	    bookingPayLoad.setTotalprice(faker.number().numberBetween(100, 1000));
	    bookingPayLoad.setDepositpaid(faker.bool().bool());
	    bookingPayLoad.setAdditionalneeds(faker.food().dish());

	    BookingDates bookingDates = new BookingDates();

	    bookingDates.setCheckin("2026-12-20");
	    bookingDates.setCheckout("2026-12-25");

	    bookingPayLoad.setBookingdates(bookingDates);
	   logger.info("setup end..");
	}
	
	
}
