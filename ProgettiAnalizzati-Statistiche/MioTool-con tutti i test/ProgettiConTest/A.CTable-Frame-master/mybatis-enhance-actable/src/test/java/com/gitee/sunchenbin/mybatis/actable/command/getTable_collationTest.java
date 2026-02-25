package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_collationTest {

    @Test
    public void testGetTable_collation() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        
        // Test case 1
        sysMysqlTable.setTable_collation("collation1");
        assertEquals("collation1", sysMysqlTable.getTable_collation());
        
        // Test case 2
        sysMysqlTable.setTable_collation("collation2");
        assertEquals("collation2", sysMysqlTable.getTable_collation());
        
        // Test case 3
        sysMysqlTable.setTable_collation("collation3");
        assertEquals("collation3", sysMysqlTable.getTable_collation());
    }
}
