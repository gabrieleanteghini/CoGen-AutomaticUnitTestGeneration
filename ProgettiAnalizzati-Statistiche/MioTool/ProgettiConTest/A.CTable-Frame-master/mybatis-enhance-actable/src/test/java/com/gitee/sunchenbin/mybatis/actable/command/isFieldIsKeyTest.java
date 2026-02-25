package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isFieldIsKeyTest {

    @Test
    public void testIsFieldIsKey() {
        CreateTableParam param = new CreateTableParam();
        param.setFieldIsKey(true);
        assertTrue(param.isFieldIsKey());

        param.setFieldIsKey(false);
        assertFalse(param.isFieldIsKey());
    }
}
