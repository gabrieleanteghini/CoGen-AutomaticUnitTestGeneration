package com.gitee.sunchenbin.mybatis.actable.annotation;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.lang.annotation.Annotation;

public class valueTest {

    @Test
    public void testValueTrue() {
        IgnoreUpdate ignoreUpdate = createIgnoreUpdate(true);
        assertTrue(ignoreUpdate.value());
    }

    @Test
    public void testValueFalse() {
        IgnoreUpdate ignoreUpdate = createIgnoreUpdate(false);
        assertFalse(ignoreUpdate.value());
    }

    @Test
    public void testMultipleAnnotations() {
        Class<?>[] classes = {IgnoreUpdate.class, IgnoreUpdate.class};
        IgnoreUpdate ignoreUpdate = createMultipleIgnoreUpdate(classes);
        assertFalse(ignoreUpdate.value());
    }

    @Test
    public void testEmptyAnnotations() {
        Class<?>[] classes = {};
        IgnoreUpdate ignoreUpdate = createMultipleIgnoreUpdate(classes);
        assertFalse(ignoreUpdate.value());
    }

    private IgnoreUpdate createIgnoreUpdate(boolean value) {
        return new IgnoreUpdate() {
            @Override
            public boolean value() {
                return value;
            }
            @Override
            public Class<? extends Annotation> annotationType() {
                return IgnoreUpdate.class;
            }
        };
    }

    private IgnoreUpdate createMultipleIgnoreUpdate(Class<?>[] classes) {
        return new IgnoreUpdate() {
            @Override
            public boolean value() {
                return classes.length > 0 && classes[0].isArray();
            }
            @Override
            public Class<? extends Annotation> annotationType() {
                return IgnoreUpdate.class;
            }
        };
    }
}
