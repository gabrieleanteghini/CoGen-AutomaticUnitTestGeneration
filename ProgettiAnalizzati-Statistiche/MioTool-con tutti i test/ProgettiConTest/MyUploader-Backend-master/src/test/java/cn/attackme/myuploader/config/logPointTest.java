package cn.attackme.myuploader.config;

import org.aspectj.lang.JoinPoint;
import org.junit.Test;

public class logPointTest {

    @Test
    public void testLogPoint() {
        LogAspect logAspect = new LogAspect();
        JoinPoint joinPoint = null; // initialize with your test value
        Throwable ex = null; // initialize with your test value

        assertDoesNotThrow(() -> {
            logAspect.logPoint(joinPoint, ex);
            // add assertions here
        });
    }

    @Test
    public void testLogPointWithNullPointerException() {
        LogAspect logAspect = new LogAspect();
        JoinPoint joinPoint = null; // initialize with your test value
        Throwable ex = new NullPointerException("Null pointer exception"); // initialize with your test value

        assertDoesNotThrow(() -> {
            logAspect.logPoint(joinPoint, ex);
            // add assertions here
        });
    }

    @Test
    public void testLogPointWithIllegalArgumentException() {
        LogAspect logAspect = new LogAspect();
        JoinPoint joinPoint = null; // initialize with your test value
        Throwable ex = new IllegalArgumentException("Illegal argument exception"); // initialize with your test value

        assertDoesNotThrow(() -> {
            logAspect.logPoint(joinPoint, ex);
            // add assertions here
        });
    }
}
