package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isFieldDefaultValueNativeTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testIsFieldDefaultValueNative() {
        // test when fieldDefaultValueNative is false
        createTableParam.setFieldDefaultValueNative(false);
        assertFalse(createTableParam.isFieldDefaultValueNative());

        // test when fieldDefaultValueNative is true
        createTableParam.setFieldDefaultValueNative(true);
        assertTrue(createTableParam.isFieldDefaultValueNative());
    }
}
