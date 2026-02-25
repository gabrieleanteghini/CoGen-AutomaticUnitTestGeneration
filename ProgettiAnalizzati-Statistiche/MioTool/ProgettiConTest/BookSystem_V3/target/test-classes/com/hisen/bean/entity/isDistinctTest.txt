package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isDistinctTest {

    @Test
    public void testIsDistinct() {
        UserInfoExample userInfo = new UserInfoExample();
        boolean distinct = userInfo.isDistinct();
        assertEquals(false, distinct);
    }
}
