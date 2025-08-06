//oneResult.java
/**
 * This class holds the name, accID and score of a single student.
 */
public class oneResult implements java.io.Serializable {
	/**
	 * Name of the student
	 */
	public String name;
	/**
	 * AccessionID of the student.
	 */
	public String accID;
	/**
	 * Score of the student.
	 */
	public int score;

	/**
	 * constructs this object based on the parameteres.
	 * 
	 * @param n     student name.
	 * @param id    student ID.
	 * @param score student's score.
	 */
	public oneResult(String name, String id, int score) {
		this.name = name;
		this.accID = id;
		this.score = score;
	}
}