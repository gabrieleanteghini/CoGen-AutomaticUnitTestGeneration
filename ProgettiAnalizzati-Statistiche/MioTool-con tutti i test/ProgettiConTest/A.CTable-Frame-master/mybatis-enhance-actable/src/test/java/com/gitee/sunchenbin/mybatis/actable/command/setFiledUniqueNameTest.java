package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFiledUniqueNameTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    void testSetFiledUniqueName() {
        String filedUniqueName = "testName";
        createTableParam.setFiledUniqueName(filedUniqueName);
        assertEquals(filedUniqueName, createTableParam.getFiledUniqueName());
    }
}
