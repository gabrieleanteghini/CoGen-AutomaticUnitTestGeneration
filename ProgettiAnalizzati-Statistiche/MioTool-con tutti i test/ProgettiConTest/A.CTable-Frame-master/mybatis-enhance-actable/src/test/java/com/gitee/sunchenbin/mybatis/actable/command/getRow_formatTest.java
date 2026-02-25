package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getRow_formatTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testGetRow_format() {
        assertNull(sysMysqlTable.getRow_format());
    }
    
    @Test
    public void testSetRow_format() {
        sysMysqlTable.setRow_format("COMPACT");
        assertEquals("COMPACT", sysMysqlTable.getRow_format());
    }
    
    @Test
    public void testSetRow_formatNull() {
        sysMysqlTable.setRow_format(null);
        assertNull(sysMysqlTable.getRow_format());
    }
}
