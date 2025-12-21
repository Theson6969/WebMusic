package controller;

import dao.ConnectionManager;
import dao.SongDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/playSong")
public class PlaySongServlet extends HttpServlet {
    private SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp?auth=required");
            return;
        }

        int songId = Integer.parseInt(req.getParameter("id"));
        try {
            req.setAttribute("song", songDAO.findById(songId));
            req.getRequestDispatcher("playSong.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}