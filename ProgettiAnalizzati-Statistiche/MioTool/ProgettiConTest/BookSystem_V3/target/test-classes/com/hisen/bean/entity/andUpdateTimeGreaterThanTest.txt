package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andUpdateTimeGreaterThanTest {

    // your code

    @Test
    void andUpdateTimeGreaterThan() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUpdateTimeGreaterThan(new Date());
        addCriterionForJDBCDate("update_time >", value, "updateTime");
        assertNotNull(criteria);
        return (Criteria) this;
    }

    // more test methods...

}
