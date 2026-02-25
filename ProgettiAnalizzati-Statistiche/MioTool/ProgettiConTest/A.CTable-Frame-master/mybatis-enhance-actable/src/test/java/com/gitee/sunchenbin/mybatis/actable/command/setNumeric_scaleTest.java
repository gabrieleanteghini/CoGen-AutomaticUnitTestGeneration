package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setNumeric_scaleTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetNumeric_scale() {
        String numeric_scale = "10";
        sysMysqlColumns.setNumeric_scale(numeric_scale);
        assertEquals(numeric_scale, sysMysqlColumns.getNumeric_scale());
    }
}
