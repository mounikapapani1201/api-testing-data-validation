package com.qa.api.helpers;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

public class APIRequestHelper {
    private static final Logger logger = LogManager.getLogger(APIRequestHelper.class);
    private RequestSpecification requestSpec;

    public APIRequestHelper(String baseUrl) {
        logger.info("Initializing API Request Helper with base URL: " + baseUrl);
        RestAssured.baseURI = baseUrl;
        this.requestSpec = RestAssured.given();
    }

    public APIRequestHelper setAuthorizationHeader(String token) {
        logger.info("Setting Authorization header");
        requestSpec.header("Authorization", "Bearer " + token);
        return this;
    }

    public APIRequestHelper setContentType(String contentType) {
        logger.info("Setting Content-Type: " + contentType);
        requestSpec.contentType(contentType);
        return this;
    }

    public APIRequestHelper addHeader(String key, String value) {
        logger.info("Adding header: " + key + " = " + value);
        requestSpec.header(key, value);
        return this;
    }

    public APIRequestHelper addPathParam(String key, String value) {
        logger.info("Adding path parameter: " + key + " = " + value);
        requestSpec.pathParam(key, value);
        return this;
    }

    public APIRequestHelper addQueryParam(String key, String value) {
        logger.info("Adding query parameter: " + key + " = " + value);
        requestSpec.queryParam(key, value);
        return this;
    }

    public APIRequestHelper addQueryParams(Map<String, String> params) {
        logger.info("Adding query parameters: " + params);
        requestSpec.queryParams(params);
        return this;
    }

    public APIRequestHelper setBody(String body) {
        logger.info("Setting request body");
        requestSpec.body(body);
        return this;
    }

    public APIRequestHelper setBody(Object body) {
        logger.info("Setting request body from object");
        requestSpec.body(body);
        return this;
    }

    public Response get(String endpoint) {
        logger.info("Sending GET request to: " + endpoint);
        return requestSpec.get(endpoint);
    }

    public Response post(String endpoint) {
        logger.info("Sending POST request to: " + endpoint);
        return requestSpec.post(endpoint);
    }

    public Response put(String endpoint) {
        logger.info("Sending PUT request to: " + endpoint);
        return requestSpec.put(endpoint);
    }

    public Response patch(String endpoint) {
        logger.info("Sending PATCH request to: " + endpoint);
        return requestSpec.patch(endpoint);
    }

    public Response delete(String endpoint) {
        logger.info("Sending DELETE request to: " + endpoint);
        return requestSpec.delete(endpoint);
    }

    public void reset() {
        logger.info("Resetting request specification");
        this.requestSpec = RestAssured.given();
    }

    public APIRequestHelper newRequest() {
        logger.info("Creating new request specification");
        this.requestSpec = RestAssured.given();
        return this;
    }
}
