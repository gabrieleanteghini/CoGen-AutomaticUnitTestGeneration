package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setData_freeTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetData_free() {
        Long data_free = 100L;
        sysMysqlTable.setData_free(data_free);
        assertEquals(data_free, sysMysqlTable.getData_free());
    }

    @Test
    public void testSetData_free_Null() {
        Long data_free = null;
        sysMysqlTable.setData_free(data_free);
        assertNull(sysMysqlTable.getData_free());
    }

    @Test
    public void testSetData_free_Zero() {
        Long data_free = 0L;
        sysMysqlTable.setData_free(data_free);
        assertEquals(data_free, sysMysqlTable.getData_free());
    }

    @Test
    public void testSetData_free_Negative() {
        Long data_free = -100L;
        sysMysqlTable.setData_free(data_free);
        assertEquals(data_free, sysMysqlTable.getData_free());
    }
}
