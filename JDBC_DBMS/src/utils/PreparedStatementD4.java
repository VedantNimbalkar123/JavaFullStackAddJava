package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import static utils.DBUtils.getConnection;

public class PreparedStatementD4 {

    private static final String sql =
        "delete from my_emp where empid=?";

    public static void main(String[] args) {

        int count = 0;
        int result = 0;

        try (Scanner sc = new Scanner(System.in);
             Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.println("Enter how many records you want to delete:");
            count = sc.nextInt();

            for (int i = 1; i <= count; i++) {

                System.out.println("Enter empid to delete:");
                pst.setInt(1, sc.nextInt());

                result = pst.executeUpdate();

                if (result == 0)
                    System.out.println(" Employee not found, nothing deleted.");
                else
                    System.out.println(" Employee deleted successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
