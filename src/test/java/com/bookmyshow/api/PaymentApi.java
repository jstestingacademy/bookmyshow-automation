package com.bookmyshow.api;

public class PaymentApi {

    public static Response makePayment(String bookingId) {

        return given()
                .baseUri(ConfigReader.get("api.url"))
                .body(Map.of("bookingId", bookingId))
                .when()
                .post("/payment/pay")
                .then()
                .extract().response();
    }
}
