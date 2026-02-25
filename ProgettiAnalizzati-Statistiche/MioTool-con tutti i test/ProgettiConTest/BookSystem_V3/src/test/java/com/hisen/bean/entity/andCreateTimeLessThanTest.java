package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Date;

public class andCreateTimeLessThanTest {

    @Test
    void testAndCreateTimeLessThan() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date(); // Replace with appropriate date value

        // Existing assertion
        assertNotNull(result);

        // New assertions
        Criteria result = example.andCreateTimeLessThan(value);

        // Test if the generated Criteria object has the expected properties
        assertEquals(value, result.getValue());
        assertEquals("create_time <", result.getOperator());
        assertEquals("createTime", result.getProperty());

        // Test if the method updates the original example object correctly
        assertEquals(example, result);
    }

    @Test
    void testAndCreateTimeLessThan_NullValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = null;

        // Existing assertion
        assertNotNull(result);

        // New assertions
        Criteria result = example.andCreateTimeLessThan(value);

        // Test if the generated Criteria object has the expected properties
        assertNull(result.getValue());
        assertEquals("create_time <", result.getOperator());
        assertEquals("createTime", result.getProperty());

        // Test if the method updates the original example object correctly
        assertEquals(example, result);
    }

    @Test
    void testAndCreateTimeLessThan_DifferentOperator() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date(); // Replace with appropriate date value

        // Existing assertion
        assertNotNull(result);

        // New assertions
        Criteria result = example.andCreateTimeLessThanOrEqual(value);

        // Test if the generated Criteria object has the expected properties
        assertEquals(value, result.getValue());
        assertEquals("create_time <=", result.getOperator());
        assertEquals("createTime", result.getProperty());

        // Test if the method updates the original example object correctly
        assertEquals(example, result);
    }
}
