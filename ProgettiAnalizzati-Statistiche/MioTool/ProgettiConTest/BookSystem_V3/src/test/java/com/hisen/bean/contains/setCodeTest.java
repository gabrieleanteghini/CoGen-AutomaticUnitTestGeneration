package com.hisen.bean.contains;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class setCodeTest {

    @Test
    public void testSetCode() {
        CommonEnum commonEnum = CommonEnum.LOGIN_FAILED;
        commonEnum.setCode(20001);
        
        assertEquals(20001, commonEnum.getCode());
    }
}
