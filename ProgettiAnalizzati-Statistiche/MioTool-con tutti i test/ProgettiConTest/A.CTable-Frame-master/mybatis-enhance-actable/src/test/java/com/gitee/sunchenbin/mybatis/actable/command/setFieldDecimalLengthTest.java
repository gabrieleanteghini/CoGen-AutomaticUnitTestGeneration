package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldDecimalLengthTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setup() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldDecimalLength() {
        // Test case 1: fieldDecimalLength is positive
        int fieldDecimalLength = 5;
        createTableParam.setFieldDecimalLength(fieldDecimalLength);
        assertEquals(fieldDecimalLength, createTableParam.getFieldDecimalLength());

        // Test case 2: fieldDecimalLength is zero
        fieldDecimalLength = 0;
        createTableParam.setFieldDecimalLength(fieldDecimalLength);
        assertEquals(fieldDecimalLength, createTableParam.getFieldDecimalLength());

        // Test case 3: fieldDecimalLength is negative
        fieldDecimalLength = -3;
        createTableParam.setFieldDecimalLength(fieldDecimalLength);
        assertEquals(fieldDecimalLength, createTableParam.getFieldDecimalLength());
    }

}
