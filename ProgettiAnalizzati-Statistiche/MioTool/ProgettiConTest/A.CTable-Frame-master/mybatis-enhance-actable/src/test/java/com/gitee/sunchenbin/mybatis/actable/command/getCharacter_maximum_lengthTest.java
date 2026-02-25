package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getCharacter_maximum_lengthTest {

    @Test
    public void testGetCharacter_maximum_length() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setCharacter_maximum_length("100");

        String result = sysMysqlColumns.getCharacter_maximum_length();

        assertEquals("100", result);
    }
}
