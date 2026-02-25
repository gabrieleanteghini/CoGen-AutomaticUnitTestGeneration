package com.hisen.entity;

@Test
void testAndBookIdGreaterThan() {
    AppointmentExample example = new AppointmentExample();
    Criteria result = example.andBookIdGreaterThan(5);
    
    // Verify that the criteria object is returned
    assertSame(Criteria.class, result.getClass());
}