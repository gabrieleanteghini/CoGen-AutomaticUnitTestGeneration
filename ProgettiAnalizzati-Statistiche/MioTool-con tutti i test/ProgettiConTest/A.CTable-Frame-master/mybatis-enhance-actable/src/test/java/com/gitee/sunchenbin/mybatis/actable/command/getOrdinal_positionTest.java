package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getOrdinal_positionTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testGetOrdinalPosition() {
        sysMysqlColumns.setOrdinal_position("1");
        assertEquals("1", sysMysqlColumns.getOrdinal_position());
    }
}
