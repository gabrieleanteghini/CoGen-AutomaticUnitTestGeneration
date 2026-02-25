package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFieldTypeTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testGetFieldType() {
        String expected = "varchar";
        createTableParam.setFieldType(expected);
        String actual = createTableParam.getFieldType();
        assertEquals(expected, actual);
    }
}
