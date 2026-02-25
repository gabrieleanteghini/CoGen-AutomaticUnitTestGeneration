package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isFieldIsUniqueTest {

    @Test
    public void testIsFieldIsUnique() {
        CreateTableParam param = new CreateTableParam();
        assertFalse(param.isFieldIsUnique());

        param.setFieldIsUnique(true);
        assertTrue(param.isFieldIsUnique());
    }
}
