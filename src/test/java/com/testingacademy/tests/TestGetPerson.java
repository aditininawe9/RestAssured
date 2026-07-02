package com.testingacademy.tests;

import com.testingacademy.helpers.PersonServiceHelper;
import com.testingacademy.model.Person;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import static org.testng.Assert.assertFalse;

public class TestGetPerson {
    private PersonServiceHelper personServiceHelper;

    @BeforeClass
    public void init() {
        personServiceHelper = new PersonServiceHelper();
    }

    @Test
    public void testGetPerson() {
        List<Person> personList = personServiceHelper.getAllPerson();
        assertFalse(personList.isEmpty(), "Person List is not true");

    }
}
