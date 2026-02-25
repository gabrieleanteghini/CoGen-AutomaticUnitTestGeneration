package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_collationTest {

    @Test
    public void testSetTable_collation() {
        SysMysqlTable table = new SysMysqlTable();
        
        // Test 1
        String collation1 = "collation1";
        table.setTable_collation(collation1);
        assertEquals(collation1, table.getTable_collation());

        // Test 2
        String collation2 = "collation2";
        table.setTable_collation(collation2);
        assertEquals(collation2, table.getTable_collation());
    }
}
