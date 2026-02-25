package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class setLengthTest {

    @Test
    public void testSetLength() {
        MySqlTypeAndLength typeAndLength = new MySqlTypeAndLength();
        Integer length = 10;
        typeAndLength.setLength(length);
        assertEquals(length, typeAndLength.getLength());
    }
}
