package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setCharacter_octet_lengthTest {

    @Test
    public void testSetCharacter_octet_length() {
        SysMysqlColumns instance = new SysMysqlColumns();
        String character_octet_length = "10";
        instance.setCharacter_octet_length(character_octet_length);
        assertEquals(character_octet_length, instance.getCharacter_octet_length());
    }

}
