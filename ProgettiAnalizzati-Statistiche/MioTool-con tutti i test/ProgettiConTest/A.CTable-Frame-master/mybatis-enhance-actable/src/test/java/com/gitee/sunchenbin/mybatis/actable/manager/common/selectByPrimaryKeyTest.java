package com.gitee.sunchenbin.mybatis.actable.manager.common;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class selectByPrimaryKeyTest {

    private BaseCRUDManagerImpl baseCRUDManager;

    @BeforeEach
    void setUp() {
        baseCRUDManager = new BaseCRUDManagerImpl();
    }
    /* 
    @Test
    void testSelectByPrimaryKey() {
        Object t = new Object();
        Object result = baseCRUDManager.selectByPrimaryKey(t);
    }

    @Test
    void testSelectByPrimaryKeyReturnsNull() {
        Object t = null;
        Object result = baseCRUDManager.selectByPrimaryKey(t);
        assertNull(result);
    }

    @Test
    void testSelectByPrimaryKeyReturnsValidObject() {
        Object t = new Object();
        Object result = baseCRUDManager.selectByPrimaryKey(t);
        assertNotNull(result);
    }
    */
    @Test
    void testSelectByPrimaryKeyThrowsException() {
        Object t = new Object();
        assertThrows(Exception.class, () -> {
            baseCRUDManager.selectByPrimaryKey(t);
        });
    }
}
