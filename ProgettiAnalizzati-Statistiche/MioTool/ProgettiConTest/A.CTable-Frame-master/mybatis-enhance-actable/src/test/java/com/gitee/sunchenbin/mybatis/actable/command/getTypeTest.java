package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTypeTest {
    private MySqlTypeAndLength mySqlTypeAndLength;

    @BeforeEach
    public void setUp() {
        mySqlTypeAndLength = new MySqlTypeAndLength();
    }

    @Test
    public void testGetType() {
        // Test when type is null
        assertNull(mySqlTypeAndLength.getType());

        // Test when type is not null
        mySqlTypeAndLength.setType("VARCHAR");
        assertEquals("VARCHAR", mySqlTypeAndLength.getType());
    }
}
