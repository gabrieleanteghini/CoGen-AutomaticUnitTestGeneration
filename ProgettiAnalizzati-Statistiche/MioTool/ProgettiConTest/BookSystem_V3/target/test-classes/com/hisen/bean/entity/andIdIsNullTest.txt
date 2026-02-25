package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andIdIsNullTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void andIdIsNull_ValidInput_ReturnsCriteria() {
        Criteria criteria = userInfoExample.andIdIsNull();
        assertNotNull(criteria);
    }
}
