package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setAvg_row_lengthTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetAvgRowLength() {
        Long avgRowLength = 100L;
        sysMysqlTable.setAvg_row_length(avgRowLength);
        assertEquals(avgRowLength, sysMysqlTable.getAvg_row_length());
    }
}
