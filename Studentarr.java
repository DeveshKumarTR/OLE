
//Studentarr.java
import java.sql.*;
import java.util.Vector;
import java.lang.ClassNotFoundException;
import java.io.Serializable;
import java.lang.String;

/**
 * This class maintains a vector of all the students registered to take the test
 * by parsing a table of students.
 */
@SuppressWarnings("serial")
public class Studentarr implements Serializable {
	private static final String JDBC_DRIVER_MSACCES = "sun.jdbc.odbc.JdbcOdbcDriver";
	// private static final String JDBC_DRIVER_MSACCES = "jdbc.odbc.JdbcOdbcDriver";
	// JDBC driver name and database URL
	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String DB_URL = "jdbc:mysql://192.168.1.16:3306/students";

	// Database credentials
	static final String USER = "sqluser1";
	static final String PASS = "sqlpass1";
	/**
	 * Vector to hold student objects.
	 */

	public Vector<Student> vec = new Vector<Student>(30, 10);

	/**
	 * Create vector of Student objects based on the table name.
	 * 
	 * @param database  name name of the database
	 * @param tablename name of the table holding the student name and acc- ID.
	 * @exception ClassNotFoundException thrown if jdbc-odbc driver cannot be found.
	 * @exception SQLException           thrown if connection cannot be established
	 */
	public Studentarr(String databasename, String tablename) throws SQLException, ClassNotFoundException {
		try {
			Class.forName(JDBC_DRIVER);
		} catch (ClassNotFoundException e) {
			System.out.println(" Error: Unable to load jdbc-odbc driver " + e.toString());
		}

		// String url = "jdbc:odbc:" + databasename;
		Connection con;
		try {
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			Statement stmt = con.createStatement();
			try {
				ResultSet rs = stmt.executeQuery(" SELECT * FROM " + tablename);
				while (rs.next()) {
					Student student = new Student();
					student.name = rs.getString(1).trim();
					student.accID = rs.getString(2).trim();
					vec.addElement(student);
				}
				vec.trimToSize();
			} catch (SQLException e) {
				System.out.println(" Error: Query not working Unable to execute SQL query" + e.toString());
			}
		} catch (SQLException e) {
			System.out.println(" Error: Unable to connect to odbc source " + e.toString());

		}
	}
}
