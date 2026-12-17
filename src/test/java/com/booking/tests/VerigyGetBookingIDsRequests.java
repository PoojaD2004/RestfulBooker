package com.booking.tests;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.booking.endpoints.BookingEndPoints;

import io.restassured.response.Response;

public class VerigyGetBookingIDsRequests extends Base {

	 @Test
	    public void testGetAllBookingIds() {

		    logger.info("testGetAllBookingIds");
	        Response response = BookingEndPoints.getAllBookings();

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	    }

	    @Test
	    public void testGetAllBookingsWithJsonAcceptHeader() {

	    	logger.info("testGetAllBookingsWithJsonAcceptHeader");
	        Response response = BookingEndPoints.getAllBookings("application/json");

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertTrue(response.getContentType().contains("application/json"));
	    }

	    @Test
	    public void testGetAllBookingsWithXmlAcceptHeader() {

	    	logger.info("testGetAllBookingsWithXmlAcceptHeader");
	        Response response = BookingEndPoints.getAllBookings("application/xml");

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	    }

	    @Test
	    public void testGetAllBookingIdsResponseStructure() {

	    	logger.info("testGetAllBookingIdsResponseStructure");
	        Response response = BookingEndPoints.getAllBookings();

	        Assert.assertEquals(response.getStatusCode(), 200);

	        List<Integer> bookingIds =
	                response.jsonPath().getList("bookingid");

	        Assert.assertNotNull(bookingIds);

	        for (Integer bookingId : bookingIds) {
	            Assert.assertNotNull(bookingId);
	            Assert.assertTrue(bookingId > 0);
	        }
	    }

	    @Test
	    public void testGetAllBookingIdsNotNull() {

	    	logger.info("testGetAllBookingIdsNotNull");
	        Response response = BookingEndPoints.getAllBookings();

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertNotNull(response.getBody());
	        Assert.assertFalse(response.getBody().asString().isEmpty());
	    }
	    
	    @Test
	    public void testGetBookingIdsWithInvalidFirstname() {

	    	logger.info("testGetBookingIdsWithInvalidFirstname");
	        Map<String, String> queryParams = new HashMap<>();
	        queryParams.put("firstname", "InvalidFirstName123");

	        Response response = BookingEndPoints.getAllBookings(queryParams);

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertTrue(response.jsonPath().getList("bookingid").isEmpty());
	    }
	    
	    @Test
	    public void testGetBookingIdsWithInvalidLastname() {
            logger.info("testGetBookingIdsWithInvalidLastname");
	        Map<String, String> queryParams = new HashMap<>();
	        queryParams.put("lastname", "InvalidLastName123");

	        Response response = BookingEndPoints.getAllBookings(queryParams);

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertTrue(response.jsonPath().getList("bookingid").isEmpty());
	    }
	    
	    @Test
	    public void testGetBookingIdsWithInvalidCheckinDate() {

	    	logger.info("testGetBookingIdsWithInvalidCheckinDate");
	        Map<String, String> queryParams = new HashMap<>();
	        queryParams.put("checkin", "20-12-2026");

	        Response response = BookingEndPoints.getAllBookings(queryParams);

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	    }
	    
	    @Test
	    public void testGetBookingIdsWithMultipleQueryParams() {
            logger.info("testGetBookingIdsWithMultipleQueryParams");
	        Map<String, String> queryParams = new HashMap<>();
	        queryParams.put("firstname", "Sally");
	        queryParams.put("lastname", "Brown");

	        Response response = BookingEndPoints.getAllBookings(queryParams);

	        //response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);
	    }
}
