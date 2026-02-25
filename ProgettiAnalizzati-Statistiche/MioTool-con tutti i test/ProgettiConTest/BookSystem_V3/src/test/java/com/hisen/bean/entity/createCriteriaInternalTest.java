package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class createCriteriaInternalTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testCreateCriteriaInternal() {
        Criteria criteria = userInfoExample.createCriteriaInternal();

        assertNotNull(criteria);
        // Add any additional assertions here
    }
}
