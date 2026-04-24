package br.com.rafaelduarteamaral.goldenraspberry.api;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

@QuarkusTest
class AwardResourceIT {

    @Test
    void shouldReturnMinAndMaxAwardIntervals() {
        given()
                .when()
                .get("/producers/intervals")
                .then()
                .statusCode(200)
                .body("min", hasSize(1))
                .body("max", hasSize(1))
                .body("min[0].producer", equalTo("Joel Silver"))
                .body("min[0].interval", equalTo(1))
                .body("min[0].previousWin", equalTo(1990))
                .body("min[0].followingWin", equalTo(1991))
                .body("max[0].producer", equalTo("Matthew Vaughn"))
                .body("max[0].interval", equalTo(13))
                .body("max[0].previousWin", equalTo(2002))
                .body("max[0].followingWin", equalTo(2015));
    }
}
