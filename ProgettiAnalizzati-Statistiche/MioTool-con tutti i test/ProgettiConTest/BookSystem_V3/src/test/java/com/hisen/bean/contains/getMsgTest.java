package com.hisen.bean.contains;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class getMsgTest {

    @Test
    public void testGetMsg() {
        CommonEnum enum1 = CommonEnum.LOGIN_FAILED;
        assertEquals("登录失败,账号或者密码错误", enum1.getMsg());

        CommonEnum enum2 = CommonEnum.LOGIN_SUCCESS;
        assertEquals("登录成功", enum2.getMsg());

        CommonEnum enum3 = CommonEnum.LOGIN_LOCKED;
        assertEquals("账号被锁定,请重置密码", enum3.getMsg());

        CommonEnum enum4 = CommonEnum.REQUEST_SUCCESS;
        assertEquals("请求成功", enum4.getMsg());

        CommonEnum enum5 = CommonEnum.REQUEST_FAILED;
        assertEquals("请求成功", enum5.getMsg());

        CommonEnum enum6 = CommonEnum.JWT_SECRET;
        assertEquals("XX#$%()(#*!()!KL<><MQLMNQNQJQK sdfkjsdrow32234545df>?N<:{LWPW_hisen", enum6.getMsg());

        CommonEnum enum7 = CommonEnum.JWT_PAYLOAD;
        assertEquals("payload", enum7.getMsg());

        CommonEnum enum8 = CommonEnum.JWT_MAXAGE;
        assertEquals("3600000", enum8.getMsg());

        // Additional tests
        CommonEnum enum9 = CommonEnum.JWT_SECRET;
        assertEquals("XX#$%()(#*!()!KL<><MQLMNQNQJQK sdfkjsdrow32234545df>?N<:{LWPW_hisen", enum9.getMsg());

        CommonEnum enum10 = CommonEnum.JWT_PAYLOAD;
        assertEquals("payload", enum10.getMsg());

        CommonEnum enum11 = CommonEnum.REQUEST_SUCCESS;
        assertEquals("请求成功", enum11.getMsg());

        CommonEnum enum12 = CommonEnum.REQUEST_FAILED;
        assertEquals("请求成功", enum12.getMsg());
    }
}
