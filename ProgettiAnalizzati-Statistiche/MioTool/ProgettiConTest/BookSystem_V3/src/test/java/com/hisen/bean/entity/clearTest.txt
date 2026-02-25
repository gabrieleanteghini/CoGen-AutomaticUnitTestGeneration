package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class clearTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testClear() {
        userInfoExample.clear();
        assertNull(userInfoExample.getOredCriteria());

        userInfoExample.clear();
        assertNull(userInfoExample.getOredCriteria());
        assertNull(userInfoExample.getOrderByClause());
        assertFalse(userInfoExample.isDistinct());
    }

    @Test
    public void testClearWithOredCriteriaNotEmpty() {
        Criteria criteria = new UserInfoExample.Criteria();
        userInfoExample.getOredCriteria().add(criteria);

        userInfoExample.clear();

        assertNull(userInfoExample.getOredCriteria());
    }

    @Test
    public void testClearWithOrderByClauseNotNull() {
        userInfoExample.setOrderByClause("name ASC");

        userInfoExample.clear();

        assertNull(userInfoExample.getOrderByClause());
    }

    @Test
    public void testClearWithDistinctTrue() {
        userInfoExample.setDistinct(true);

        userInfoExample.clear();

        assertFalse(userInfoExample.isDistinct());
    }
}
