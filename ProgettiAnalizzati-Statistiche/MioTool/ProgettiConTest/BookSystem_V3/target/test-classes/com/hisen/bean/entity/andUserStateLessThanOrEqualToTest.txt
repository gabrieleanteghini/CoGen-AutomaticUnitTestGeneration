package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateLessThanOrEqualToTest {

    @Test
    public void testAndUserStateLessThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUserStateLessThanOrEqualTo(10);
        assertNotNull(criteria);
        // add additional assertions here
    }

}
