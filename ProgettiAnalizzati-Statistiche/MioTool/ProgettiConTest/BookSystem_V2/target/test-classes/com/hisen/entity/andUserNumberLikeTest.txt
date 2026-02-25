package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberLikeTest {

    @Test
    public void testAndUserNumberLike() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserNumberLike("value");
        assertNotNull(criteria);
        // add more assertions if necessary
    }

}
