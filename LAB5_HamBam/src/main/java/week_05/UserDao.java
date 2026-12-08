package week_05;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Đăng ký / đăng nhập với bảng public.password_users: chỉ lưu chuỗi BCrypt (60
 * ký tự), không lưu mật khẩu.
 */
public final class UserDao {

    private UserDao() {
    }

    public static void register(String username, String password) throws SQLException {
        if (username.isBlank()) {
            throw new IllegalArgumentException("Hãy nhập Username.");
        }
        String sql = "INSERT INTO public.password_users(username, password_hash) VALUES (?, ?)";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username.trim());
            ps.setString(2, BCryptUtil.hash(password));
            ps.executeUpdate();
        } catch (SQLException ex) {
            if ("23505".equals(ex.getSQLState())) { // PostgreSQL: 23505 = trùng khóa UNIQUE
                throw new IllegalArgumentException("Username đã tồn tại.");
            }
            throw ex;
        }
    }

    /** true nếu đúng mật khẩu. */
    public static boolean login(String username, String password) throws SQLException {
        String sql = "SELECT password_hash FROM public.password_users WHERE username = ?";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && BCryptUtil.verify(password, rs.getString(1));
            }
        }
    }
}