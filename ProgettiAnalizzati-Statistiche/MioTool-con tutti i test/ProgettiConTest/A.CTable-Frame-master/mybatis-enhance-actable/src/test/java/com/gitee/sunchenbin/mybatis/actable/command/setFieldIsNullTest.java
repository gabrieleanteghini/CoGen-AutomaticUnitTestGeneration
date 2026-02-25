package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldIsNullTest {

    @Test
    public void testSetFieldIsNull() {
        CreateTableParam createTableParam = new CreateTableParam();
        createTableParam.setFieldIsNull(true);
        assertTrue(createTableParam.isFieldIsNull());

        createTableParam.setFieldIsNull(false);
        assertFalse(createTableParam.isFieldIsNull());
    }
}
