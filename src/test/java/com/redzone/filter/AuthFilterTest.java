package com.redzone.filter;

import com.redzone.model.TaiKhoan;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthFilterTest {

    private AuthFilter filter;

    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;
    @Mock
    private FilterChain chain;
    @Mock
    private HttpSession session;

    @BeforeEach
    void setUp() {
        filter = new AuthFilter();
        when(request.getContextPath()).thenReturn("/RedZoneSystem");
    }

    @Test
    @Tag("smoke")
    void FLT_001_PublicPath_AllowedWithoutLogin() throws Exception {
        when(request.getRequestURI()).thenReturn("/RedZoneSystem/index.jsp");

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    @Tag("smoke")
    void FLT_002_AdminPath_BlockedWhenNotLoggedIn() throws Exception {
        when(request.getRequestURI()).thenReturn("/RedZoneSystem/admin/dashboard");
        when(request.getSession(false)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/RedZoneSystem/index.jsp?error=login_required");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    void FLT_003_AdminPath_BlockedForMemberRole() throws Exception {
        TaiKhoan member = new TaiKhoan(2, "mem01", "hash", "Member", "Member", 1, 50000);
        when(request.getRequestURI()).thenReturn("/RedZoneSystem/admin/dich-vu");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(member);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/RedZoneSystem/index.jsp?error=unauthorized");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    void FLT_004_ItPath_BlockedForAdminRole() throws Exception {
        TaiKhoan admin = new TaiKhoan(1, "admin", "hash", "Admin", "Admin", 1, 0);
        when(request.getRequestURI()).thenReturn("/RedZoneSystem/it/dashboard");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(admin);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/RedZoneSystem/index.jsp?error=unauthorized");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    @Tag("smoke")
    void FLT_005_AdminPath_AllowedForAdminAndSetsNoCache() throws Exception {
        TaiKhoan admin = new TaiKhoan(1, "admin", "hash", "Admin", "Admin", 1, 0);
        when(request.getRequestURI()).thenReturn("/RedZoneSystem/admin/dashboard");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(admin);

        filter.doFilter(request, response, chain);

        verify(response).setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        verify(chain).doFilter(request, response);
    }
}