package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setExtraTest {
    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetExtra() {
        String extra = "test extra";
        sysMysqlColumns.setExtra(extra);
        assertEquals(extra, sysMysqlColumns.getExtra());
    }
}
