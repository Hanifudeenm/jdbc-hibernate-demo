package dynamic_sql_programs;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class CallingProcedureName {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // 1. Load Driver
        Class.forName("org.postgresql.Driver");

        // 2. Create Connection
        Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/mydb",
                "postgres",
                "8870"
        );

        // 3. Prepare CALL statement
        CallableStatement cs = con.prepareCall("CALL add_user(?,?,?)");

        // 4. Input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int userid = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        // 5. Set values (IMPORTANT)
        cs.setInt(1, userid);   // 1st ?
        cs.setString(2, name);  // 2nd ?
        cs.setInt(3, age);      // 3rd ?

        // 6. Execute procedure
        cs.execute();

        System.out.println("User inserted successfully via Stored Procedure");

        // 7. Close
        cs.close();
        con.close();
        sc.close();
    }
}
