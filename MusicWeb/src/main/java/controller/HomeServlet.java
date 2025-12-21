package controller;

import dao.SongDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // Redirect tới servlet login, không gọi trực tiếp login.jsp
            resp.sendRedirect(req.getContextPath() + "/login?auth=required");
            return;
        }

        try {
            req.setAttribute("songs", songDAO.getTop10Newest());
            // Forward tới home.jsp trong folder view
            req.getRequestDispatcher("/WEB-INF/view/home.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	doGet(req, resp);
    }
}