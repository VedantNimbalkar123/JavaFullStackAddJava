package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import static utils.DBUtils.getConnection;

public class PreparedStatement2 {

    private static final String sql =
        "update into my_emp (empid, name, salary) values (?,?,?)";

    public static void main(String[] args) {

        int count = 0;
        int result = 0;

        try (Scanner sc = new Scanner(System.in);
             Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.println("Enter how many records you want to insert:");
            count = sc.nextInt();

            for (int i = 1; i <= count; i++) {

                System.out.println("Enter empid:");
                pst.setInt(1, sc.nextInt());

                System.out.println("Enter empname:");
                pst.setString(2, sc.next());

                System.out.println("Enter salary:");
                pst.setFloat(3, sc.nextFloat());

                result = pst.executeUpdate();
            }

            System.out.println("Value of result is: " + result);

            if (result == 0)
                System.out.println("Record NOT inserted");
            else
                System.out.println("Record inserted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
