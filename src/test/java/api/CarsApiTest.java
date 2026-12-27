package api;

import org.example.api.models.Car;
import org.example.api.specs.Specifications;
import org.junit.jupiter.api.*;

import java.util.List;

import static io.restassured.RestAssured.given;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CarsApiTest {

    private static Integer createdCarId;

    @Test
    @Order(1)
    public void createCarTest() {
        Car newCar = Car.builder()
                .brand("Toyota")
                .price(32000)
                .year(2024)
                .build();

        Car createdCar = given()
                .spec(Specifications.requestSpec())
                .body(newCar)
                .when()
                .post("/cars")
                .then()
                .spec(Specifications.responseSpec(201))
                .extract().as(Car.class);

        createdCarId = createdCar.getId();
        Assertions.assertNotNull(createdCarId);
        Assertions.assertEquals("Toyota", createdCar.getBrand());
        Assertions.assertEquals(32000, createdCar.getPrice());
        Assertions.assertEquals(2024, createdCar.getYear());
    }

    @Test
    @Order(2)
    public void getAllCarsTest() {
        List<Car> cars = given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/cars")
                .then()
                .spec(Specifications.responseSpec(200))
                .extract().jsonPath().getList("", Car.class);

        Assertions.assertFalse(cars.isEmpty());
    }

    @Test
    @Order(3)
    public void getCarByIdTest() {
        Car car = given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/cars/" + createdCarId)
                .then()
                .spec(Specifications.responseSpec(200))
                .extract().as(Car.class);

        Assertions.assertEquals(createdCarId, car.getId());
        Assertions.assertEquals("Toyota", car.getBrand());
    }

    @Test
    @Order(4)
    public void fullUpdateCarTest() {
        Car updatedCarRequest = Car.builder()
                .brand("Honda")
                .price(28500)
                .year(2025)
                .build();

        Car updatedCar = given()
                .spec(Specifications.requestSpec())
                .body(updatedCarRequest)
                .when()
                .put("/cars/" + createdCarId)
                .then()
                .spec(Specifications.responseSpec(200))
                .extract().as(Car.class);

        Assertions.assertEquals("Honda", updatedCar.getBrand());
        Assertions.assertEquals(28500, updatedCar.getPrice());
        Assertions.assertEquals(2025, updatedCar.getYear());
    }

    @Test
    @Order(5)
    public void partialUpdateCarTest() {
        Car patchRequest = Car.builder()
                .price(27000)
                .build();

        Car patchedCar = given()
                .spec(Specifications.requestSpec())
                .body(patchRequest)
                .when()
                .patch("/cars/" + createdCarId)
                .then()
                .spec(Specifications.responseSpec(200))
                .extract().as(Car.class);

        Assertions.assertEquals(27000, patchedCar.getPrice());
        Assertions.assertEquals("Honda", patchedCar.getBrand());
    }

    @Test
    @Order(6)
    public void deleteCarTest() {
        given()
                .spec(Specifications.requestSpec())
                .when()
                .delete("/cars/" + createdCarId)
                .then()
                .spec(Specifications.responseSpec(204));

        given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/cars/" + createdCarId)
                .then()
                .spec(Specifications.responseSpec(404));
    }
}
