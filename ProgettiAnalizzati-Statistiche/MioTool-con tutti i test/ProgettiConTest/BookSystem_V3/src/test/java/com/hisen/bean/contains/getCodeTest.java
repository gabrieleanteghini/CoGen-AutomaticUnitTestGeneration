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

public class getCodeTest {
    
    @Test
    public void testGetCode() {
        CommonEnum enumValue = CommonEnum.LOGIN_FAILED;
        int code = enumValue.getCode();
        
        assertEquals(10001, code);
    }
}
