package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andAgeIsNotNullTest {

    @Test
    public void testAndAgeIsNotNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andAgeIsNotNull();
        assertNotNull(criteria);
        // Add more assertions if necessary
        // ...
    }
}
