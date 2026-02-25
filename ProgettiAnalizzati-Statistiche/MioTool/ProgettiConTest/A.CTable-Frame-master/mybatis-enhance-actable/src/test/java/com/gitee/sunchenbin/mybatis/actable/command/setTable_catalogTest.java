package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_catalogTest {
    
    private SysMysqlTable sysMysqlTable;
    
    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }
    
    @Test
    public void testSetTable_catalog() {
        String tableCatalog = "test_catalog";
        sysMysqlTable.setTable_catalog(tableCatalog);
        assertEquals(tableCatalog, sysMysqlTable.getTable_catalog());
    }
}
