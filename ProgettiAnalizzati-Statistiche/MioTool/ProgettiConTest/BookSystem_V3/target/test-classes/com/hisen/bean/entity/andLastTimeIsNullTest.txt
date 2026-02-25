package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andLastTimeIsNullTest {

    @Test
    public void testAndLastTimeIsNull() {
        // given
        UserInfoExample.UserInfoCriteria criteria = new UserInfoExample.UserInfoCriteria();

        // when
        UserInfoExample.UserInfoCriteria result = criteria.andLastTimeIsNull();

        // then
        assertNotNull(result);
        assertEquals(criteria, result);
        assertFalse(criteria.isDistinct());
        assertEquals("last_time is null", criteria.getCriteria().get(0).getCriterion());
    }
}
