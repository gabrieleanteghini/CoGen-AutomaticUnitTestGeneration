package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberIsNullTest {

    private AppointmentExample appointmentExample;

    @Before
    void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    void testAndUserNumberIsNull() {
        Criteria criteria = appointmentExample.andUserNumberIsNull();

        assertNotNull(criteria);
        // Perform assertions
    }

    @Test
    void testAndUserNumberIsNullWithExistingCriteria() {
        Criteria existingCriteria = new Criteria();
        existingCriteria.andUserNameEqualTo("John"); // add an existing criteria

        Criteria criteria = appointmentExample.andUserNumberIsNull();

        assertNotNull(criteria);
        assertFalse(criteria.isValid());
        assertNotNull(criteria.getCriteria());
        assertTrue(criteria.getCriteria().size() == 2); // existing criteria + new criteria
        assertEquals("user_name = 'John'", criteria.getCriteria().get(0).getValue());
        assertEquals("user_number is null", criteria.getCriteria().get(1).getValue());
    }

    @Test
    void testAndUserNumberIsNullRepeatability() {
        Criteria criteria1 = appointmentExample.andUserNumberIsNull();
        Criteria criteria2 = appointmentExample.andUserNumberIsNull();

        assertNotNull(criteria1);
        assertNotNull(criteria2);
        assertSame(criteria1, criteria2);
    }

    @Test
    void testAndUserNumberIsNullChaining() {
        Criteria criteria = appointmentExample.andUserNumberIsNull().andUserNameEqualTo("John");

        assertNotNull(criteria);
        assertFalse(criteria.isValid());
        assertNotNull(criteria.getCriteria());
        assertEquals(2, criteria.getCriteria().size());
        assertEquals("user_number is null", criteria.getCriteria().get(0).getValue());
        assertEquals("user_name = 'John'", criteria.getCriteria().get(1).getValue());
    }

}
