package cn.attackme.myuploader.controller;

import static org.junit.Assert.*;

import org.aspectj.lang.annotation.Before;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class utilTest {

    private TestExceptionController controller;

    @Before
    public void setUp() {
        controller = new TestExceptionController();
    }

    @Test
    public void testUtil() {
        assertThrows(ArithmeticException.class, () -> controller.util());
    }

    @Test
    public void testUtilCatchException() {
        Throwable exception = assertThrows(Exception.class, () -> controller.util());
        assertEquals(ArithmeticException.class, exception.getCause().getClass());
    }

    @Test
    public void testUtilLogToFile() {
        assertDoesNotThrow(() -> controller.util());
    }
}
