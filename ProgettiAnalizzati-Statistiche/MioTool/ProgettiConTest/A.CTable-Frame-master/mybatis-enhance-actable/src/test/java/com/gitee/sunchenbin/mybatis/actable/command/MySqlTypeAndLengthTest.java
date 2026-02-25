package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class MySqlTypeAndLengthTest {
    
    @Test
    void testConstructor() {
        Integer lengthCount = 10;
        Integer length = 20;
        Integer decimalLength = 2;
        String type = "VARCHAR";

        MySqlTypeAndLength obj = new MySqlTypeAndLength(lengthCount, length, decimalLength, type);

        assertNotNull(obj);
        assertEquals(lengthCount, obj.getLengthCount());
        assertEquals(length, obj.getLength());
        assertEquals(decimalLength, obj.getDecimalLength());
        assertEquals(type, obj.getType());
    }
}
