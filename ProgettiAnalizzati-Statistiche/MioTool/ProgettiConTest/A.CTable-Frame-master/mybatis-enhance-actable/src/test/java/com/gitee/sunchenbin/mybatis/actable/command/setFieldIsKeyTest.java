package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldIsKeyTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldIsKey() {
        // Set fieldIsKey to true
        createTableParam.setFieldIsKey(true);
        assertTrue(createTableParam.isFieldIsKey());

        // Set fieldIsKey to false
        createTableParam.setFieldIsKey(false);
        assertFalse(createTableParam.isFieldIsKey());
    }
}
