package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFieldDefaultValueTest {
    
    private CreateTableParam createTableParam;
    
    @BeforeEach
    void setUp() {
        createTableParam = new CreateTableParam();
    }
    
    @Test
    void testGetFieldDefaultValue() {
        // Test when fieldDefaultValue is null
        assertNull(createTableParam.getFieldDefaultValue());
        
        // Test when fieldDefaultValue is not null
        String defaultValue = "default";
        createTableParam.setFieldDefaultValue(defaultValue);
        assertEquals(defaultValue, createTableParam.getFieldDefaultValue());
    }
}
