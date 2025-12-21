package dao;

import model.Song;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongDAO {

    // Thêm bài hát mới
    public void insert(Song song) throws SQLException {
        String sql = "INSERT INTO songs (title, artist, file_path) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getFilePath());
            ps.executeUpdate();
        }
    }

    // Lấy tất cả bài hát
    public List<Song> getAll() throws SQLException {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT id, title, artist, file_path FROM songs";
        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                songs.add(new Song(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("artist"),
                    rs.getString("file_path")
                ));
            }
        }
        return songs;
    }

    public Song findById(int id) throws SQLException {
        String sql = "SELECT id, title, artist, file_path FROM songs WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Song(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("file_path")
                    );
                }
            }
        }
        return null;
    }

    // Cập nhật bài hát
    public void update(Song song) throws SQLException {
        String sql = "UPDATE songs SET title=?, artist=?, file_path=? WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, song.getTitle());
            ps.setString(2, song.getArtist());
            ps.setString(3, song.getFilePath());
            ps.setInt(4, song.getId());
            ps.executeUpdate();
        }
    }

    // Xóa bài hát theo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM songs WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Lấy top 10 bài hát mới nhất
    public List<Song> getTop10Newest() throws SQLException {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs ORDER BY id DESC LIMIT 10";
        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                songs.add(new Song(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("artist"),
                    rs.getString("file_path")
                ));
            }
        }
        return songs;
    }

    public List<Song> search(String keyword) throws SQLException {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT id, title, artist, file_path " +
                     "FROM songs " +
                     "WHERE LOWER(title) LIKE LOWER(?) OR LOWER(artist) LIKE LOWER(?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword.toLowerCase() + "%");
            ps.setString(2, "%" + keyword.toLowerCase() + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Song song = new Song(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("file_path")
                    );
                    songs.add(song);
                }
            }
        }
        return songs;
    }

    // Đếm tổng số bài hát
    public int countSongs() throws SQLException {
        String sql = "SELECT COUNT(*) FROM songs";
        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}