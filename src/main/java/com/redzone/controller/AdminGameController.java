package com.redzone.controller;

import com.redzone.dao.GameDAO;
import com.redzone.model.Game;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/admin/games"})
public class AdminGameController extends HttpServlet {
    private GameDAO dao = new GameDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.trim().isEmpty()) {
                dao.deleteGame(Integer.parseInt(idStr.trim()));
            }
            response.sendRedirect(request.getContextPath() + "/admin/games");
            return;
        }

        List<Game> gameList = dao.getAllGames();
        request.setAttribute("gameList", gameList);
        request.getRequestDispatcher("/views/admin/game_list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String type = request.getParameter("type");
        String tenGame = request.getParameter("tenGame");
        String nhaPhatHanh = request.getParameter("nhaPhatHanh");
        String theLoai = request.getParameter("theLoai");
        String tag = request.getParameter("tag");
        String hinhAnh = request.getParameter("hinhAnh");

        if ("add".equals(type)) {
            dao.addGame(new Game(0, tenGame, nhaPhatHanh, theLoai, tag, hinhAnh));
        } else if ("update".equals(type)) {
            int maGame = Integer.parseInt(request.getParameter("maGame"));
            dao.updateGame(new Game(maGame, tenGame, nhaPhatHanh, theLoai, tag, hinhAnh));
        }

        response.sendRedirect(request.getContextPath() + "/admin/games");
    }
}