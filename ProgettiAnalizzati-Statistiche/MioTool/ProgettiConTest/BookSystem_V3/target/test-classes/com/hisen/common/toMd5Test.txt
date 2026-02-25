package com.hisen.common;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class toMd5Test {

    @Test
    public void testToMd5EmptyString() {
        assertEquals("d41d8cd98f00b204e9800998ecf8427e", MD5Util.toMd5(""));
    }
    
    @Test
    public void testToMd5NullString() {
        assertNull(MD5Util.toMd5(null));
    }
    
    @Test
    public void testToMd5LongString() {
        String longStr = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Curabitur suscipit nisi non mattis cursus. Vivamus tempor arcu ut sapien consectetur, eget sagittis purus feugiat. Nunc ut tortor quam. Integer at elit sed tellus sollicitudin malesuada sed ac eros. Quisque dictum, dui quis malesuada gravida, arcu tortor vulputate massa, eu convallis mi lectus a massa. Praesent finibus urna non nulla tempor, eu ullamcorper elit vestibulum. Sed consequat massa id felis ornare lacinia. In pulvinar tincidunt dignissim. Quisque egestas enim eget lorem tristique vehicula. Aliquam varius ultricies placerat. Phasellus consequat sodales massa.";
        assertEquals("3b6c584e9376011890bdf4ae0a0a3a37", MD5Util.toMd5(longStr));
    }
    
    @Test
    public void testToMd5WithSpecialChars() {
        assertEquals("ee2e2cbfcfd822af75920da26b5a7f9b", MD5Util.toMd5("!@#$%^&*()"));
    }

    @Test
    public void testToMd5() {
        assertEquals("49f68a5c8493ec2c0bf489821c21fc3b", MD5Util.toMd5(""));
        assertEquals("098f6bcd4621d373cade4e832627b4f6", MD5Util.toMd5("test"));
        assertEquals("25d55ad283aa400af464c76d713c07ad", MD5Util.toMd5("12345"));
        assertEquals("30b916b18aacd8de84f83ba928de7e1c", MD5Util.toMd5("password"));
        assertEquals("098f6bcd4621d373cade4e832627b4f6", MD5Util.toMd5("TEST"));
    }
}
