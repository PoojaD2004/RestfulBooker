package com.booking.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.booking.payloads.Booking;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BookingEndPoints {

	public static Response createBooking(Booking payload) {
		Response response = given().contentType(ContentType.JSON).body(payload).when().post(Routes.createBooking_url);
		return response;
	}

	public static Response getBookings() {
		Response response = given().when().get(Routes.getBooking_url);
		return response;
	}

	public static Response getBookings(String acceptType) {

		Response response = given().header("Accept", acceptType).when().get(Routes.getBooking_url);

		return response;
	}

	public static Response getAllBookings() {

		return given().when().get(Routes.getBooking_url);
	}

	public static Response getAllBookings(String acceptType) {

		return given().header("Accept", acceptType).when().get(Routes.getBooking_url);
	}

	public static Response getAllBookings(Map<String, String> queryParams) {

		return given().queryParams(queryParams).when().get(Routes.getBooking_url);
	}

	public static Response getBookingById(String bookingId) {

		return given().pathParam("id", bookingId).when().get(Routes.getALlBookingID_url);
	}

	public static Response getBookingById(String bookingId, String acceptType) {

		return given().header("Accept", acceptType).pathParam("id", bookingId).when().get(Routes.getALlBookingID_url);
	}

	public static Response updateBooking(Booking payload) {
		Response response = given().contentType("application/json").accept("application/json").cookie("token=abc123")
				.body(payload).when().put(Routes.updateBooking_url);
		return response;
	}

	public static Response partialUpdateBooking(Booking payload) {
		Response response = given().contentType("application/json").accept("application/json").cookie("token=abc123")
				.body(payload).when().patch(Routes.partialUpdateBooking_url);
		return response;
	}

//	public static Response deleteBooking(Booking payload) {
//		Response response=given()
//				.contentType("application/json")
//				.auth()
//				.when()
//				.delete(Routes.deleteBooking_url);
//		return response;
//	}
}
