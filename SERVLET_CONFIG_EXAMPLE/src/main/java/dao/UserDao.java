package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import  util.DBUtility;
import org.apache.catalina.User;

public class UserDao {

    public void saveUser(pojo.User user) {

        String sql = "INSERT INTO users(name) VALUES (?)";

        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
