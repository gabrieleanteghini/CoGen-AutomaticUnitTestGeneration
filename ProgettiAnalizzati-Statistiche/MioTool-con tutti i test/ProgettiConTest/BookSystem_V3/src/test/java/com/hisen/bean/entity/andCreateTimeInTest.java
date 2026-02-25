package com.hisen.bean.entity;

@Test
public void testAndCreateTimeIn_NullValues() {
    UserInfoExample userInfoExample = new UserInfoExample();
    Criteria criteria = userInfoExample.andCreateTimeIn(null);
    assertNull(criteria);
}

@Test
public void testAndCreateTimeIn_EmptyValues() {
    UserInfoExample userInfoExample = new UserInfoExample();
    List<Date> values = new ArrayList<>();
    Criteria criteria = userInfoExample.andCreateTimeIn(values);
    assertSame(userInfoExample, criteria);
}

@Test
public void testAndCreateTimeIn_SingleValue() {
    UserInfoExample userInfoExample = new UserInfoExample();
    List<Date> values = new ArrayList<>();
    values.add(new Date());
    Criteria criteria = userInfoExample.andCreateTimeIn(values);
    assertSame(userInfoExample, criteria);
    // Add more assertions here if necessary
}

@Test
public void testAndCreateTimeIn_MultipleValues() {
    UserInfoExample userInfoExample = new UserInfoExample();
    List<Date> values = new ArrayList<>();
    values.add(new Date());
    values.add(new Date());
    Criteria criteria = userInfoExample.andCreateTimeIn(values);
    assertSame(userInfoExample, criteria);
    // Add more assertions here if necessary
}