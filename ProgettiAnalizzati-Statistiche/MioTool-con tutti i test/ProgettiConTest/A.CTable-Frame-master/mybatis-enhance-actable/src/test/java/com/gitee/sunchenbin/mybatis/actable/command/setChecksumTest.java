package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setChecksumTest {
    
    private SysMysqlTable table;
    
    @BeforeEach
    public void setup() {
        table = new SysMysqlTable();
    }
    
    @Test
    public void testSetChecksum() {
        // Test the initial state
        assertNull(table.getChecksum());
        
        // Test setting a non-null value
        Long checksum = 12345L;
        table.setChecksum(checksum);
        assertEquals(checksum, table.getChecksum());
        
        // Test setting a null value
        table.setChecksum(null);
        assertNull(table.getChecksum());
    }
}
