package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class CriteriaTest {

    @Test
    public void testProtectedCriteria() {
        UserInfoExample userInfoExample = new UserInfoExample();
        assertNotNull(userInfoExample);
    }
}
