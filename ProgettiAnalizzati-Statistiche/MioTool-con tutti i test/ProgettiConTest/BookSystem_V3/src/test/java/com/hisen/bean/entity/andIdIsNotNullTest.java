package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdIsNotNullTest {

    @Test
    public void testAndIdIsNotNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        UserInfoExample.Criteria result = criteria.andIdIsNotNull();
        assertSame(criteria, result);
        assertNotNull(criteria.getCriteria());
        assertEquals("id is not null", criteria.getCriteria().get(0));
    }

}
