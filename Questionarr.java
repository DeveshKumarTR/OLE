
//Questionarr.java
import java.sql.*;
import java.util.Vector;
import java.lang.ClassNotFoundException;
import java.io.Serializable;

/**
 * This class maintains a vector of all the questions to be asked in the test by
 * parsing a table of questions.
 */

public class Questionarr implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 5356090189555843262L;
	/**
	 * Vector to hold Question objects.
	 */
	public Vector<Question> vec = new Vector<Question>(30, 10);
	// JDBC driver name and database URL
	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String DB_URL = "jdbc:mysql://192.168.1.16:3306/students";

	// Database credentials
	static final String USER = "sqluser1";
	static final String PASS = "sqlpass1";

	/**
	 * Create vector of Question objects based on the table name.
	 * 
	 * @param database  name name of the database
	 * @param tablename name of the table holding the question text,choices and
	 *                  answers
	 * @exception ClassNotFoundException thrown if jdbc-odbc driver cannot be found.
	 * @exception SQLException           thrown if connection cannot be established
	 */
	public Questionarr(String databasename, String tablename) throws SQLException, ClassNotFoundException {
		try {
			// Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
			Class.forName(JDBC_DRIVER);
		} catch (ClassNotFoundException e) {
			System.out.println(" Error: Unable to load Jdbc-Odbc Driver " + e.toString());
		}
		// String url="jdbc:odbc:"+databasename;
		Connection con;
		try {
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			Statement stmt = con.createStatement();
			try {
				ResultSet rs = stmt.executeQuery("SELECT * FROM " + tablename);
				while (rs.next()) {
					Question tempquestion = new Question();
					tempquestion.question = rs.getString(1);
					tempquestion.choice1 = rs.getString(2);
					tempquestion.choice2 = rs.getString(3);
					tempquestion.choice3 = rs.getString(4);
					tempquestion.choice4 = rs.getString(5);
					tempquestion.answer = rs.getInt(6);
					vec.addElement(tempquestion);
				}
				vec.trimToSize();
			} catch (SQLException e) {
				System.out.println(" Error: Unable to execute Sql Query" + e.toString());
			}
		} catch (SQLException e) {
			System.out.println(" Error: Unable to connect to Odbc Source " + e.toString());

		}
	}
}
