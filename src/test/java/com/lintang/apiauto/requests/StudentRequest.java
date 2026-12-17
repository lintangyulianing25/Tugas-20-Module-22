package com.lintang.apiauto.requests;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class StudentRequest {

    public static Response getAllStudent(String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/siswa");
    }
}
