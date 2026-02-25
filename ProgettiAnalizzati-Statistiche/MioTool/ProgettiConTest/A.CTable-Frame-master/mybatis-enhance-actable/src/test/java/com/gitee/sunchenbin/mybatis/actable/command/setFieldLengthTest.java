package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldLengthTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldLength() {
        int fieldLength = 10;
        createTableParam.setFieldLength(fieldLength);
        assertEquals(fieldLength, createTableParam.getFieldLength());
    }

}
