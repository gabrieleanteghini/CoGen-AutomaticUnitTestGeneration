package com.gitee.sunchenbin.mybatis.actable.command;

// Import statements
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getIndex_lengthTest {

    @Test
    public void testGetIndexLength() {
        // Test case 1: when index_length is null
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setIndex_length(null);
        assertNull(sysMysqlTable.getIndex_length());

        // Test case 2: when index_length is not null
        sysMysqlTable.setIndex_length(100L);
        assertEquals(100L, sysMysqlTable.getIndex_length());
    }
}
