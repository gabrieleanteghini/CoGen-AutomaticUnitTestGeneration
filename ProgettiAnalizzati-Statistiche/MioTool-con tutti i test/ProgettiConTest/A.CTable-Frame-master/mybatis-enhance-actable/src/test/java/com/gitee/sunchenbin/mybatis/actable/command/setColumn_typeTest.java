package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setColumn_typeTest {

    @Test
    public void testSetColumn_type() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setColumn_type("varchar(100)");
        assertEquals("varchar(100)", sysMysqlColumns.getColumn_type());
    }

}
