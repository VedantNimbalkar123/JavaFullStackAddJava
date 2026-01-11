package utils;
import static utils.DBUtils.getConnection;
import java.sql.*;
import java.util.Scanner;

public class TestProcedure2 {
    public static void main(String[] args) {
        String sql = "{CALL pgetname5(?, ?)}";

        try (Scanner sc = new Scanner(System.in);
             Connection con = getConnection()) {

            CallableStatement cst = con.prepareCall(sql);

            // 3. Set IN parameter
            System.out.println("Enter empid:");
            cst.setInt(1, sc.nextInt());

            // 4. Register OUT parameter
            cst.registerOutParameter(2, Types.VARCHAR);

            // 5. Execute
            cst.execute();

            // 6. Retrieve OUT parameter
            String empname = cst.getString(2);
            System.out.println("Employee Name: " + empname);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
