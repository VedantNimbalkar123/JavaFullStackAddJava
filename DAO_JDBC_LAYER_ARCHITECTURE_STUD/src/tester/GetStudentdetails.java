package tester;

import java.util.List;
import java.util.Scanner;

import dao.StudentDaoImpl;
import pojo.Student;

public class GetStudentdetails {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            StudentDaoImpl dao = new StudentDaoImpl();

            System.out.print("Enter student standard: ");
            String studentstd = sc.next();

            System.out.print("Enter begin date (yyyy-mm-dd): ");
            String beginDate = sc.next();

            System.out.print("Enter end date (yyyy-mm-dd): ");
            String endDate = sc.next();

            List<Student> list =
                    dao.getStudentDetails(studentstd, beginDate, endDate);

            if (list.isEmpty()) {
                System.out.println("No students found.");
            } else {
                list.forEach(System.out::println);
            }

            dao.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
