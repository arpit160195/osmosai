package com.osmosai.api.base;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.osmosai.api.auth.AuthStrategy;
import com.osmosai.api.exceptions.ApiExecutionException;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class BaseApiClient {

    protected RequestSpecification requestWithCred;
    protected ObjectMapper mapper = new ObjectMapper();

    protected BaseApiClient(AuthStrategy authStrategy) {
        this.requestWithCred = RequestSpecFactory.getRequestSpec();
        authStrategy.apply(this.requestWithCred);
    }

    protected <T> T postWithCredWithResourceCreate(String endpoint, Object body, Class<T> responseType) {
        Response response = requestWithCred.body(body)
                .post(endpoint)
                .then()
                .spec(ResponseSpecFactory.createdResponseSpec())
                .extract()
                .response();

        try{
            return mapper.readValue(response.getBody().asString(),responseType);
        } catch(Exception e){
            throw new ApiExecutionException(e.getMessage());
        }
    }

    protected <T> T postWithCredWithNoResourceCreate(String endpoint, Object body, Class<T> responseType) {
        Response response = requestWithCred.body(body)
                .post(endpoint)
                .then()
                .spec(ResponseSpecFactory.successResponseSpec())
                .extract()
                .response();

        try{
            return mapper.readValue(response.getBody().asString(),responseType);
        } catch(Exception e){
            throw new ApiExecutionException(e.getMessage());
        }
    }

    protected <T> T get(String endpoint, Class<T> responseType) {
        Response response =  requestWithCred.get(endpoint)
                .then()
                .spec(ResponseSpecFactory.successResponseSpec())
                .extract()
                .response();

        try{
            return mapper.readValue(response.getBody().asString(),responseType);
        } catch(Exception e){
            throw new ApiExecutionException(e.getMessage());
        }
    }

    protected <T> T getWithParams(String endpoint, Map<String, Integer> params, Class<T> responseType) {
        Response response =  requestWithCred.params(params).get(endpoint)
                .then()
                .spec(ResponseSpecFactory.successResponseSpec())
                .extract()
                .response();

        try{
            return mapper.readValue(response.getBody().asString(),responseType);
        } catch(Exception e){
            throw new ApiExecutionException(e.getMessage());
        }
    }

    protected <T> T postWithCredErrored(String endpoint, Object body, Class<T> responseType, int statusCode) {
        return requestWithCred.body(body)
                .post(endpoint)
                .then()
                .spec(ResponseSpecFactory.errorResponseSpec(statusCode))
                .extract()
                .as(responseType);
    }

}
