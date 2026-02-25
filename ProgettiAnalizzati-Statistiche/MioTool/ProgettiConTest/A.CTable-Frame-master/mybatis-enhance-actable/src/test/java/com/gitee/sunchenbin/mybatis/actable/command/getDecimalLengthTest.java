package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getDecimalLengthTest {
    private MySqlTypeAndLength typeAndLength;

    @BeforeEach
    public void setUp() {
        typeAndLength = new MySqlTypeAndLength();
    }

    @Test
    public void testGetDecimalLength() {
        // Test case 1: decimalLength is null
        assertNull(typeAndLength.getDecimalLength());

        // Test case 2: decimalLength is not null
        Integer decimalLength = 10;
        typeAndLength.setDecimalLength(decimalLength);
        assertEquals(decimalLength, typeAndLength.getDecimalLength());
    }
}
