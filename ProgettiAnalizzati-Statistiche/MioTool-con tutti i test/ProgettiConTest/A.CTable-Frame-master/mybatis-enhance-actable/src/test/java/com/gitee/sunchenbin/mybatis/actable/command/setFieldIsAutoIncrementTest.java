package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldIsAutoIncrementTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testSetFieldIsAutoIncrement() {
        // Test case 1: fieldIsAutoIncrement is true
        createTableParam.setFieldIsAutoIncrement(true);
        assertTrue(createTableParam.isFieldIsAutoIncrement());

        // Test case 2: fieldIsAutoIncrement is false
        createTableParam.setFieldIsAutoIncrement(false);
        assertFalse(createTableParam.isFieldIsAutoIncrement());
    }
}
