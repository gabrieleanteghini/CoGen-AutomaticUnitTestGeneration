package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andAgeNotBetweenTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeNotBetween() {
        // Test with value1 < value2
        int value1 = 10;
        int value2 = 20;
        Criteria expected = userInfoExample.andAgeNotBetween(value1, value2);
        // Check that the returned value is of type Criteria
        assertEquals(Criteria.class, expected.getClass(), "Returned value should be of type Criteria");
        // Add additional assertion if necessary

        // Test with value1 == value2
        value1 = 10;
        value2 = 10;
        expected = userInfoExample.andAgeNotBetween(value1, value2);
        // Check that the returned value is of type Criteria
        assertEquals(Criteria.class, expected.getClass(), "Returned value should be of type Criteria");
        // Add additional assertion if necessary

        // Test with value1 > value2
        value1 = 20;
        value2 = 10;
        expected = userInfoExample.andAgeNotBetween(value1, value2);
        // Check that the returned value is of type Criteria
        assertEquals(Criteria.class, expected.getClass(), "Returned value should be of type Criteria");
        // Add additional assertion if necessary
    }
}
