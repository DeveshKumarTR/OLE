
//resultFile.java
import java.io.RandomAccessFile;
import java.io.File;
import java.io.IOException;
import java.lang.Exception;

/**
 * This class creates a RandomAccessFile to hold the result of a parti- cular
 * test. It opens it for Writing and writes in the header lines as indicated in
 * its constructor. Individual results (student name and marks) are written on
 * indication by the Server object.
 */
public class resultFile {
	private String fileName;
	private RandomAccessFile raf;
	private File file;

	/**
	 * Creates a resultFile object and opens it in write mode.
	 * 
	 * @param fname Name of file object to hold result.
	 * @param h1    Main heading of the test. This heading will form the header of
	 *              the file genereted to hold the result.
	 * @param h2    Second Level heading of the test. This heading will form the
	 *              header of the file genereted to hold the result.
	 * @exception Exception if unable to create result file.
	 */
	public resultFile(String fName, String h1, String h2) throws Exception {
		try {
			file = new File("C:\\Users\\u0123975\\eclipse-workspace\\Online Examination\\src\\RESULTS\\" + fName);
			System.out.println(file);
			raf = new RandomAccessFile(file, "rw");
			raf.writeBytes(h1 + "\n");
			raf.writeBytes(h2 + "\n");
		} catch (Exception e) {
			System.out.println("Error : Unable to create Reslt file" + e.toString());
		}
	}

	/**
	 * Adds a result to the resultFile object. This method updates the resultFile
	 * object with the oneResult object obtained from the server.
	 * 
	 * @param or oneResult object representing a client's result.
	 * @return nothing.
	 * @exception IOException if unable to add result.
	 */
	public void addoneResult(oneResult or) {
		try {
			raf.writeBytes(or.name);
			raf.writeBytes("\t");
			raf.writeBytes(or.accID);
			raf.writeBytes("\t");
			raf.writeBytes(new Integer(or.score).toString());
			raf.writeBytes("\n");
		} catch (IOException e) {
			System.out.println("Error : Unable to addResult" + e.toString());
		}
	}

	public void addoneResult1(String s) {
		try {
			raf.writeBytes(s);
			raf.writeBytes("\t");

		} catch (IOException e) {
			System.out.println("Error : Unable to addResult" + e.toString());
		}
	}
}