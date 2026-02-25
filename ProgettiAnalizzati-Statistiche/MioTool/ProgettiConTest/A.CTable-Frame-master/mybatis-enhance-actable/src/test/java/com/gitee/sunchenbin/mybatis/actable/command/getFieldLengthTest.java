package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFieldLengthTest {

    private CreateTableParam tableParam;

    @BeforeEach
    public void setUp() {
        tableParam = new CreateTableParam();
    }

    @Test
    public void testGetFieldLength() {
        // Test when fieldLength is set to 0
        tableParam.setFieldLength(0);
        assertEquals(0, tableParam.getFieldLength(), "Incorrect field length");

        // Test when fieldLength is set to a positive integer
        tableParam.setFieldLength(10);
        assertEquals(10, tableParam.getFieldLength(), "Incorrect field length");

        // Test when fieldLength is set to a negative integer
        tableParam.setFieldLength(-5);
        assertEquals(-5, tableParam.getFieldLength(), "Incorrect field length");
    }

}
