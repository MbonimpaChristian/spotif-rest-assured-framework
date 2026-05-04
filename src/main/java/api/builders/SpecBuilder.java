package api.builders;

import api.utils.ConfigLoader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.getInstance().getBaseUri())
                .setBasePath(ConfigLoader.getInstance().getBasePath())
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification getAccountRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.getInstance().getAccountBaseUri())
                .setBasePath(ConfigLoader.getInstance().getAccountBasePath())
                .setContentType(ContentType.URLENC)
                .log(LogDetail.ALL)
                .build();
    }
}