package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setColumn_defaultTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetColumn_default() {
        // Test case 1
        String columnDefault = "default_value";
        sysMysqlColumns.setColumn_default(columnDefault);
        assertEquals(columnDefault, sysMysqlColumns.getColumn_default());

        // Test case 2
        columnDefault = null;
        sysMysqlColumns.setColumn_default(columnDefault);
        assertNull(sysMysqlColumns.getColumn_default());
    }
}
