package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class valueTest {

    private ColumnImpl column;

    @BeforeEach
    public void setUp() {
        column = new ColumnImpl();
    }

    @Test
    public void testValue() {
        String result = column.value();
        assertEquals("", result);
    }
}
