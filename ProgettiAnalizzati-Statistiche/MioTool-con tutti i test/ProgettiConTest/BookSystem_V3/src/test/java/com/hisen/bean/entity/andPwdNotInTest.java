package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

public class andPwdNotInTest {

    // Test case 1: values contains one element
    @Test
    public void testAndPwdNotIn_OneElement() {
        UserInfoExample.UserInfoExampleCriteria criteria = new UserInfoExample.UserInfoExampleCriteria();

        List<String> values = Arrays.asList("pwd1");
        UserInfoExample.UserInfoExampleCriteria result = criteria.andPwdNotIn(values);

        assertEquals("pwd not in", result.getCriteriaList().get(0).getCondition());
        assertEquals(values, result.getCriteriaList().get(0).getValue());
        assertEquals("pwd", result.getCriteriaList().get(0).getProperty());
    }

    // Test case 2: values contains multiple elements
    @Test
    public void testAndPwdNotIn_MultipleElements() {
        UserInfoExample.UserInfoExampleCriteria criteria = new UserInfoExample.UserInfoExampleCriteria();

        List<String> values = Arrays.asList("pwd1", "pwd2", "pwd3");
        UserInfoExample.UserInfoExampleCriteria result = criteria.andPwdNotIn(values);

        assertEquals("pwd not in", result.getCriteriaList().get(0).getCondition());
        assertEquals(values, result.getCriteriaList().get(0).getValue());
        assertEquals("pwd", result.getCriteriaList().get(0).getProperty());
    }
}
