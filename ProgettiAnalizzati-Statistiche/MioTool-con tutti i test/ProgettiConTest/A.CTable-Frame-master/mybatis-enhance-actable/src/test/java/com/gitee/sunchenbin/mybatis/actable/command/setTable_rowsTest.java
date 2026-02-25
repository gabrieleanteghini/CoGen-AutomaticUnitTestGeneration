package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_rowsTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetTable_rows() {
        Long table_rows = 10L;
        sysMysqlTable.setTable_rows(table_rows);
        assertEquals(table_rows, sysMysqlTable.getTable_rows());
    }

}
