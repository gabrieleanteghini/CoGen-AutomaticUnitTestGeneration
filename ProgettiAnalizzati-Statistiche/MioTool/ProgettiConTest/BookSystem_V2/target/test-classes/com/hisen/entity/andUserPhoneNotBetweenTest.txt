package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneNotBetweenTest {

    private UserExample userExample;
    private UserExample.Criteria criteria;

    @Before
    public void setUp() {
        userExample = new UserExample();
        criteria = userExample.new Criteria(); // Creating a new instance of Criteria
    }

    @Test
    public void testAndUserPhoneNotBetween() {
        String value1 = "1234567890";
        String value2 = "9876543210";

        UserExample.Criteria result = criteria.andUserPhoneNotBetween(value1, value2);

        assertSame(criteria, result); // Asserting that the returned Criteria object is the same as the initial one
        assertNotNull(criteria.getCriteria()); // Asserting that the criteria list is not null

        String expectedCriterion = "user_phone not between '1234567890' and '9876543210'"; // Expected criterion
        assertEquals(expectedCriterion, criteria.getCriteria().get(0)); // Asserting that the first criterion in the criteria list is as expected
        assertEquals(1, criteria.getCriteria().size()); // Asserting that there is only one criterion in the criteria list
    }
}
