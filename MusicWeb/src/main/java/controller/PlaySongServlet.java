package controller;

import java.io.IOException;
import java.sql.SQLException;

import dao.SongDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Song;

@WebServlet("/playSong")
public class PlaySongServlet extends HttpServlet {
    private SongDAO songDAO = new SongDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            Song song = songDAO.findById(id);
            if (song == null) {
                req.setAttribute("error", "Không tìm thấy bài hát!");
                req.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(req, resp);
                return;
            }

            req.setAttribute("song", song);
            req.getRequestDispatcher("/WEB-INF/view/playSong.jsp").forward(req, resp);
        } catch (NumberFormatException | SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi khi xử lý bài hát.");
            req.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(req, resp);
        }
    
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	doPost(req, resp);
    }
}