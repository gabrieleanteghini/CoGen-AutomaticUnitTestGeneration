package com.gitee.sunchenbin.mybatis.actable.manager.util;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Method;
import java.util.Properties;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.internal.matchers.apachecommons.ReflectionEquals;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.PropertyResourceConfigurer;
import org.springframework.core.io.support.PropertiesLoaderSupport;

public class initPropertiesTest {

    private ConfigurationUtil configurationUtil;

    @BeforeEach
    public void setUp() {
        configurationUtil = new ConfigurationUtil();
    }

    @Test
    public void testInitProperties() throws Exception {
        // Prepare
        BeanFactoryPostProcessor beanProcessor = Mockito.mock(BeanFactoryPostProcessor.class);
        PropertyResourceConfigurer propertyResourceConfigurer = Mockito.mock(PropertyResourceConfigurer.class);
        Properties props = new Properties();
        props.put("key1", "value1");
        props.put("key2", "value2");

        // Mock the mergeProperties method
        Method mergeProperties = PropertiesLoaderSupport.class.getDeclaredMethod("mergeProperties");
        mergeProperties.setAccessible(true);
        Mockito.when(mergeProperties.invoke(propertyResourceConfigurer)).thenReturn(props);

        // Mock the convertProperties method
        Method convertProperties = PropertyResourceConfigurer.class.getDeclaredMethod("convertProperties", Properties.class);
        convertProperties.setAccessible(true);
        convertProperties.invoke(propertyResourceConfigurer, props);

        // Mock the applicationContext.getBeanNamesForType method
        Mockito.when(configurationUtil.getApplicationContext().getBeanNamesForType(BeanFactoryPostProcessor.class, true, true))
                .thenReturn(new String[]{"beanProcessor"});
        Mockito.when(configurationUtil.getApplicationContext().getBean("beanProcessor", BeanFactoryPostProcessor.class))
                .thenReturn(beanProcessor);
        Mockito.when(beanProcessor instanceof PropertyResourceConfigurer).thenReturn(true);
        Mockito.when(configurationUtil.getApplicationContext().getBean("beanProcessor", PropertyResourceConfigurer.class))
                .thenReturn(propertyResourceConfigurer);

    
    }
}
