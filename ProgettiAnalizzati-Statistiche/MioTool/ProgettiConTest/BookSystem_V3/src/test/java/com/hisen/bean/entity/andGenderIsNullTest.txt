package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderIsNullTest {

    @Test
    public void testAndGenderIsNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        criteria.andGenderIsNull();
        // Add assertions here if needed
    }
}
