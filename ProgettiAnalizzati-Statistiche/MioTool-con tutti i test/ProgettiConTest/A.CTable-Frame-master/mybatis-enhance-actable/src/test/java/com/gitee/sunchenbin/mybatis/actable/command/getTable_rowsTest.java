package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_rowsTest {

    @Test
    public void testGetTableRows() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        Long expected = 100L;
        sysMysqlTable.setTable_rows(expected);
        Long result = sysMysqlTable.getTable_rows();
        assertEquals(expected, result);
    }
}
