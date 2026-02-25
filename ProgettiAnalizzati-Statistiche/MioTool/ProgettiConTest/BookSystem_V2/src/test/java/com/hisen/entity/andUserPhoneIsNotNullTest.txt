package com.hisen.entity;

// JUnit test class
public class andUserPhoneIsNotNullTest {

    @Test
    public void testAndUserPhoneIsNotNull() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserPhoneIsNotNull();
        
        // Assert that the criterion is added correctly
        // You can add your assertions here
        // Example assertion:
        assertNotNull(criteria.getCriterion());
    }
}
