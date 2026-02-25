package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class createCriteriaTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testCreateCriteria() {
        Criteria criteria = userInfoExample.createCriteria();
        assertNotNull(criteria);
        assertEquals(1, userInfoExample.oredCriteria.size());
        assertSame(criteria, userInfoExample.oredCriteria.get(0));
    }
    
}
