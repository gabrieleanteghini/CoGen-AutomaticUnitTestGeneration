package com.hisen.common;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

public class addCookieTest {

    @Test
    void testAddCookie() {
        HttpServletResponse response = null;
        String name = "testCookie";
        String value = "testValue";

        CookieUtil.addCookie(response, name, value);

        // Verify that the cookie has been added to the response
        assertTrue(response.containsHeader("Set-Cookie"));

        // Verify the cookie details
        Cookie[] cookies = response.getCookies();
        assertEquals(1, cookies.length);
        assertEquals(name, cookies[0].getName());
        assertEquals(value, cookies[0].getValue());
        assertEquals(1800, cookies[0].getMaxAge());
        assertEquals("/", cookies[0].getPath());
    }
    
    @Test
    void testAddCookie_missingName() {
        HttpServletResponse response = null;
        String value = "testValue";

        CookieUtil.addCookie(response, null, value);

        // Verify that the cookie has not been added to the response
        assertFalse(response.containsHeader("Set-Cookie"));
    }
    
    @Test
    void testAddCookie_missingValue() {
        HttpServletResponse response = null;
        String name = "testCookie";

        CookieUtil.addCookie(response, name, null);

        // Verify that the cookie has not been added to the response
        assertFalse(response.containsHeader("Set-Cookie"));
    }
    
    @Test
    void testAddCookie_longValue() {
        HttpServletResponse response = null;
        String name = "testCookie";
        String value = "this-is-a-long-value-that-exceeds-the-maximum-character-length-for-a-cookie";

        assertThrows(IllegalArgumentException.class, () -> CookieUtil.addCookie(response, name, value));

        // Verify that the cookie has not been added to the response
        assertFalse(response.containsHeader("Set-Cookie"));
    }
}
