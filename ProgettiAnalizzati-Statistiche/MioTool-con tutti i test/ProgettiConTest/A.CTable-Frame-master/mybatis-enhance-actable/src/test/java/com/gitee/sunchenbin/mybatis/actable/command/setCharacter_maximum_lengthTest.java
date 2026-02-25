package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setCharacter_maximum_lengthTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetCharacter_maximum_length() {
        String character_maximum_length = "100";
        sysMysqlColumns.setCharacter_maximum_length(character_maximum_length);
        assertEquals(character_maximum_length, sysMysqlColumns.getCharacter_maximum_length());
    }

}
