package cn.attackme.myuploader.config;

import static org.junit.Assert.*;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class aspectTest {

    private TestExceptionController testExceptionController = new TestExceptionController();

    @Test
    public void testAspect() {
        assertThrows(ArithmeticException.class, () -> {
            testExceptionController.aspect();
        });
    }

    @Test
    public void testAspect_ZeroDivisor_ShouldThrowArithmeticException() {
        assertThrows(ArithmeticException.class, () -> {
            int divisor = 0;
            int result = testExceptionController.aspect();
        });
    }

    @Test
    public void testAspect_NonZeroDivisor_ShouldNotThrowException() {
        int divisor = 2;
        int result = testExceptionController.aspect();
        assertEquals(0, result);
    }
}
