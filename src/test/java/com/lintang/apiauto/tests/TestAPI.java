package com.lintang.apiauto.tests;

import com.lintang.apiauto.requests.StudentRequest;
import com.lintang.apiauto.utilities.TestConfig;
import com.lintang.apiauto.utilities.TestData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;

public class TestAPI {

    String token;
    String siswaId;
    String testEmail = "lintang" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";

    // 1. Register
    @Test
    public void testRegister() {

        RestAssured.baseURI = TestConfig.BASE_URL;

        JSONObject requestBody = new JSONObject();

        requestBody.put("nama", "Lintang Y");
        requestBody.put("email", testEmail);
        requestBody.put("password", "Password123");

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/api/auth/register");

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
    }

    // 2. Login
    @Test(dependsOnMethods = "testRegister")
    public void testLogin() {

        RestAssured.baseURI = TestConfig.BASE_URL;

        JSONObject requestBody = new JSONObject();

        requestBody.put("email", testEmail);
        requestBody.put("password", "Password123");

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/api/auth/login");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(),200,"Login gagal!");
        Assert.assertTrue(response.jsonPath().getBoolean("success"),"Login tidak berhasil!");

        token = response.jsonPath().getString("data.token");

        Assert.assertNotNull(token, "Token tidak ditemukan!");
    }

    // 3. Get All Student
    @Test(dependsOnMethods = "testLogin")
    public void testGetAllStudent() {

        RestAssured.baseURI = TestConfig.BASE_URL;

        Response response = StudentRequest.getAllStudent(token);

        response.then()
                .log().all()
                .assertThat()
                .statusCode(200);

        Assert.assertTrue(response.jsonPath().getBoolean("success"));
    }

    // 4. Get Student By ID
    @Test(dependsOnMethods = "testGetAllStudent")
    public void testGetStudentById() {

        String id = "9e9380c9-4a8c-4b19-8b05-b5005eae94a3";

        Response response = given().log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/siswa/" + id);

        response.then().log().all()
                .assertThat().statusCode(200);

        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(response.jsonPath().getString("data.nama"),"Siti Aminah");
    }

    // 5. Create Student
    @Test(dependsOnMethods = "testGetStudentById")
    public void testCreateStudent() {
        JSONObject data = TestData.readJson("src/test/resources/testdata.json");

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("nis", data.getString("studentNis"));
        bodyObj.put("nama", data.getString("studentName"));
        bodyObj.put("kelas", data.getString("studentClass"));
        bodyObj.put("jurusan", data.getString("studentMajor"));
        bodyObj.put("email", data.getString("studentEmail"));
        bodyObj.put("telepon", data.getString("studentPhone"));
        bodyObj.put("alamat", data.getString("studentAddress"));

        Response response = given().log().all()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(bodyObj.toString())
                .when()
                .post("/api/siswa");

        response.then().log().all()
                .assertThat()
                .statusCode(201);

        Assert.assertTrue(response.jsonPath().getBoolean("success"),"Create Student gagal!");
        Assert.assertEquals(response.jsonPath().getString("data.nama"),"Intan Shalsabila");

        siswaId = response.jsonPath().getString("data.id");
        System.out.println("ID Siswa Baru: " + siswaId);

        Assert.assertNotNull(siswaId,"ID siswa baru tidak ditemukan!");
    }

    // 6. Update Student
    @Test(dependsOnMethods = "testCreateStudent")
    public void testUpdateStudent() {

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("nama", "Zhanieth");
        bodyObj.put("email", "zhanieth00@example.com");

        Response response = given().log().all()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(bodyObj.toString())
                .when()
                .put("/api/siswa/" + siswaId);

        response.then().log().all()
                .assertThat()
                .statusCode(200);

        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(response.jsonPath().getString("data.nama"),"Zhanieth");
    }

    // 7. Delete Student
    @Test(dependsOnMethods = "testUpdateStudent")
    public void testDeleteStudent() {

        Response response = given().log().all()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/api/siswa/" + siswaId);

        response.then().log().all()
                .assertThat()
                .statusCode(200);

        Assert.assertTrue(response.jsonPath().getBoolean("success"));
    }

    //Negatif Test
    @Test(dependsOnMethods = "testLogin")
    public void testNegativeCreateStudent() {
        RestAssured.baseURI = TestConfig.BASE_URL;

        JSONObject bodyObj = new JSONObject();

        bodyObj.put("nis", "9999999999");
        bodyObj.put("nama", "");
        bodyObj.put("kelas", "X-IPA-1");
        bodyObj.put("jurusan", "IPA");
        bodyObj.put("email", "negative.test@example.com");
        bodyObj.put("telepon", "+6281234567890");
        bodyObj.put("alamat", "Jl. Anggrek No.1");

        Response response = given().log().all()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(bodyObj.toString())
                .when()
                .post("/api/siswa");

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.jsonPath().getString("error"),"Validasi gagal: Nama hanya boleh mengandung huruf dan spasi");
    }
}