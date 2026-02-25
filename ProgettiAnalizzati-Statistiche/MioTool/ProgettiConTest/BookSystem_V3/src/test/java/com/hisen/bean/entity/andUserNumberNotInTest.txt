package com.hisen.bean.entity;

@Test
public void testAndUserNumberNotIn() {
    AppointmentExample example = new AppointmentExample();
    Criteria criteria = example.andUserNumberNotIn(null);
    assertNull(criteria);

    List<Integer> values = Arrays.asList(1, 2, 3);
    criteria = example.andUserNumberNotIn(values);
    assertSame(example, criteria);

    List<Integer> emptyList = new ArrayList<>();
    criteria = example.andUserNumberNotIn(emptyList);
    assertSame(example, criteria);

    List<Integer> duplicateValues = Arrays.asList(1, 1, 2, 3);
    criteria = example.andUserNumberNotIn(duplicateValues);
    assertSame(example, criteria);

    List<Integer> mixedValues = Arrays.asList(1, null, 3);
    criteria = example.andUserNumberNotIn(mixedValues);
    assertSame(example, criteria);
}