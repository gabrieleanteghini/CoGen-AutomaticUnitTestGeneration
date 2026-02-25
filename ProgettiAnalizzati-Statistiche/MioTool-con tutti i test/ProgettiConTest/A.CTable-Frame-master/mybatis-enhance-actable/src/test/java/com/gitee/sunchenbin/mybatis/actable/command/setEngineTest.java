package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setEngineTest {
    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    void testSetEngine() {
        // Test null input
        sysMysqlTable.setEngine(null);
        assertNull(sysMysqlTable.getEngine());

        // Test empty input
        sysMysqlTable.setEngine("");
        assertEquals("", sysMysqlTable.getEngine());

        // Test non-empty input
        sysMysqlTable.setEngine("InnoDB");
        assertEquals("InnoDB", sysMysqlTable.getEngine());
    }
}
