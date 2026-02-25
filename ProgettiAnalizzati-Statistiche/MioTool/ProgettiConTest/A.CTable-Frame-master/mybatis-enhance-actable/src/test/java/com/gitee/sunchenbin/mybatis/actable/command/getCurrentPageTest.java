package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;

public class getCurrentPageTest {

    private BaseModel baseModel;

    @BeforeEach
    public void setUp() {
        baseModel = new BaseModel();
    }

    @Test
    public void testGetCurrentPageDefault() {
        assertEquals(1, baseModel.getCurrentPage());
    }

    @Test
    public void testGetCurrentPageAfterSettingCurrentPage() {
        baseModel.setCurrentPage(5);
        assertEquals(5, baseModel.getCurrentPage());
    }
}
