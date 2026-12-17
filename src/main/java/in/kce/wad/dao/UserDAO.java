
package in.kce.wad.dao;

import java.sql.*;
import java.util.*;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // Register user
	public boolean register(User u) {
	    String sql = "INSERT INTO bus_users (username, password, email) VALUES (?, ?, ?)";
	    try (Connection con = DBUtil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, u.getUsername());
	        ps.setString(2, u.getPassword());
	        ps.setString(3, u.getEmail());
	        return ps.executeUpdate() == 1;
	    } catch (SQLException e) {
	        // 1062 = duplicate value
	        if (e.getErrorCode() == 1062 && e.getMessage().contains("username")) {
	            return false;
	        }
	        throw new RuntimeException(e);
	    }
	}

    // Login user
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM bus_users "
                   + "WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all users
    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT id, username, email FROM bus_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                list.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
