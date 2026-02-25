package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getCharacter_set_nameTest {

    @Test
    public void testGetCharacter_set_name() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setCharacter_set_name("UTF-8");

        String character_set_name = sysMysqlColumns.getCharacter_set_name();

        assertEquals("UTF-8", character_set_name);
    }

}
