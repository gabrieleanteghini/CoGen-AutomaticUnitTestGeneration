package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class getFieldDecimalLengthTest {

    @Test
    public void testGetFieldDecimalLength() {
        CreateTableParam createTableParam = new CreateTableParam();
        createTableParam.setFieldDecimalLength(5);
        int expected = 5;
        int actual = createTableParam.getFieldDecimalLength();
        assertEquals(expected, actual);
    }
}
