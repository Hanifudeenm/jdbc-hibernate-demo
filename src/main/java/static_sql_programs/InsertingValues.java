package static_sql_programs;
import java .sql.Connection;
import java .sql.DriverManager;
import java .sql.Statement;

public class InsertingValues {

	public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb","postgres", "8870");
		Statement st=con.createStatement();
		st.execute("insert into users(userid,name,age)values(4,'safrin',20)");
		System.out.println("user detail inserted");
		con.close();
	}
	catch(Exception e) {
		System.out.println(e);
	}

	}

}
