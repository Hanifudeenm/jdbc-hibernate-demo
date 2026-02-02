package dynamic_sql_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Dynamic2 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");
		PreparedStatement ps = con.prepareStatement("select* from users where age>?");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a age:");
		int age = sc.nextInt();
		ps.setInt(1, age);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
		}
		
		con.close();
	}
}
