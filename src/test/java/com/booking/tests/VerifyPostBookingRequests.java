package com.booking.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.booking.endpoints.BookingEndPoints;
import com.booking.payloads.Booking;

import io.restassured.response.Response;

public class VerifyPostBookingRequests extends Base {

	//public Base base;
	@Test
	public void testCreateBooking() {

		logger.info("*** Test create Booking ***");
		Response response = BookingEndPoints.createBooking(Base.bookingPayLoad);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test
	public void testCreateBookingWithEmptyRequestBody() {

		logger.info("*** testCreateBookingWithEmptyRequestBody ***");
		Booking emptyBooking = new Booking();
		Response response = BookingEndPoints.createBooking(emptyBooking);
        //response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 500);
	}
	
	@Test
	public void testCreateBookingWithoutAdditionalNeeds() {

		logger.info("*** testCreateBookingWithoutAdditionalNeeds ***");
	    Booking booking = Base.bookingPayLoad;
	    booking.setAdditionalneeds(null);
	    Response response = BookingEndPoints.createBooking(booking);
	    Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test
	public void testVerifyBookingIdInCreateBookingResponse() {
		logger.info("*** testCreateBookingWithoutAdditionalNeeds ***");
		
	    Response response =
	            BookingEndPoints.createBooking(Base.bookingPayLoad);
        Assert.assertEquals(response.getStatusCode(), 200);

	    int bookingId = response.jsonPath().getInt("bookingid");

	    Assert.assertTrue(bookingId > 0);
	}
}
