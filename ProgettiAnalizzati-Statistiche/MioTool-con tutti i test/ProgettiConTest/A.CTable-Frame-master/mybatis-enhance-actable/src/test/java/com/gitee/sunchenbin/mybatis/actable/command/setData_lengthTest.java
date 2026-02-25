package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setData_lengthTest {
  
    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testDataLength() {
        Long dataLength = 100L;
        sysMysqlTable.setData_length(dataLength);
        assertEquals(dataLength, sysMysqlTable.getData_length());
    }
}
