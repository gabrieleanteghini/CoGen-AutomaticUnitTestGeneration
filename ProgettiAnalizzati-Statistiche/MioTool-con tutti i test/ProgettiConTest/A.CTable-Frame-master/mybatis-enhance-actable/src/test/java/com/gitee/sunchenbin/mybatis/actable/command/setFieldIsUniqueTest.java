package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldIsUniqueTest {

    @Test
    public void testSetFieldIsUnique() {
        CreateTableParam param = new CreateTableParam();
        assertFalse(param.isFieldIsUnique());

        param.setFieldIsUnique(true);
        assertTrue(param.isFieldIsUnique());

        param.setFieldIsUnique(false);
        assertFalse(param.isFieldIsUnique());
    }
}
