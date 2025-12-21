package dao;

import model.Playlist;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDAO {
    public void insert(Playlist playlist) throws SQLException {
        String sql = "INSERT INTO playlists (user_id, name) VALUES (?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlist.getUserId());
            ps.setString(2, playlist.getName());
            ps.executeUpdate();
        }
    }

    public List<Playlist> getAll() throws SQLException {
        List<Playlist> playlists = new ArrayList<>();
        String sql = "SELECT id, user_id, name FROM playlists";
        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                playlists.add(new Playlist(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("name")
                ));
            }
        }
        return playlists;
    }
}