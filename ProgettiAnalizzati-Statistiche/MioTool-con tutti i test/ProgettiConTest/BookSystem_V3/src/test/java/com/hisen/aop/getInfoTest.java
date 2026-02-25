package com.hisen.aop;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class getInfoTest {

    private GetMethodInfoHandler handler;

    @Before
    public void setUp() {
        handler = new GetMethodInfoHandler();
    }

    @Test
    public void testGetInfo() {
        JoinPoint joinPoint = createJoinPoint();

        // call the method to be tested
        handler.getInfo(joinPoint);

        // add assertions here
        // assertXXX(expected, actual);
    }

    @Test
    public void testGetInfoWithNullJoinPoint() {
        assertThrows(NullPointerException.class, () -> {
            handler.getInfo(null);
        });
    }

    @Test
    public void testGetInfoWithMockJoinPoint() {
        JoinPoint mockJoinPoint = Mockito.mock(JoinPoint.class);
        Mockito.when(mockJoinPoint.getSignature()).thenReturn("mockSignature");
        Mockito.when(mockJoinPoint.getArgs()).thenReturn(new Object[] { "arg1", "arg2" });
        Mockito.when(mockJoinPoint.getTarget()).thenReturn("mockTarget");
        Mockito.when(mockJoinPoint.getThis()).thenReturn("mockThis");

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        handler.getInfo(mockJoinPoint);

        String expectedOutput =
                "\n" +
                "执行过的函数相关信息 >>>>> 方法mockSignature\n" +
                "执行过的函数相关信息 >>>>> 参数[arg1, arg2]\n" +
                "执行过的函数相关信息 >>>>> 目标mockTarget\n" +
                "执行过的函数相关信息 >>>>> 代理mockThis\n";

        assertEquals(expectedOutput, outContent.toString());
    }

    // helper method to create a mock JoinPoint object
    private JoinPoint createJoinPoint() {
        // create and return a mock JoinPoint object here
    }
}
