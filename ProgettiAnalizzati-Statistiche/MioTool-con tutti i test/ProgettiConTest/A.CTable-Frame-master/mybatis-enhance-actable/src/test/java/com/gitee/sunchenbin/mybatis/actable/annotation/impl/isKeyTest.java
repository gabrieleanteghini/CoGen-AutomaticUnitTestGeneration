package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isKeyTest {

    private ColumnImpl columnImpl;

    @BeforeEach
    public void setUp() {
        columnImpl = new ColumnImpl();
    }

    @Test
    public void testIsKey() {
        boolean isKey = columnImpl.isKey();
        assertFalse(isKey);
    }
}
