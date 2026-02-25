package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getData_typeTest {

    @Test
    public void getData_type() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setData_type("VARCHAR");
        assertEquals("VARCHAR", sysMysqlColumns.getData_type());
    }
}
