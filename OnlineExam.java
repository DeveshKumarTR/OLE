
//OnlineExam.java
/*import com.sun.java.swing.*;
import com.sun.java.swing.border.*;*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * This class instantiates a frame object to display the login screen. Login
 * screen is used to enter the students name,accID and host to to connect to.
 * This inturn instantiates a userInterface object.
 * <p>
 * This class validates the name and accID using the infoPacket of
 * userInterface's Client object. Either the userInterface is displayed
 * otherwise a dialog box giving an error is displayed.
 */
public class OnlineExam {
	Frame frame;

	JButton stud;
	JButton admin;
	JButton cancel;

	JLabel projLabel;
	JLabel projLabel0;
	JLabel projLabel1;
	JLabel projLabel2;
	JLabel projLabel3;
	JLabel projLabel4;
	JLabel projLabel5;

	public static void main(String args[]) {
		System.out.println("Starting OnLineExam...");

		@SuppressWarnings("unused")
		OnlineExam ole = new OnlineExam();
	}

	@SuppressWarnings("deprecation")
	public OnlineExam() {
		frame = new Frame("ONLINE EXAMINATION SCREEN...");
		frame.setBounds(100, 200, 530, 250);
		frame.setResizable(false);
		frame.setBackground(new Color(200, 255, 255));

		projLabel = new JLabel();
		projLabel.setBounds(new Rectangle(200, 45, 250, 20));
		projLabel.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel.setText("ProjectGuide: ");

		projLabel0 = new JLabel();
		projLabel0.setBounds(new Rectangle(200, 65, 250, 20));
		projLabel0.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel0.setText(" Prof.S.M.Chadchan");

		projLabel1 = new JLabel();
		projLabel1.setBounds(new Rectangle(100, 85, 250, 20));
		projLabel1.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel1.setText("ProjectTeam Members:");

		projLabel2 = new JLabel();
		projLabel2.setBounds(new Rectangle(100, 105, 250, 20));
		projLabel2.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel2.setText("Devesh Kumar");

		projLabel3 = new JLabel();
		projLabel3.setBounds(new Rectangle(100, 125, 250, 20));
		projLabel3.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel3.setText("Bijay Sinha");

		projLabel4 = new JLabel();
		projLabel4.setBounds(new Rectangle(100, 145, 250, 20));
		projLabel4.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel4.setText("Rahul Kumar");

		projLabel5 = new JLabel();
		projLabel5.setBounds(new Rectangle(100, 165, 250, 20));
		projLabel5.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel5.setText("Miss.Samhita Barman");

		stud = new JButton();
		stud.setBounds(new Rectangle(27, 200, 150, 30));
		stud.setText("Student Login");
		stud.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				stud.setEnabled(false);
				frame.setVisible(false);
				Login li = new Login();
			}
		});

		admin = new JButton();
		admin.setBounds(new Rectangle(185, 200, 150, 30));
		admin.setText("Administrator");
		admin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				admin.setEnabled(false);
				frame.setVisible(false);
				JFrame f = new DataExchangeTest();
				//f.show();
				f.setVisible(true);
			}
		});

		cancel = new JButton();
		cancel.setBounds(new Rectangle(350, 200, 80, 30));
		cancel.setText("Cancel");
		cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});

		frame.setLayout(null);

		frame.add(projLabel);
		frame.add(projLabel0);
		frame.add(projLabel1);
		frame.add(projLabel2);
		frame.add(projLabel3);
		frame.add(projLabel4);
		frame.add(projLabel5);

		frame.add(stud);
		frame.add(admin);
		frame.add(cancel);
		//frame.show();
		frame.setVisible(true);
		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}

}