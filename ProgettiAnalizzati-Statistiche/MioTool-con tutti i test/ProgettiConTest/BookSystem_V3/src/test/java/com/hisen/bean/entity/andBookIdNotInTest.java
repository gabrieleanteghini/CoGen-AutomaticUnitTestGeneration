package com.hisen.bean.entity;

// import necessary packages

public class andBookIdNotInTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndBookIdNotIn() {
        // create test data
        List<Integer> values = Arrays.asList(1, 2, 3);

        // call the method
        Criteria result = appointmentExample.andBookIdNotIn(values);

        // assert the result
        assertEquals(appointmentExample, result);
        // add more assertions if needed
    }

}
