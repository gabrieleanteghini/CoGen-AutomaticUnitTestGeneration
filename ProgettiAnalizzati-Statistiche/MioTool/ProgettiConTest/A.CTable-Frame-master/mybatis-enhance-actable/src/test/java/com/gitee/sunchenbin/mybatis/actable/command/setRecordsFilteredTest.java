package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setRecordsFilteredTest {

    private PageResultCommand<Integer> pageResult;

    @BeforeEach
    public void setUp() {
        pageResult = new PageResultCommand<>();
    }

    @Test
    public void testSetRecordsFiltered() {
        Integer recordsFiltered = 10;
        pageResult.setRecordsFiltered(recordsFiltered);
        assertEquals(recordsFiltered, pageResult.getRecordsFiltered());
    }

    @Test
    public void testSetRecordsFiltered_Zero() {
        Integer recordsFiltered = 0;
        pageResult.setRecordsFiltered(recordsFiltered);
        assertEquals(recordsFiltered, pageResult.getRecordsFiltered());
    }

    @Test
    public void testSetRecordsFiltered_Null() {
        Integer recordsFiltered = null;
        pageResult.setRecordsFiltered(recordsFiltered);
        assertEquals(recordsFiltered, pageResult.getRecordsFiltered());
    }

    @Test
    public void testSetRecordsFiltered_Negative() {
        Integer recordsFiltered = -10;
        pageResult.setRecordsFiltered(recordsFiltered);
        assertEquals(recordsFiltered, pageResult.getRecordsFiltered());
    }
}
