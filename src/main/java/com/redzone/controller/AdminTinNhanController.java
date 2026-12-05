package com.redzone.controller;

import com.redzone.util.TinNhanStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/tin-nhan")
public class AdminTinNhanController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr = req.getParameter("id");

        if ("resolve".equals(action) && idStr != null) {
            TinNhanStore.resolveMessage(Integer.parseInt(idStr), "Nhân viên đã hỗ trợ tại máy.");
            resp.sendRedirect(req.getContextPath() + "/admin/tin-nhan");
            return;
        } else if ("delete".equals(action) && idStr != null) {
            TinNhanStore.deleteMessage(Integer.parseInt(idStr));
            resp.sendRedirect(req.getContextPath() + "/admin/tin-nhan");
            return;
        }

        req.setAttribute("listTinNhan", TinNhanStore.getAll());
        req.setAttribute("unreadCount", TinNhanStore.countUnread());
        req.getRequestDispatcher("/views/admin/tin_nhan.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        if ("demo".equals(action)) {
            String tenKhach = req.getParameter("tenKhach");
            String tenMay = req.getParameter("tenMay");
            String loaiYeuCau = req.getParameter("loaiYeuCau");
            String noiDung = req.getParameter("noiDung");
            if (noiDung != null && !noiDung.trim().isEmpty()) {
                TinNhanStore.addMessage(tenKhach, tenMay, loaiYeuCau, noiDung.trim());
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/tin-nhan");
    }
}