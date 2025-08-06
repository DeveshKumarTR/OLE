//testDetails.java
/**
 * This class holds all the information about a test,as is required to start a
 * test session.
 */
public class testDetails {
	/**
	 * The main heading for the test. This heading will eventually be dis- played on
	 * the user interface screen and also as the header in the - result file.
	 */
	public String heading1;
	/**
	 * The second level heading for the test.This heading will eventually- be
	 * displayed on the user interface screen and also as the header in the result
	 * file.
	 */
	public String heading2;
	/**
	 * The duration of the test in minutes.
	 */
	public static int duration;

	/**
	 * The ODBC DataSource holding the tables for students & questions.
	 */
	public String dataSource;
	/**
	 * The table name holding the Question.
	 */
	public String tableQuestions;
	/**
	 * The table name holding the Student details.
	 */
	public String tableStudents;
	/**
	 * The name of the file to hold results of all the clients for the test.
	 */
	public String fileName;
	/**
	 * The weightage of a correct answer.
	 */
	public int rightWeight;
	/**
	 * The weightage of a incorrect answer(implicitly negative).
	 */
	public int wrongWeight;

}
