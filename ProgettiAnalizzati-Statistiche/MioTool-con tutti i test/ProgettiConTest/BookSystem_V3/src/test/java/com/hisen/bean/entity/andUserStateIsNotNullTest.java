package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateIsNotNullTest {

    @Test
    public void testAndUserStateIsNotNull() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andUserStateIsNotNull();
        assertNotNull(criteria);
        assertEquals("user_state is not null", criteria.toString());
    }
  
}
