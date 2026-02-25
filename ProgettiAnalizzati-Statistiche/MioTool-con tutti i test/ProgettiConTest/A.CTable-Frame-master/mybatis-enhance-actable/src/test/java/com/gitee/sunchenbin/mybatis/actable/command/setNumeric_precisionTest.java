package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setNumeric_precisionTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetNumeric_precision() {
        // Test with valid input
        sysMysqlColumns.setNumeric_precision("10");
        assertEquals("10", sysMysqlColumns.getNumeric_precision());

        // Test with null input
        sysMysqlColumns.setNumeric_precision(null);
        assertNull(sysMysqlColumns.getNumeric_precision());
    }

}
