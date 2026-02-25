package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldNameTest {

    @Test
    public void testSetFieldName() {
        // Create an instance of CreateTableParam
        CreateTableParam param = new CreateTableParam();

        // Set the field name
        String expectedFieldName = "fieldName";
        param.setFieldName(expectedFieldName);

        // Check if the field name is set correctly
        assertEquals(expectedFieldName, param.getFieldName());
    }
}
