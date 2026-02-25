package com.gitee.sunchenbin.mybatis.actable.manager.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.lang.reflect.Field;

public class getConfigTest {

    private ConfigurationUtil configurationUtil;

    @BeforeEach
    public void setUp() {
        configurationUtil = new ConfigurationUtil();
    }

    @Test
    public void testGetConfigWithStringKeyReturnsStringValue() {
        String result = configurationUtil.getConfig("key");
        // Add assertions here
    }

    @Test
    public void testGetConfigWithNullKeyReturnsNullValue() {
        String result = configurationUtil.getConfig(null);
        // Add assertions here
    }

   

}
