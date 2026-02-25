package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class setDecimalLengthTest {

    @Test
    public void testSetDecimalLength() {
        // Create an instance of MySqlTypeAndLength
        MySqlTypeAndLength mySqlTypeAndLength = new MySqlTypeAndLength();

        // Set the decimal length
        Integer decimalLength = 10;
        mySqlTypeAndLength.setDecimalLength(decimalLength);

        // Verify that the decimal length is set correctly
        assertEquals(decimalLength, mySqlTypeAndLength.getDecimalLength());
    }

}
