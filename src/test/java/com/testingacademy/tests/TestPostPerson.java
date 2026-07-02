package com.testingacademy.tests;

import com.testingacademy.helpers.PersonServiceHelper;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestPostPerson {
    private PersonServiceHelper personServiceHelper;

    @BeforeClass
    public void init() {
        personServiceHelper = new PersonServiceHelper();
    }

    @Test
    public void testPostCreatePerson() {
        String id = personServiceHelper.createPerson().jsonPath().getString("id");
        System.out.println(id);
    }
}
