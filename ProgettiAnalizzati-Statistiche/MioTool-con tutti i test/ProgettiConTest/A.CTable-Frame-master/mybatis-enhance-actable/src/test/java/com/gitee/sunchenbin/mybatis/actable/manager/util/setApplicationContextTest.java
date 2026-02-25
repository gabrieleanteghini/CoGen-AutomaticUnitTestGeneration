package com.gitee.sunchenbin.mybatis.actable.manager.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationContext;

public class setApplicationContextTest {

    private static ConfigurationUtil configUtil;
    private static ApplicationContext applicationContext;

    @BeforeAll
    public static void setUp() {
        // Create ConfigurationUtil instance
        configUtil = new ConfigurationUtil();

        // Create mock ApplicationContext
        applicationContext = Mockito.mock(ApplicationContext.class);
    }

    @Test
    public void testSetApplicationContext(){
        // Create ConfigurationUtil instance
        ConfigurationUtil configUtil = new ConfigurationUtil();

        // Create mock ApplicationContext
        ApplicationContext applicationContext = Mockito.mock(ApplicationContext.class);

        // Set ApplicationContext using setApplicationContext method
        configUtil.setApplicationContext(applicationContext);

        // Verify that the ApplicationContext is set correctly
        assertEquals(applicationContext, configUtil.getApplicationContext());

        // Set ApplicationContext using setApplicationContext method
        configUtil.setApplicationContext(applicationContext);

        // Verify that the ApplicationContext is set correctly
        assertSame(applicationContext, configUtil.getApplicationContext());
    }
}
