package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldTypeTest {

    CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldType() {
        String fieldType = "VARCHAR";

        createTableParam.setFieldType(fieldType);

        assertEquals(fieldType, createTableParam.getFieldType());
    }

}
