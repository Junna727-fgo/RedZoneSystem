package com.redzone.controller;

import com.redzone.dao.TaiKhoanDAO;
import com.redzone.model.TaiKhoan;
import com.redzone.util.PasswordUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginServletTest {

    @Mock
    private TaiKhoanDAO dao;
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private HttpSession session;

    @InjectMocks
    private LoginServlet servlet;

    private void mockLoginRequest(String user, String pass, String remember) {
        when(request.getParameter("username")).thenReturn(user);
        when(request.getParameter("password")).thenReturn(pass);
        when(request.getParameter("remember")).thenReturn(remember);
        lenient().when(request.getContextPath()).thenReturn("/RedZoneSystem");
    }

    @Test
    @Tag("smoke")
    void CTRL_LOG_001_AdminLoginSuccess() throws Exception {
        mockLoginRequest("admin", "123456", null);
        TaiKhoan admin = new TaiKhoan(1, "admin", PasswordUtil.hashSHA256("123456"), "Admin", "Admin", 1, 0);
        when(dao.checkLogin("admin", PasswordUtil.hashSHA256("123456"))).thenReturn(admin);
        when(request.getSession(true)).thenReturn(session);

        servlet.doPost(request, response);

        verify(session).setAttribute("user", admin);
        verify(session).setMaxInactiveInterval(30 * 60);
        verify(response).sendRedirect("/RedZoneSystem/admin/dashboard");
    }

    @Test
    void CTRL_LOG_002_ItLoginSuccess() throws Exception {
        mockLoginRequest("it01", "123456", null);
        TaiKhoan itUser = new TaiKhoan(2, "it01", PasswordUtil.hashSHA256("123456"), "IT", "IT", 1, 0);
        when(dao.checkLogin("it01", PasswordUtil.hashSHA256("123456"))).thenReturn(itUser);
        when(request.getSession(true)).thenReturn(session);

        servlet.doPost(request, response);

        verify(response).sendRedirect("/RedZoneSystem/it/dashboard");
    }

    @Test
    @Tag("smoke")
    void CTRL_LOG_003_MemberBalanceExactBoundary167_Success() throws Exception {
        mockLoginRequest("mem01", "123456", null);
        TaiKhoan member = new TaiKhoan(3, "mem01", PasswordUtil.hashSHA256("123456"), "Member", "Member", 1, 167.0);
        when(dao.checkLogin("mem01", PasswordUtil.hashSHA256("123456"))).thenReturn(member);
        when(request.getSession(true)).thenReturn(session);

        servlet.doPost(request, response);

        verify(session, never()).invalidate();
        verify(response).sendRedirect("/RedZoneSystem/profile");
    }

    @Test
    @Tag("smoke")
    void CTRL_LOG_004_MemberBalanceBelowBoundary166_OutOfTime() throws Exception {
        mockLoginRequest("mem02", "123456", null);
        TaiKhoan member = new TaiKhoan(4, "mem02", PasswordUtil.hashSHA256("123456"), "Member", "Member", 1, 166.0);
        when(dao.checkLogin("mem02", PasswordUtil.hashSHA256("123456"))).thenReturn(member);
        when(request.getSession(true)).thenReturn(session);

        servlet.doPost(request, response);

        verify(session).invalidate();
        verify(response).sendRedirect("/RedZoneSystem/index.jsp?error=out_of_time");
    }

    @Test
    void CTRL_LOG_005_RememberMeChecked_Sets7DaysCookies() throws Exception {
        mockLoginRequest("admin", "123456", "on");
        TaiKhoan admin = new TaiKhoan(1, "admin", PasswordUtil.hashSHA256("123456"), "Admin", "Admin", 1, 0);
        when(dao.checkLogin("admin", PasswordUtil.hashSHA256("123456"))).thenReturn(admin);
        when(request.getSession(true)).thenReturn(session);

        servlet.doPost(request, response);

        ArgumentCaptor<Cookie> cookieCaptor = ArgumentCaptor.forClass(Cookie.class);
        verify(response, times(2)).addCookie(cookieCaptor.capture());
        List<Cookie> cookies = cookieCaptor.getAllValues();
        for (Cookie c : cookies) {
            assertEquals(7 * 24 * 60 * 60, c.getMaxAge());
            assertTrue(c.isHttpOnly());
        }
    }

    @Test
    void CTRL_LOG_006_WrongPassword_RedirectsWithError() throws Exception {
        mockLoginRequest("admin", "saimatkhau", null);
        when(dao.checkLogin("admin", PasswordUtil.hashSHA256("saimatkhau"))).thenReturn(null);

        servlet.doPost(request, response);

        verify(request, never()).getSession(true);
        verify(response).sendRedirect("/RedZoneSystem/index.jsp?error=invalid");
    }
}