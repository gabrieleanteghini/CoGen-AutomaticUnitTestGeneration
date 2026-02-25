package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressIsNotNullTest {

    @Test
    public void testAndUserAddressIsNotNull() {
        UserExample.Criteria criteria = new UserExample().andUserAddressIsNotNull();

        assertNotNull(criteria);
        assertEquals("user_address is not null", criteria.getCriterion());
        assertTrue(criteria instanceof UserExample.Criteria);
    }

}
