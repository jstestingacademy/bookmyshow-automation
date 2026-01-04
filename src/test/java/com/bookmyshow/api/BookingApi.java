package com.bookmyshow.api;

import java.util.Map;



import com.bookmyshow.utils.ConfigReader;
import com.github.dockerjava.transport.DockerHttpClient.Response;

public class BookingApi {

    public static Response lockSeats(String showId, int seats) {

        return given()
                .baseUri(ConfigReader.get("api.url"))
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "showId", showId,
                        "seatCount", seats
                ))
                .when()
                .post("/booking/lockSeats")
                .then()
                .statusCode(200)
                .extract().response();
    }
}
