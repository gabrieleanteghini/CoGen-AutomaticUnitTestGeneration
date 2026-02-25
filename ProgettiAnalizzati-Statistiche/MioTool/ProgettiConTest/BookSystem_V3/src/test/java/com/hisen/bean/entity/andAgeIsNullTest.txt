package com.hisen.bean.entity;

// Test cases for andAgeIsNull method
public class andAgeIsNullTest {
    private UserInfoExample userInfoExample;

    @Before
    void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    void andAgeIsNull_WhenAgeIsNull_ReturnsCriteriaObject() {
        Criteria criteria = userInfoExample.andAgeIsNull();

        assertNotNull(criteria);
        assertTrue(criteria instanceof Criteria);
    }
}
