package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setIs_nullableTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetIs_nullable() {
        String is_nullable = "YES";
        sysMysqlColumns.setIs_nullable(is_nullable);
        assertEquals(is_nullable, sysMysqlColumns.getIs_nullable());

        is_nullable = "NO";
        sysMysqlColumns.setIs_nullable(is_nullable);
        assertEquals(is_nullable, sysMysqlColumns.getIs_nullable());
    }
}
