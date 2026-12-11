package com.honey.apiplayground.factory;

import com.honey.apiplayground.config.environment.EnvironmentVariables;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecificationFactory {

    private RequestSpecificationFactory() {}

    public static RequestSpecification create() {
        return new RequestSpecBuilder()
                .setBaseUri(EnvironmentVariables.getApiBaseUrl())
                .build();
    }

}
