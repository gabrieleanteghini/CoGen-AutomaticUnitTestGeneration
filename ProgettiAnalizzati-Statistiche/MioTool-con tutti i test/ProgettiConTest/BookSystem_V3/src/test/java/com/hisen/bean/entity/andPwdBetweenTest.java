package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.bean.entity.UserInfoExample.Criteria;

public class andPwdBetweenTest {

    @Test
    public void testAndPwdBetween() {
        // Arrange
        UserInfoExample example = new UserInfoExample();
        String value1 = "value1";
        String value2 = "value2";

        // Act
        Criteria result = example.andPwdBetween(value1, value2);

        // Assert
        assertNotNull(result);
        // Add more assertions if needed
    }
}
