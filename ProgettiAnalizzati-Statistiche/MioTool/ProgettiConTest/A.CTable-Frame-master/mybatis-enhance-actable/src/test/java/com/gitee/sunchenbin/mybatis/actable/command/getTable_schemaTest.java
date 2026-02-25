package com.gitee.sunchenbin.mybatis.actable.command;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class getTable_schemaTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testGetTableSchema() {
        sysMysqlTable.setTable_schema("test_schema");
        String actualSchema = sysMysqlTable.getTable_schema();
        assertEquals("test_schema", actualSchema);
    }

    @AfterEach
    public void tearDown() {
        sysMysqlTable = null;
    }
}
