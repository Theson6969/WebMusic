package dao;

import model.Album;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlbumDAO {
    public void insert(Album album) throws SQLException {
        String sql = "INSERT INTO albums (user_id, name) VALUES (?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, album.getUserId());
            ps.setString(2, album.getName());
            ps.executeUpdate();
        }
    }

    public List<Album> getAll() throws SQLException {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT id, user_id, name FROM albums";
        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                albums.add(new Album(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("name")
                ));
            }
        }
        return albums;
    }
}