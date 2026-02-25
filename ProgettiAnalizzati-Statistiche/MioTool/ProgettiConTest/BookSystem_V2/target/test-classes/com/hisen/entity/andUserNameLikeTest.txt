package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserNameLikeTest {

    @Test
    public void testAndUserNameLike() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserNameLike("John");

        assertNotNull(criteria);
        // Add additional assertions here if needed
    }
}
