package com.hisen.bean.entity;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

public class andGenderInTest {

    @Test
    public void testAndGenderIn() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andGenderIn(Arrays.asList(1, 2, 3));

        assertNotNull(criteria);
        // add assertions for the expected behavior of the method
    }

    @Test
    public void testAndGenderInWithEmptyList() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andGenderIn(Arrays.asList());

        assertNotNull(criteria);
        // add assertions for the expected behavior of the method
    }

    @Test
    public void testAndGenderInWithNullList() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andGenderIn(null);

        assertNotNull(criteria);
        // add assertions for the expected behavior of the method
    }

}
