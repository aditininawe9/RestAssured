package com.testingacademy.helpers;

import com.testingacademy.constants.Endpoints;
import com.testingacademy.model.Person;
import com.testingacademy.utils.ConfigManager;
import io.qameta.allure.internal.shadowed.jackson.core.type.TypeReference;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import java.lang.reflect.Type;
import java.util.List;

public class PersonServiceHelper {
    private static final String BASE_URL = ConfigManager.getInstance().getString("baseUrl");
    private static final String PORT =  ConfigManager.getInstance().getString("port");

    public PersonServiceHelper() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.port = Integer.parseInt(PORT);
        RestAssured.useRelaxedHTTPSValidation();
    }

    public List<Person> getAllPerson() {
        Response response = RestAssured
                .given().log().all()
                .contentType(ContentType.JSON)
                .get(Endpoints.GET_ALL_PERSON)
                .andReturn();

        Type type = new TypeReference<List<Person>>(){}.getType();
        List<Person> personList = response.as(type);
        return personList;
    }

    public Response createPerson() {
        Person person = new Person();
        person.setId("4");
        person.setTitle("Bittu");
        person.setViews(100);

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .when().body(person)
                .post(Endpoints.CREATE_PERSON)
                .andReturn();

        return response;
    }

    public Response updatePerson(Integer id) {
        Person person = new Person();
        person.setId("4");
        person.setTitle("Bittu");
        person.setViews(200);


        Response response = RestAssured.given().contentType(ContentType.JSON)
                .pathParam("id",id)
                .when().body(person)
                .post(Endpoints.UPDATE_PERSON)
                .andReturn();

        return response;
    }

    public Response deletePerson(Integer id) {
        Person person = new Person();
        person.setId("4");
        person.setTitle("Bittu");
        person.setViews(200);


        Response response = RestAssured.given().contentType(ContentType.JSON)
                .pathParam("id",id)
                .when().body(person)
                .post(Endpoints.GET_SINGLE_PERSON)
                .andReturn();

        return response;
    }
}
