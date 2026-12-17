package com.booking.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.booking.endpoints.BookingEndPoints;

import io.restassured.response.Response;

public class VerifyGetBookingRequests extends Base {

	@Test
	public void testGetAllBookingsWithValidRequest() {

		logger.info("Starting testGetAllBookingsWithValidRequest");

		Response response = BookingEndPoints.getBookings();

		// response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);

		logger.info("All bookings retrieved successfully");
	}

	@Test
	public void testGetAllBookingsWithJsonAcceptHeader() {

		logger.info("Starting testGetAllBookingsWithJsonAcceptHeader");

		Response response = BookingEndPoints.getBookings("application/json");

		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);

		Assert.assertTrue(response.getContentType().contains("application/json"));

		logger.info("JSON response validated successfully");
	}
	
	@Test
    public void testGetAllBookingsWithXmlAcceptHeader() {

        logger.info("Starting testGetAllBookingsWithXmlAcceptHeader");

        Response response =
                BookingEndPoints.getBookings("application/xml");

        //response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("Actual Content Type: " + response.getContentType());
        logger.info("Response Body: " + response.getBody().asString());
        Assert.assertTrue(
                response.getContentType().contains("application/xml"));

        logger.info("XML response validated successfully");
    }

    // TC_GET_004
    @Test
    public void testGetAllBookingsResponseIsNotEmpty() {

        logger.info("Starting testGetAllBookingsResponseIsNotEmpty");

        Response response = BookingEndPoints.getBookings();

        //response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        List<Integer> bookingIds = response.jsonPath().getList("bookingid");

        Assert.assertNotNull(bookingIds);

        Assert.assertFalse(bookingIds.isEmpty());

        logger.info("Booking ID list is not empty");
    }

   
    @Test
    public void testGetAllBookingsResponseContainsValidIds() {

        logger.info("Starting testGetAllBookingsResponseContainsValidIds");

        Response response = BookingEndPoints.getBookings();

        //response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        List<Integer> bookingIds = response.jsonPath().getList("bookingid");

        Assert.assertNotNull(bookingIds);

        for (Integer id : bookingIds) {

            Assert.assertNotNull(id);

            Assert.assertTrue(id > 0, "Invalid booking ID: " + id);

            logger.info("Validated booking ID: " + id);
        }

        logger.info("All booking IDs are valid");
    }
}
