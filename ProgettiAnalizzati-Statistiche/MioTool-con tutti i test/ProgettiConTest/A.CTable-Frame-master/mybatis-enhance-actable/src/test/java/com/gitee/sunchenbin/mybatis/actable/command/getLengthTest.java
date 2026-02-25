package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getLengthTest {
    private MySqlTypeAndLength myInstance;

    @BeforeEach
    public void setUp() {
        myInstance = new MySqlTypeAndLength();
    }

    @Test
    public void testGetLength_Null() {
        assertNull(myInstance.getLength());
    }

    @Test
    public void testGetLength_Default() {
        Integer length = 10;
        myInstance.setLength(length);
        assertEquals(length, myInstance.getLength());
    }
}
