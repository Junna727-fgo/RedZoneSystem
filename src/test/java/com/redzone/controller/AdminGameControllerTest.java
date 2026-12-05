package com.redzone.controller;

import com.redzone.dao.GameDAO;
import com.redzone.model.Game;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminGameControllerTest {

    @Mock
    private GameDAO dao;
    @Mock
    private HttpServletRequest request;
    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminGameController controller;

    @Test
    @Tag("smoke")
    void CTRL_GAME_001_AddGame_RedirectsToGameList() throws Exception {
        when(request.getParameter("type")).thenReturn("add");
        when(request.getParameter("tenGame")).thenReturn("GTA V");
        when(request.getParameter("nhaPhatHanh")).thenReturn("Rockstar");
        when(request.getParameter("theLoai")).thenReturn("RPG");
        when(request.getParameter("tag")).thenReturn("HOT");
        when(request.getParameter("hinhAnh")).thenReturn("img.jpg");
        when(request.getContextPath()).thenReturn("");

        controller.doPost(request, response);

        verify(dao).addGame(any(Game.class));
        verify(response).sendRedirect("/admin/games");
    }

    @Test
    void CTRL_GAME_002_DeleteGame_CallsDaoAndRedirects() throws Exception {
        when(request.getParameter("action")).thenReturn("delete");
        when(request.getParameter("id")).thenReturn("5");
        when(request.getContextPath()).thenReturn("");

        controller.doGet(request, response);

        verify(dao).deleteGame(5);
        verify(response).sendRedirect("/admin/games");
    }
}