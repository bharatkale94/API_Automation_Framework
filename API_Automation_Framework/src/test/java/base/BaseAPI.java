package base;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

public class BaseAPI {

    /**
     * Purpose:
     * BaseAPI initializes a reusable requestSpecification
     * for all the api test cases
     * <p>
     * Responsibilities:
     * - Read Base URL
     * - Configure common header
     * - Enable request response logging
     * <p>
     * Author: Bharat Kale
     */

    protected RequestSpecification requestSpecification;

    public void setupRequestSpecification() {

        requestSpecification =
                new RequestSpecBuilder()

                        .setBaseUri(ConfigReader.getProperty("baseURL"))

                        .addHeader("Content-Type", "application/json")

                        .log(LogDetail.ALL)

                        .build();
    }
}
