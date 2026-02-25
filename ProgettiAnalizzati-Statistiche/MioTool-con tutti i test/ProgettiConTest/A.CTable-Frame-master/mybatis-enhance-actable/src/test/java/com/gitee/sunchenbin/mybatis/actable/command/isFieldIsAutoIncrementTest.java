package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isFieldIsAutoIncrementTest {

    @Test
    public void testIsFieldIsAutoIncrement() {
        CreateTableParam param = new CreateTableParam();
        
        // Test when fieldIsAutoIncrement is true
        param.setFieldIsAutoIncrement(true);
        assertTrue(param.isFieldIsAutoIncrement());
        
        // Test when fieldIsAutoIncrement is false
        param.setFieldIsAutoIncrement(false);
        assertFalse(param.isFieldIsAutoIncrement());
    }
}
