package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import static utils.DBUtils.getConnection;

public class Ps3 {

    private static final String sql = 
        "update my_emp set salary = ? where empid = ?";

    public static void main(String[] args) {
    	int result=0;

        try (Scanner sc = new Scanner(System.in);
             Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.println("Enter empid to update:");
            int empid = sc.nextInt();

            System.out.println("Enter new salary:");
            float salary = sc.nextFloat();
             result = pst.executeUpdate();
        
        
        
            if (result == 0)
                System.out.println("No employee found with this empid.");
            else
                System.out.println("Record updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
