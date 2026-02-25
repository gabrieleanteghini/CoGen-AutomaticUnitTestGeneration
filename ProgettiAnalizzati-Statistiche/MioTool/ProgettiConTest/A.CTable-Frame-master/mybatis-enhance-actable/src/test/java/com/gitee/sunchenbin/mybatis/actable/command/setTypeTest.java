package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTypeTest {

    @Test
    public void testSetType() {
        // Create instance of MySqlTypeAndLength
        MySqlTypeAndLength obj = new MySqlTypeAndLength();

        // Set type using setType()
        obj.setType("VARCHAR");
        
        // Verify that type is set correctly
        assertEquals("VARCHAR", obj.getType());
    }
}
