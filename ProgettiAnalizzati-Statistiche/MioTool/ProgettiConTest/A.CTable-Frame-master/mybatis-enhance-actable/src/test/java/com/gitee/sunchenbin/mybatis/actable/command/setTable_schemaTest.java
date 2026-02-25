package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_schemaTest {

    @Test
    public void testSetTable_schema() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setTable_schema("schema");
        assertEquals("schema", sysMysqlTable.getTable_schema());
    }
}
