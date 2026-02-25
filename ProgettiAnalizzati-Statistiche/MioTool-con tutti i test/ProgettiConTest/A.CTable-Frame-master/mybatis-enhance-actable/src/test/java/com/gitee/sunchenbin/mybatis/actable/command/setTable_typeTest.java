package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_typeTest {

    @Test
    public void testSetTableType() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();

        // Test initial value
        assertNull(sysMysqlTable.getTable_type());

        // Test setting a non-null value
        sysMysqlTable.setTable_type("test");
        assertEquals("test", sysMysqlTable.getTable_type());

        // Test setting a null value
        sysMysqlTable.setTable_type(null);
        assertNull(sysMysqlTable.getTable_type());
    }
}
