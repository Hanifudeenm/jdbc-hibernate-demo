package dynamic_sql_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DynamicDelete {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");
		PreparedStatement ps = con.prepareStatement("DELETE FROM users WHERE userid = ?");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a user id");
		int id = sc.nextInt();

		ps.setInt(1, id);

		int rows = ps.executeUpdate();
		if (rows > 0) {
			System.out.println(rows +   "user detail deleted");
		} else {
			System.out.println("user detail not deleted");
		}

		con.close();
	}
}
