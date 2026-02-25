package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

package com.hisen.bean.entity;

public class andGenderIsNotNullTest {

    @Test
    public void testAndGenderIsNotNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andGenderIsNotNull();
        assertNotNull(criteria);
        assertEquals("gender is not null", criteria.getCriteria());
    }
}
