package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setRow_formatTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetRow_format() {
        String row_format = "COMPACT";
        sysMysqlTable.setRow_format(row_format);
        assertEquals(row_format, sysMysqlTable.getRow_format());
    }

    // Add more unit tests for different scenarios if necessary

}
