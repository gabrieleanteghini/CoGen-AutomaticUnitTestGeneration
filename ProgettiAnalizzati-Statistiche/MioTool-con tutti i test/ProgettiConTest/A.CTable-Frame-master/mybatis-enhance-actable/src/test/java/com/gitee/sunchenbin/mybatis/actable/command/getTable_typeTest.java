package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_typeTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testGetTable_type() {
        String expected = "test_table_type";
        sysMysqlTable.setTable_type(expected);
        String actual = sysMysqlTable.getTable_type();
        assertEquals(expected, actual);
    }

}
