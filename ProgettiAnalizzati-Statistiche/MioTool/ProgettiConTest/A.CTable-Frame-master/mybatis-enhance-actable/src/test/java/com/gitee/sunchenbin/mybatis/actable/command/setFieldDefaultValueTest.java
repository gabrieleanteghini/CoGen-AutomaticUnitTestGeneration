package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldDefaultValueTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldDefaultValue() {
        String fieldDefaultValue = "default";
        createTableParam.setFieldDefaultValue(fieldDefaultValue);
        assertEquals(fieldDefaultValue, createTableParam.getFieldDefaultValue());
    }

}
