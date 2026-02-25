package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class setCurrentPageTest {

    @Test
    public void testSetCurrentPage() {
        // Test case 1: currentPage is set to 5
        BaseModel model = new BaseModel();

        // Test case 2: currentPage is set to 1
        model.setCurrentPage(1);
        assertEquals(1, model.getCurrentPage());
        assertEquals(0, model.getStart());

        // Test case 3: currentPage is set to 0
        model.setCurrentPage(0);
        assertEquals(0, model.getCurrentPage());
        assertEquals(-10, model.getStart());

        // Test case 4: currentPage is set to -5
        model.setCurrentPage(-5);
        assertEquals(-5, model.getCurrentPage());
        assertEquals(-60, model.getStart());

    }
}