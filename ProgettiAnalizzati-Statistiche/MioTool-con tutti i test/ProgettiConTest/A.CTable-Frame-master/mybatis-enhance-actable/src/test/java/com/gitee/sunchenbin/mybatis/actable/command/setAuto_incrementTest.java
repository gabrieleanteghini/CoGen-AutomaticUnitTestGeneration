package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setAuto_incrementTest {

    @Test
    public void testSetAuto_increment() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        
        // Test case 1
        Long auto_increment1 = null;
        sysMysqlTable.setAuto_increment(auto_increment1);
        assertEquals(auto_increment1, sysMysqlTable.getAuto_increment());
        
        // Test case 2
        Long auto_increment2 = 10L;
        sysMysqlTable.setAuto_increment(auto_increment2);
        assertEquals(auto_increment2, sysMysqlTable.getAuto_increment());
        
        // Test case 3
        Long auto_increment3 = 0L;
        sysMysqlTable.setAuto_increment(auto_increment3);
        assertEquals(auto_increment3, sysMysqlTable.getAuto_increment());
        
        // Test case 4
        Long auto_increment4 = -1L;
        sysMysqlTable.setAuto_increment(auto_increment4);
        assertEquals(auto_increment4, sysMysqlTable.getAuto_increment());
    }
}
