package com.hisen.entity;

// your import statements

public class andUserAddressIsNullTest {

    @Test
    public void testAndUserAddressIsNull() {
        UserExample example = new UserExample();
        Criteria criteria = example.andUserAddressIsNull();
        assertNotNull(criteria);
        // additional assertions if necessary
    }
}
