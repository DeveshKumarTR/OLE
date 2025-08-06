//Server.java
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;

/**
 * This class listens for connection requests, passes necessary informatoin to
 * the clients and retrieves test results.
 * <p>
 * This class instantiates a ServerSocket class which listens for connection
 * requests in a thread.Once a connection is established an infoPacket object
 * *for the current test is sent through the clientObjectOutputStre- am. Then
 * Thread execution blocks until a one result object is retrieved through the
 * clientObjectInputStream.This oneResult is passed- on to the resultFile
 * object.
 */
public class Server {
	Questionarr questionarr;
	Studentarr studentarr;
	String heading1;
	String heading2;
	int minutes;
	infoPacket infopacket;
	oneResult oneresult;
	String st1;
	ServerSocket examinationServersocket, pythonServersocket;
	resultFile resultfile;
	resultFormula rf;
	ObjectInputStream ois, ois1;
	Object ob;
	boolean shutDownExaninationServer= false;
	int Examination_PORT;
	int NLP_PORT;
	class ServerThread implements Runnable {
		Socket privateSocket;

		public ServerThread(Socket s) {
			privateSocket = s;
			Thread thread;
			thread = new Thread(this);
			thread.start();
		}

		public void run() {
			ob = new Object();
			try {
				ObjectOutputStream oos = new ObjectOutputStream(privateSocket.getOutputStream());
				oos.writeObject(infopacket);
			} catch (IOException e) {
				System.out.println("Error:Unable to access client outputstream" + e.toString());
			}
			try {
				ObjectInputStream ois = new ObjectInputStream(privateSocket.getInputStream());
				try {
					ob = ois.readObject();
				} catch (Exception e) {
					System.out.println("Object created ");
				}
				try {
					oneresult = (oneResult) ob;
				} catch (Exception e) {
					System.out.println("Fill in the blanks chosen ");
				}

				try {

					st1 = (String) ob;

				} catch (Exception e) {
					System.out.println("Multiple Choice Question selected... ");
				}
			} catch (IOException e) {
				System.out.println("Object input stream not created in server");
			}

			try {
				resultfile.addoneResult(oneresult);
				oneresult = null;
			} catch (Exception err) {
				resultfile.addoneResult1(st1);
			}

		}
	}

	/**
	 * Constructs this object using the testDetails object parameter.
	 * 
	 * @param testdetails :The testDetails's object which holds all the relevant
	 *                    information for a particular test..
	 * @exception IOException if unable to establish connection
	 */
	String readExaminationPort, readNLPPort;
	public Server(testDetails testdetails) {
		try (InputStream input = new FileInputStream("ports.properties")) {

            Properties prop = new Properties();

            // load a properties file
            prop.load(input);
            readExaminationPort = prop.getProperty("Examination_PORT");
            Examination_PORT = Integer.parseInt(readExaminationPort);
            // get the property value and print it out
            System.out.println(prop.getProperty("Examination_PORT"));
            System.out.println(readExaminationPort);
            System.out.println(Examination_PORT);
            
            readNLPPort= prop.getProperty("NLP_PORT");
            NLP_PORT = Integer.parseInt(readNLPPort);
            // get the property value and print it out
            System.out.println(prop.getProperty("NLP_PORT"));
            System.out.println(readNLPPort);
            System.out.println(NLP_PORT);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

		System.out.println("Server ON");
		heading1 = testdetails.heading1;
		heading2 = testdetails.heading2;
		try {
			try {
				resultfile = new resultFile(testdetails.fileName, heading1, heading2);
			} catch (Exception err) {

				System.out.println("Error...In server resultFile" + err.toString());
			}

			try {
				questionarr = new Questionarr(testdetails.dataSource, testdetails.tableQuestions);
			} catch (Exception err) {

				System.out.println("Error...In server Questionarr" + err.toString());
			}
			try {
				studentarr = new Studentarr(testdetails.dataSource, testdetails.tableStudents);
			} catch (Exception err) {

				System.out.println("Permission For OnlineTest Granted by Server...");
			}
		} catch (Exception err) {

			System.out.println("Error...In server" + err.toString());
		}

		rf = new resultFormula(testdetails.rightWeight, testdetails.wrongWeight);
		System.out.println("Marks for Correct Answer is: " + testdetails.rightWeight);
		System.out.println("Marks for Incorrect Answer is: " + testdetails.wrongWeight);

		minutes = testDetails.duration;
		System.out.println("Time for exam in minutes  is: " + minutes);
		infopacket = new infoPacket(questionarr, studentarr, heading1, heading2, rf, minutes);

		//Socket privateSocket1;
		try {
			examinationServersocket = new ServerSocket(Examination_PORT);
			System.out.println("Examination Server Initiailized on Port: " + Examination_PORT);
			while (shutDownExaninationServer != true) {
				try {
					Socket examinationSocket = examinationServersocket.accept();
					new ServerThread(examinationSocket);
					System.out.println("Examination server socket thread listening...");
				} catch (IOException e) {
					System.out.println("Error:unable to attach Examination Server Socket to port" + e.toString());
				}
			}
		} catch (IOException e) {
			System.out.println("Error:unable to Listen to port" + e.toString());
		}

		//server port for Python connect for NLP analysis
		try {
			pythonServersocket = new ServerSocket(NLP_PORT);
			System.out.println("NLP plugged in PYTHON ENTRY PORT: " + NLP_PORT);
			while (true) {
				try {
					Socket nlpSocket = pythonServersocket.accept();
					new ServerThread(nlpSocket);
					System.out.println("NLP server socket listening");
				} catch (IOException e) {
					System.out.println("Error:unable to attach pythonServerSocket to NLP port " + e.toString());
				}
			}
		} catch (IOException e) {
			System.out.println("Error:unable to Listen to NLP port" + e.toString());
		}
	}
}
