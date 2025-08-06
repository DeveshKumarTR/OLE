
//Client Server communication through JAVA
// Client.java
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 * This class represents one client connection and handles conversation with the
 * server
 */

public class Client {
	private Socket soc;
	/**
	 * The infoPacket object for this client.This is retrieved through the socket
	 * connection to host (if one is established) and used to check whether student
	 * name and accID are valid.
	 */
	public infoPacket infopacket;
	/**
	 * The name of the student represented by this client.
	 */
	public String studentname;
	/**
	 * The accessionID of the student represented by this client.
	 */
	public String accID;
	/**
	 * The hostname of the nachine the client desires to connect/has conne- ctedto
	 */
	public String host;

	/**
	 * Creates Client object based on parameters.
	 * 
	 * @param student The name of the student represented by this client.
	 * @param The     accID of the student represented by this client.
	 * @param The     hostname of the nachine the client desires to connect to.
	 */

	Client(String student, String accID, String host) {
		this.studentname = student;
		this.accID = accID;
		this.host = host;
	}

	/**
	 * Connects to the host.
	 * 
	 * @exception IOException if unable to establish socket connection to host
	 */

	public void connect() {
		try {
			soc = new Socket(host, 6583);
		} catch (IOException e) {
			System.out.println("Error:Unable to connect to host" + e.toString());
		}
	}

	public void disconnect() {
		try {
			soc.close();
		} catch (IOException e) {
			System.out.println("Error:Unable to disconnect to host" + e.toString());
		}
	}

	public void getInfo() {
		try {
			ObjectInputStream ois = new ObjectInputStream(soc.getInputStream());
			try {
				infopacket = (infoPacket) ois.readObject();
			} catch (Exception e) {
				System.out.println("Error:Unable to read vector" + e.toString());
			}
		} catch (Exception e) {
			System.out.println("Error:Unable to access Client Input Stream" + e.toString());
		}
	}

	public void sendInfo(oneResult or) {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(soc.getOutputStream());
			try {
				oos.writeObject(or);
			} catch (Exception e) {
				System.out.println("Error:Unable to write vector" + e.toString());
			}
		} catch (Exception e) {
			System.out.println("Error:(From Client Side)Unable to access Client Input Stream" + e.toString());
		}
	}

	/*************************************************************************/
	public void sendInfo(String s) {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(soc.getOutputStream());

			try {
				/////////////////////////////////////
				// name &acc id of stud also shuld be sent
				/////////////////////////////////////
				// for(int i=0;i<l;i++)
				oos.writeObject(s);
				System.out.println("String written........");
			} catch (Exception e) {
				System.out.println("Error:Unable to write vector" + e.toString());
			}
		} catch (Exception e) {
			System.out.println("Error:(From Client Side)Unable to access Client Input Stream" + e.toString());
		}
	}
}