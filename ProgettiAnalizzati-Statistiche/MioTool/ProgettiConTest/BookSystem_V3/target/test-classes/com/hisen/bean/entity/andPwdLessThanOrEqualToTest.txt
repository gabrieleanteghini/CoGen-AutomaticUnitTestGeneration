package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdLessThanOrEqualToTest {

    @Test
    public void testAndPwdLessThanOrEqualTo() {
        // Setup
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = new Criteria();
        String value = "testValue";

        // Execute
        Criteria result = userInfoExample.andPwdLessThanOrEqualTo(value);

        // Verify
        assertEquals(criteria.getCriterion(), result.getCriterion());
        assertEquals(criteria.getValue(), result.getValue());
        assertEquals(criteria.getProperty(), result.getProperty());

        // Teardown
        // Clean up any resources if needed
    }
}
