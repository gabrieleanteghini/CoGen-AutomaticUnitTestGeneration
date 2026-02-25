package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class andNameNotBetweenTest {
    @Test
    public void testAndNameNotBetween() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andNameNotBetween("value1", "value2");
        assertNotNull(criteria);
    }
}
