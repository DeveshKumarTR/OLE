//Question.java
/**
 * This class holds one questun text and associated choices and the correct
 * answer.
 */
public class Question implements java.io.Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3570018944394573184L;
	/**
	 * Question text
	 */
	public String question;
	/**
	 * Text of first option.
	 */
	public String choice1;
	/**
	 * Text of second option.
	 */
	public String choice2;
	/**
	 * Text of third option.
	 */
	public String choice3;
	/**
	 * Text of fourth option.
	 */
	public String choice4;
	/**
	 * Integer representing correct choice.
	 */
	public int answer;
}