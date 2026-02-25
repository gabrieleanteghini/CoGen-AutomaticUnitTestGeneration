package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setIgnoreUpdateTest {

    @Test
    public void testSetIgnoreUpdate() {
        CreateTableParam param = new CreateTableParam();
        
        // Test case 1: when ignoreUpdate is true
        boolean ignoreUpdate1 = true;
        param.setIgnoreUpdate(ignoreUpdate1);
        assertTrue(param.getIgnoreUpdate());
        
        // Test case 2: when ignoreUpdate is false
        boolean ignoreUpdate2 = false;
        param.setIgnoreUpdate(ignoreUpdate2);
        assertFalse(param.getIgnoreUpdate());
    }
}
