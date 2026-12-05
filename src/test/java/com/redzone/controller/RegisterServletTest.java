package com.redzone.controller;

import com.redzone.dao.TaiKhoanDAO;
import com.redzone.model.TaiKhoan;
import com.redzone.util.PasswordUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RegisterServletTest {

    @Mock
    private TaiKhoanDAO dao;
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private RegisterServlet servlet;

    @Test
    @Tag("smoke")
    void CTRL_REG_001_RegisterSuccess_CreatesPendingMember() throws Exception {
        when(request.getParameter("username")).thenReturn("newuser01");
        when(request.getParameter("password")).thenReturn("123456");
        when(request.getParameter("fullName")).thenReturn("Test User");
        when(dao.addUser(any(TaiKhoan.class))).thenReturn(true);

        servlet.doPost(request, response);

        ArgumentCaptor<TaiKhoan> captor = ArgumentCaptor.forClass(TaiKhoan.class);
        verify(dao).addUser(captor.capture());
        TaiKhoan saved = captor.getValue();
        assertEquals("newuser01", saved.getUsername());
        assertEquals(PasswordUtil.hashSHA256("123456"), saved.getPassword());
        assertEquals("Member", saved.getRole());
        assertEquals(2, saved.getTrangThai());
        assertEquals(0.0, saved.getBalance());
        verify(response).sendRedirect("index.jsp?success=registered");
    }

    @Test
    void CTRL_REG_002_RegisterFailed_RedirectsWithError() throws Exception {
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("123456");
        when(request.getParameter("fullName")).thenReturn("Duplicate");
        when(dao.addUser(any(TaiKhoan.class))).thenReturn(false);

        servlet.doPost(request, response);

        verify(response).sendRedirect("register.jsp?error=failed");
    }
}