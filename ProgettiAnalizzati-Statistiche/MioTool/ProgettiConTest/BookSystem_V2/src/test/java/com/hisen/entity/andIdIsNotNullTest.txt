package com.hisen.entity;

// JUnit test for andIdIsNotNull() method
public class andIdIsNotNullTest {

    private AppointmentExample example;

    @Before
    void setUp() {
        example = new AppointmentExample();
    }

    @Test
    void andIdIsNotNull_shouldSetCriterionAndReturnCriteriaInstance() {
        Criteria criteria = example.andIdIsNotNull();
        assertNotNull(criteria);
    }

}
