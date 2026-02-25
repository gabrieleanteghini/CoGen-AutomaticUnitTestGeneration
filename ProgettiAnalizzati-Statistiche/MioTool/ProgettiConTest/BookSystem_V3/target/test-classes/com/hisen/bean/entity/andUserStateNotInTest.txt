package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateNotInTest {

    @Test
    public void testAndUserStateNotIn() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andUserStateNotIn(List.of(1, 2, 3));
        
        // Add assertions here
    }
}
