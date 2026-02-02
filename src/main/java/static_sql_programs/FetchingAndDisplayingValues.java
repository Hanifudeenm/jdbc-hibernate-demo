
package static_sql_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchingAndDisplayingValues {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("org.postgresql.Driver");

		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");

		Statement st = con.createStatement();

		ResultSet rs = st.executeQuery("SELECT * FROM users WHERE age > 25");

		while (rs.next()) {
			System.out.println( rs.getString("name") + "  " + rs.getInt("age"));
		}

		con.close();
	}
}
