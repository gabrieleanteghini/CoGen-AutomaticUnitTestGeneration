package com.hisen.filter;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Collections;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;

public class initTest {
    private final String paramString;
    private final String paramValue;

    public MockFilterConfig() {
        this.paramString = null;
        this.paramValue = null;
    }

    public MockFilterConfig(String paramString, String paramValue) {
        this.paramString = paramString;
        this.paramValue = paramValue;
    }

    @Override
    public ServletContext getServletContext() {
        return null;
    }

    @Override
    public String getFilterName() {
        return null;
    }

    @Override
    public String getInitParameter(String paramString) {
        if (paramString.equals(this.paramString))
            return paramValue;
        return null;
    }

    @Override
    public Enumeration<String> getInitParameterNames() {
        return null;
    }
}

public class initTest {

    CorsFilter corsFilter;

    @Before
    void setUp() {
        corsFilter = new CorsFilter();
    }

    @Test
    void init_ShouldNotThrowException_WhenFilterConfigIsNull() {
        assertDoesNotThrow(() -> corsFilter.init(null));
    }

    @Test
    void init_ShouldNotThrowException_WhenFilterConfigIsNotNull() {
        FilterConfig filterConfig = new MockFilterConfig();
        assertDoesNotThrow(() -> corsFilter.init(filterConfig));
    }

    @Test
    void init_ShouldNotThrowException_WhenFilterConfigHasInitParameters() {
        FilterConfig filterConfig = new MockFilterConfig(
            "param1", "value1");
        assertDoesNotThrow(() -> corsFilter.init(filterConfig));
    }

    @Test
    void init_ShouldNotThrowException_WhenFilterConfigHasNoInitParameters() {
        FilterConfig filterConfig = new MockFilterConfig();
        assertDoesNotThrow(() -> corsFilter.init(filterConfig));
    }

    @Test
    void init_ShouldNotThrowException_WhenFilterConfigThrowsException() {
        FilterConfig filterConfig = new MockFilterConfig() {
            public String getInitParameter(String name) {
                throw new RuntimeException();
            }
        };
        assertDoesNotThrow(() -> corsFilter.init(filterConfig));
    }
}
