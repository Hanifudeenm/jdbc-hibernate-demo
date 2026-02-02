package static_sql_programs;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeletingValues {

	public static void main(String[] args) {
		try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "8870");
		Statement st=con.createStatement();
		int rows =st.executeUpdate("insert into users (userid,name,age)values(5,'Hanif',22)");
		if(rows>0) {
			System.out.println(rows+"users inserted successfully");
		}
		con.close();
	}
		catch(Exception e) {
			System.out.println(e);
			}
		}
	
}