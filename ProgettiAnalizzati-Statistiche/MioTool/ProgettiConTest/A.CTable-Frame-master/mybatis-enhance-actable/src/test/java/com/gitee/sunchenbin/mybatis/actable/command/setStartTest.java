package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedHashMap;

import org.junit.jupiter.api.Test;

public class setStartTest {

    @Test
    public void testSetStart() {
        BaseModel baseModel = new BaseModel();
        int start = 0;
        baseModel.setStart(start);
        assertEquals(start, baseModel.getStart());
    }
}
