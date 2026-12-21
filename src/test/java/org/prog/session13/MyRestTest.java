

package org.prog.session13;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.prog.session13.dto.ResultsDto;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class MyRestTest {

    @Test
    public void testRestRequest() {

        RequestSpecification requestSpecification = RestAssured.given();

        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");

        // Добавили location и login
        requestSpecification.queryParam(
                "inc", "gender,name,nat,location,login"
        );

        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 3);

        Response response = requestSpecification.get();

        response.prettyPrint();

        List<String> genders = response.body().path("results[*].gender");

        System.out.println(genders);

        Assert.assertTrue(genders.contains("female"));

        ValidatableResponse validatableResponse = response.then();

        validatableResponse.statusCode(200);

        validatableResponse.body(
                "results[*].gender",
                Matchers.hasItem("female")
        );

        // Проверяем, что название улицы не null
        validatableResponse.body(
                "results[*].location.street.name",
                Matchers.everyItem(Matchers.notNullValue())
        );

        // Проверяем, что номер улицы не null
        validatableResponse.body(
                "results[*].location.street.number",
                Matchers.everyItem(Matchers.notNullValue())
        );

        // Проверяем, что sha256 содержит ровно 64 символа
        validatableResponse.body(
                "results[*].login.sha256",
                Matchers.everyItem(
                        Matchers.matchesPattern("[a-fA-F0-9]{64}")
                )
        );
    }

    @Test
    public void testRestRequest2() {

        RequestSpecification requestSpecification = RestAssured.given();

        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");

        requestSpecification.queryParam("inc", "gender,name,nat");
        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 3);

        Response response = requestSpecification.get();

        response.prettyPrint();

        ResultsDto resultsDto = response.as(ResultsDto.class);

        Assert.assertEquals(resultsDto.getResults().size(), 3);

        // Изменяем gender первого пользователя
        resultsDto.getResults().get(0).setGender("female");

        System.out.println(
                "Gender первого пользователя: "
                        + resultsDto.getResults().get(0).getGender()
        );
    }

    @Test
    public void testRestRequest3() {

        RequestSpecification requestSpecification = RestAssured.given();

        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");

        requestSpecification.queryParam("inc", "gender,name,nat");
        requestSpecification.queryParam("noinfo");

        Response response = requestSpecification.get();

        response.prettyPrint();

        String gender = response.body().path("results[0].gender");
        String nat = response.body().path("results[0].nat");
        String title = response.body().path("results[0].name.title");
        String first = response.body().path("results[0].name.first");
        String last = response.body().path("results[0].name.last");

        System.out.println("Gender: " + gender);
        System.out.println("Nationality: " + nat);
        System.out.println("Title: " + title);
        System.out.println("First name: " + first);
        System.out.println("Last name: " + last);
    }

    @Test
    public void testRestRequest4() {

        ResultsDto dto = RestAssured.given()
                .baseUri("https://randomuser.me/")
                .basePath("/api")
                .queryParam("inc", "gender,name,nat")
                .queryParam("noinfo")
                .queryParam("results", 3)
                .get()
                .then()
                .statusCode(200)
                .body("results[*].gender", Matchers.hasItem("female"))
                .extract()
                .as(ResultsDto.class);

        System.out.println(
                "Количество пользователей: " + dto.getResults().size()
        );
    }

    @Test
    public void chainDEmo() {

        ChainClass chainClass = new ChainClass();

        chainClass.setId("1")
                .setName("chain_1")
                .setValue("value_1");

        System.out.println(chainClass.toString());
    }
}

