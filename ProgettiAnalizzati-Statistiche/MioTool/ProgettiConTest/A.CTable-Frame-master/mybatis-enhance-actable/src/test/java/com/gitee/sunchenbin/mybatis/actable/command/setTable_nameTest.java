package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_nameTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetTable_name() {
        String table_name = "test_table";
        sysMysqlTable.setTable_name(table_name);
        assertEquals(table_name, sysMysqlTable.getTable_name());
    }

    @Test
    public void testSetTable_name_Null() {
        sysMysqlTable.setTable_name(null);
        assertNull(sysMysqlTable.getTable_name());
    }
}
