package com.testingacademy.tests;

import com.testingacademy.helpers.PersonServiceHelper;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestDeletePerson {
    private PersonServiceHelper personServiceHelper;

    @BeforeClass
    public void init() {
        personServiceHelper = new PersonServiceHelper();
    }

    @Test
    public void testDeletePerson() {
        String id = personServiceHelper.deletePerson(2).jsonPath().getString("id");;
        System.out.println(id);
    }
}
