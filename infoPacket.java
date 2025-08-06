//infoPacket.java
/**
 * This class holds all the information,to be passed on to the client,
 * pertaining to the particular test
 */
@SuppressWarnings("serial")
public class infoPacket implements java.io.Serializable {
	/**
	 * Questionarr object holding all the Question objects.
	 */
	public Questionarr questionarr;
	/**
	 * Studentarr object holding all the Student objects.
	 */
	public Studentarr studentarr;
	/**
	 * The main heading for the test.
	 */
	public String heading1;
	/**
	 * The second level heading for the test.
	 */
	public String heading2;
	/**
	 * The rusultFormula object for the current test.
	 */
	public resultFormula rf;
	/**
	 * Test duration in minutes.
	 */
	public int minutes;

	/**
	 * Constructs the infoPacket object using input parameters.
	 * 
	 * @param qarr    Questionarr object holding all the question objects.
	 * @param sarr    Studentarr object holding all the student objects.
	 * @param h1      The main heading for the test.
	 * @param h2      The second level heading for the test
	 * @param rf      The rusultFormula object for the current test.
	 * @param minutes Test duration in minutes.
	 */
	public infoPacket(Questionarr qarr, Studentarr sarr, String h1, String h2, resultFormula rf, int minutes) {
		this.questionarr = qarr;
		this.studentarr = sarr;
		this.heading1 = h1;
		this.heading2 = h2;
		this.rf = rf;
		this.minutes = minutes;
	}
}
