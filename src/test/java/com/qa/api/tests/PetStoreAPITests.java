package com.qa.api.tests;

import com.qa.api.helpers.APIRequestHelper;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static org.hamcrest.Matchers.*;

public class PetStoreAPITests {
    private APIRequestHelper apiHelper;
    private static final Logger logger = LogManager.getLogger(PetStoreAPITests.class);
    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    @BeforeClass
    public void setup() {
        logger.info("Setting up API tests");
        apiHelper = new APIRequestHelper(BASE_URL);
        apiHelper.setContentType("application/json");
    }

    @Test(description = "Verify GET pet by ID")
    public void testGetPetById() {
        logger.info("Test: Get Pet By ID");
        
        Response response = apiHelper
                .newRequest()
                .addPathParam("petId", "1")
                .get("/pet/{petId}");
        
        response.then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("name", notNullValue());
        
        Assert.assertEquals(response.getStatusCode(), 200, "Expected 200 status code");
        logger.info("✓ Get pet by ID test passed");
    }

    @Test(description = "Verify POST create new pet")
    public void testCreatePet() {
        logger.info("Test: Create Pet");
        
        String petPayload = "{\n" +
                "  \"name\": \"Doggie\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"available\"\n" +
                "}";
        
        Response response = apiHelper
                .newRequest()
                .setContentType("application/json")
                .setBody(petPayload)
                .post("/pet");
        
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("✓ Create pet test passed");
    }

    @Test(description = "Verify PUT update pet")
    public void testUpdatePet() {
        logger.info("Test: Update Pet");
        
        String updatePayload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"name\": \"UpdatedDoggie\",\n" +
                "  \"status\": \"sold\"\n" +
                "}";
        
        Response response = apiHelper
                .newRequest()
                .setContentType("application/json")
                .setBody(updatePayload)
                .put("/pet");
        
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("✓ Update pet test passed");
    }

    @Test(description = "Verify DELETE pet")
    public void testDeletePet() {
        logger.info("Test: Delete Pet");
        
        Response response = apiHelper
                .newRequest()
                .addHeader("api_key", "special-key")
                .addPathParam("petId", "9999")
                .delete("/pet/{petId}");
        
        Assert.assertEquals(response.getStatusCode(), 200, "Failed to delete pet");
        logger.info("✓ Delete pet test passed");
    }

    @Test(description = "Verify GET pets by status")
    public void testGetPetsByStatus() {
        logger.info("Test: Get Pets By Status");
        
        Response response = apiHelper
                .newRequest()
                .addQueryParam("status", "available")
                .get("/pet/findByStatus");
        
        response.then()
                .statusCode(200)
                .body("size()", greaterThan(0));
        
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("✓ Get pets by status test passed");
    }

    @Test(description = "Verify API response time")
    public void testAPIResponseTime() {
        logger.info("Test: API Response Time");
        
        Response response = apiHelper
                .newRequest()
                .addPathParam("petId", "1")
                .get("/pet/{petId}");
        
        long responseTime = response.getTime();
        logger.info("Response Time: " + responseTime + " ms");
        
        Assert.assertTrue(responseTime < 5000, "Response time exceeded 5 seconds");
        response.then().statusCode(200);
        logger.info("✓ Response time test passed");
    }

    @Test(description = "Verify invalid pet ID returns error")
    public void testGetInvalidPet() {
        logger.info("Test: Get Invalid Pet");
        
        Response response = apiHelper
                .newRequest()
                .addPathParam("petId", "99999999")
                .get("/pet/{petId}");
        
        Assert.assertNotEquals(response.getStatusCode(), 200, "Should not return 200 for invalid pet");
        logger.info("✓ Invalid pet test passed");
    }

    @Test(description = "Verify API headers in response")
    public void testResponseHeaders() {
        logger.info("Test: Response Headers");
        
        Response response = apiHelper
                .newRequest()
                .addPathParam("petId", "1")
                .get("/pet/{petId}");
        
        response.then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"));
        
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("✓ Response headers test passed");
    }

    @AfterClass
    public void teardown() {
        logger.info("Tearing down API tests");
    }
}
