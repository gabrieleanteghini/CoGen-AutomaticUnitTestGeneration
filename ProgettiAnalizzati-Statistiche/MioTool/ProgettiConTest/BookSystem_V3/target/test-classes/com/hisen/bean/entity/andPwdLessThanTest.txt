package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdLessThanTest {

    @Test
    public void testAndPwdLessThan() {
        Criteria criteria = new UserInfoExample().andPwdLessThan("123");

        assertNotNull(criteria);
        // Add assertions for other expected behavior if necessary
    }
}
