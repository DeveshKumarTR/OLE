//resultFormula.java
/**
 * This class calculates the test scores based on the weightage of correct and
 * incorrect answers.
 */
public class resultFormula implements java.io.Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * Weight of the correct answer.
	 */
	private int weightRight;
	/**
	 * Weight of the incorrect answer(implicitly negative).
	 */
	private int weightWrong;

	/**
	 * Constructs this object using input parameters.
	 * 
	 * @param weightRight :weight of a correct answer.
	 * @param weightWrong :weight of a incorrect answer.
	 */
	public resultFormula(int weightRight, int weightWrong) {
		this.weightRight = weightRight;
		this.weightWrong = weightWrong;
	}

	/**
	 * Calculates test score.
	 * 
	 * @param right :number of correct answers.
	 * @param wrong :number of incorrect answers.
	 * @return test score.
	 */
	public int getMarks(int right, int wrong) {
		int total = ((weightRight * right) - (weightWrong * wrong));
		return (total < 0 ? 0 : total);
	}

}
