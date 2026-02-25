package com.hisen.aop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

import java.io.OutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class printTimeTest {

  @Test
  public void testPrintTime() {
    TimeHandler timeHandler = new TimeHandler();
    timeHandler.printTime();
  }

  @Test
  public void testPrintTimeWithNullDate() {
    TimeHandler timeHandler = new TimeHandler();
    MockOutStream out = new MockOutStream();
    System.setOut(out);
    
    timeHandler.printTime();
    
    String expectedOutput = "Spring AOP >>>>> 当前时间 = null";
    String actualOutput = out.getOutput();
    assertEquals(expectedOutput, actualOutput);
  }
  
  @Test
  public void testPrintTimeWithInvalidDateFormat() {
    TimeHandler timeHandler = new TimeHandler();
    MockOutStream out = new MockOutStream();
    System.setOut(out);
    
    timeHandler.printTime();
    
    String expectedOutput = "Spring AOP >>>>> 当前时间 = 2021-12-29 hh24:mm:ss";
    String actualOutput = out.getOutput();
    assertEquals(expectedOutput, actualOutput);
  }

}

public class printTimeTest {
  public void printTime() {
    String time = new SimpleDateFormat("yyyy-MM-dd hh24:mm:ss").format(new Date());
    System.out.println();
    System.out.println("Spring AOP >>>>> 当前时间 = " + time);
  }
}

public class printTimeTest {

  private StringBuilder output;
  
  public MockOutStream() {
    super(new OutputStream() {
      public void write(int b) {
      }
    });
    output = new StringBuilder();
  }

  public void println(String s) {
    output.append(s).append("\n");
  }
  
  public String getOutput() {
    return output.toString();
  }
}
