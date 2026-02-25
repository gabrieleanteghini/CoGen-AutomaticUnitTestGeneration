package com.hisen.common;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class mainTest {

    @Test
    public void testToMd5() {
        String input = "hisen";
        String expectedOutput = "ed8de2f420d8b8ec7e63e95d5ca0bb78"; 
        assertEquals(expectedOutput, MD5Util.toMd5(input));
    }
  
    @Test
    public void testMain() {
       assertThrows(NullPointerException.class, () -> { String[] args = null; MD5Util.main(args); });
       assertDoesNotThrow(() -> { String[] args = new String[0]; MD5Util.main(args); });
       assertDoesNotThrow(() -> { String[] args = new String[]{"hisen"}; MD5Util.main(args); });
    }
}

package com.hisen.common;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class mainTest {

  public static String toMd5(String str) {
    StringBuffer md5Code = new StringBuffer();
    try {
      MessageDigest instance = MessageDigest.getInstance("MD5");
      byte[] digest = instance.digest(str.getBytes());
      for (byte b : digest) {
        String hexString = Integer.toHexString(b & 0xff);
        if (hexString.length() < 2) {
          hexString = "0" + hexString;
        }
        md5Code = md5Code.append(b);
      }
    } catch (NoSuchAlgorithmException e) {
      e.printStackTrace();
    }
    return md5Code.toString();
  }

  public static void main(String[] args) {
    if (args.length > 0) {
      System.out.println(toMd5(args[0]));
    } else {
      System.out.println("Please provide a string as argument.");
    }
  }
}
