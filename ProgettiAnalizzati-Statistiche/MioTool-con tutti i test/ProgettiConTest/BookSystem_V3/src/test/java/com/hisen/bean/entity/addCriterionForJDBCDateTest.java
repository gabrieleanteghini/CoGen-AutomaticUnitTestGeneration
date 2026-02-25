package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addCriterionForJDBCDateTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAddCriterionForJDBCDate() {
        // Test case 1: value1 and value2 are not null
        String condition1 = "condition1";
        Date value1 = new Date();
        Date value2 = new Date();
        String property1 = "property1";

        assertDoesNotThrow(() -> userInfoExample.addCriterionForJDBCDate(condition1, value1, value2, property1));

        // Test case 2: value1 is null, value2 is not null
        String condition2 = "condition2";
        Date value3 = null;
        Date value4 = new Date();
        String property2 = "property2";

        RuntimeException exception2 = assertThrows(RuntimeException.class,
                () -> userInfoExample.addCriterionForJDBCDate(condition2, value3, value4, property2));
        assertEquals("Between values for " + property2 + " cannot be null", exception2.getMessage());

        // Test case 3: value1 is not null, value2 is null
        String condition3 = "condition3";
        Date value5 = new Date();
        Date value6 = null;
        String property3 = "property3";

        RuntimeException exception3 = assertThrows(RuntimeException.class,
                () -> userInfoExample.addCriterionForJDBCDate(condition3, value5, value6, property3));
        assertEquals("Between values for " + property3 + " cannot be null", exception3.getMessage());

        // Test case 4: value1 is null, value2 is null
        String condition4 = "condition4";
        Date value7 = null;
        Date value8 = null;
        String property4 = "property4";

        RuntimeException exception4 = assertThrows(RuntimeException.class,
                () -> userInfoExample.addCriterionForJDBCDate(condition4, value7, value8, property4));
        assertEquals("Between values for " + property4 + " cannot be null", exception4.getMessage());
    }
}
