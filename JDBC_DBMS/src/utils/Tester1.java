package utils;

import static utils.DBUtils.getConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class Tester1 {

	public static void main(String[] args) {
		try (Connection con = getConnection()) {

			System.out.println("Established connection.." + con);
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
