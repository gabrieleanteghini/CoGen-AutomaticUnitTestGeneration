package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andCreateTimeIsNullTest {

    @Test
    public void testAndCreateTimeIsNull() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andCreateTimeIsNull();
        // Add assertions here
    }

}
