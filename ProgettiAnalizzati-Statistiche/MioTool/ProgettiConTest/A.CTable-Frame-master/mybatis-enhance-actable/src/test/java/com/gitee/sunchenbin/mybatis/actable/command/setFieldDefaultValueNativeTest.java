package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldDefaultValueNativeTest {
    
    private CreateTableParam createTableParam;
    
    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }
    
    @Test
    public void testSetFieldDefaultValueNative() {
        boolean fieldDefaultValueNative = true;
        createTableParam.setFieldDefaultValueNative(fieldDefaultValueNative);
        assertTrue(createTableParam.isFieldDefaultValueNative());
        
        fieldDefaultValueNative = false;
        createTableParam.setFieldDefaultValueNative(fieldDefaultValueNative);
        assertFalse(createTableParam.isFieldDefaultValueNative());
    }
    
}
