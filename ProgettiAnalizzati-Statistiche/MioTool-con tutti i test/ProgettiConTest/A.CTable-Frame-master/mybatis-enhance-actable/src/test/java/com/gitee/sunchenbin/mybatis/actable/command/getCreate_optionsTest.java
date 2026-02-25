package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getCreate_optionsTest {

    @Test
    public void testGetCreateOptions() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        String createOptions = "sample create options";
        sysMysqlTable.setCreate_options(createOptions);

        String result = sysMysqlTable.getCreate_options();

        assertEquals(createOptions, result);
    }
}
