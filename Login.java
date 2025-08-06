
//Login.java
/*import com.sun.java.swing.*;
import com.sun.java.swing.border.*;*/
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

/**
 * This class instantiates a frame object to display the login screen. Login
 * screen is used to enter the students name,accID and host to to connect to.
 * This inturn instantiates a userInterface object.
 * <p>
 * This class validates the name and accID using the infoPacket of
 * userInterface's Client object. Either the userInterface is displayed
 * otherwise a dialog box giving an error is displayed.
 */
public class Login {
	Frame frame;
	Frame regFrame;
	userInterface ui;
	userInterface2 ui2;
	Reval rv;
	JTextField nameField;
	JTextField accIDField;
	JTextField serverField;
	regInterface ri;
	JLabel nameLabel;
	JLabel accIDLabel;
	JLabel serverLabel;
	JLabel jlabel4;

	JPanel panel1;
	JPanel panel2;
	JButton ok;
	JButton cancel;
	JButton reg;
	JButton rv1;
	JButton back, fill;

	JLabel projLabel;
	JLabel projLabel0;
	JLabel projLabel1;
	JLabel projLabel2;
	JLabel projLabel3;
	JLabel projLabel4;
	JLabel projLabel5;

	Login() {
		frame = new Frame("Login Screen...");
		frame.setBounds(100, 200, 530, 250);
		frame.setResizable(false);
		frame.setBackground(new Color(255, 234, 255));

		nameField = new JTextField();
		nameField.setBounds(new Rectangle(127, 69, 140, 20));

		accIDField = new JTextField();
		accIDField.setBounds(new Rectangle(127, 99, 140, 20));

		serverField = new JTextField();
		serverField.setBounds(new Rectangle(127, 159, 140, 20));

		nameLabel = new JLabel();
		nameLabel.setBounds(new Rectangle(77, 69, 50, 20));
		nameLabel.setText("Name");

		accIDLabel = new JLabel();
		accIDLabel.setBounds(new Rectangle(40, 99, 80, 20));
		accIDLabel.setText("AccessionID");

		panel1 = new JPanel();
		panel1.setBounds(new Rectangle(27, 49, 270, 90));
		panel1.setBorder(new EtchedBorder());

		serverLabel = new JLabel();
		serverLabel.setBounds(new Rectangle(77, 159, 50, 20));
		serverLabel.setText("Server");

		projLabel = new JLabel();
		projLabel.setBounds(new Rectangle(310, 45, 250, 20));
		projLabel.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel.setText("If UnRegistered ");

		projLabel0 = new JLabel();
		projLabel0.setBounds(new Rectangle(310, 65, 250, 20));
		projLabel0.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel0.setText(" PLease Click on");

		projLabel1 = new JLabel();
		projLabel1.setBounds(new Rectangle(310, 85, 250, 20));
		projLabel1.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel1.setText("Registration Button");

		projLabel3 = new JLabel();
		projLabel3.setBounds(new Rectangle(310, 125, 250, 20));
		projLabel3.setFont(new java.awt.Font("TimesNewRoman", Font.BOLD, 14));
		projLabel3.setText("Examination Date & Time:");

		projLabel4 = new JLabel();
		projLabel4.setBounds(new Rectangle(310, 145, 250, 20));
		projLabel4.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel4.setText("18th October 2001,at 09:30 a.m.");

		projLabel5 = new JLabel();
		projLabel5.setBounds(new Rectangle(360, 165, 250, 20));
		projLabel5.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 14));
		projLabel5.setText("New User");

		projLabel2 = new JLabel();
		projLabel2.setBounds(new Rectangle(360, 165, 90, 20));
		projLabel2.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
		projLabel2.setText("_________________");

		panel2 = new JPanel();
		panel2.setBounds(new Rectangle(27, 149, 270, 40));
		panel2.setBorder(new EtchedBorder());

		reg = new JButton();
		reg.setBounds(new Rectangle(310, 105, 123, 20));
		reg.setText("Registration");
		reg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reg.setEnabled(false);
				frame.setVisible(false);

				ri = new regInterface(nameField.getText().trim(), accIDField.getText().trim());
			}
		});

		ok = new JButton();
		ok.setBounds(new Rectangle(27, 200, 80, 30));
		ok.setText("MCQ");
		ok.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ok.setEnabled(false);
				frame.setVisible(false);
				Student student = new Student();
				student.name = (String) nameField.getText().trim();
				student.accID = (String) accIDField.getText().trim();
				ui = new userInterface(nameField.getText().trim(), accIDField.getText().trim(),
						serverField.getText().trim());
				if (isValidStudent(student, ui.client.infopacket.studentarr.vec)) {
					// ui.userInterfaceFrame.show();
					ui.userInterfaceFrame.setVisible(true);
					ui.userInterfaceFrame.addWindowListener(new WindowAdapter() {
						public void windowClosing(WindowEvent e) {
							System.exit(0);
						}
					});
				} else {
					ui.userInterfaceFrame.setVisible(false);
					Dialog unknownUser = new Dialog(frame);
					unknownUser.setTitle("Access Denied");
					unknownUser.add(new JLabel("UnKnown User"), "North");
					JButton okDialog = new JButton("Ok");
					okDialog.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							frame.setVisible(false);
							Login li = new Login();// System.exit(0);
						}
					});
					unknownUser.add(okDialog, "South");
					unknownUser.setBounds(100, 100, 150, 70);
					unknownUser.show();
					ui.client.disconnect();
				}
			}
		});

		cancel = new JButton();
		cancel.setBounds(new Rectangle(413, 200, 80, 30));
		cancel.setText("Cancel");
		cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		back = new JButton();
		back.setBounds(new Rectangle(195, 200, 80, 30));
		back.setText("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				back.setEnabled(false);
				frame.setVisible(false);
				OnlineExam oe = new OnlineExam();
			}
		});

		fill = new JButton();
		fill.setBounds(new Rectangle(110, 200, 80, 30));
		fill.setText("FILL");
		fill.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fill.setEnabled(false);
				frame.setVisible(false);
				Student student = new Student();
				student.name = (String) nameField.getText().trim();
				student.accID = (String) accIDField.getText().trim();
				ui2 = new userInterface2(nameField.getText().trim(), accIDField.getText().trim(),
						serverField.getText().trim());
				if (isValidStudent(student, ui2.client.infopacket.studentarr.vec)) {
					//ui2.userInterfaceFrame.show();
					ui2.userInterfaceFrame.setVisible(true);
					ui2.userInterfaceFrame.addWindowListener(new WindowAdapter() {
						public void windowClosing(WindowEvent e) {
							System.exit(0);
						}
					});
				} else {
					ui2.userInterfaceFrame.setVisible(false);
					Dialog unknownUser = new Dialog(frame);
					unknownUser.setTitle("Access Denied");
					unknownUser.add(new JLabel("UnKnown User"), "North");
					JButton okDialog = new JButton("Ok");
					okDialog.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							frame.setVisible(false);
							Login li = new Login();// System.exit(0);
						}
					});
					unknownUser.add(okDialog, "South");
					unknownUser.setBounds(100, 100, 150, 70);
					//unknownUser.show();
					unknownUser.setVisible(true);
					ui2.client.disconnect();
				}
			}
		});
		rv1 = new JButton();
		rv1.setBounds(new Rectangle(285, 200, 123, 30));
		rv1.setText("Revaluation");
		rv1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rv1.setEnabled(false);
				frame.setVisible(false);

				rv = new Reval(nameField.getText().trim(), accIDField.getText().trim());
			}
		});

		frame.setLayout(null);
		frame.add(nameField);
		frame.add(accIDField);
		frame.add(serverField);
		frame.add(nameLabel);
		frame.add(accIDLabel);

		frame.add(projLabel);
		frame.add(projLabel0);
		frame.add(projLabel1);
		frame.add(projLabel2);
		frame.add(projLabel3);
		frame.add(projLabel4);
		frame.add(projLabel5);
		frame.add(fill);
		frame.add(rv1);
		frame.add(panel1);
		frame.add(serverLabel);
		frame.add(panel2);
		frame.add(reg);
		frame.add(ok);
		frame.add(cancel);
		frame.add(back);
		//frame.show();
		frame.setVisible(true);
		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}

	boolean /* private */ isValidStudent(Student student, Vector vec) {
		boolean foundStud = false;
		int counter = 0;
		while ((counter < vec.size()) && (foundStud == false)) {
			if (((Student) (vec.elementAt(counter))).name.compareTo(student.name) == 0)
				if (((Student) (vec.elementAt(counter))).accID.compareTo(student.accID) == 0)
					foundStud = true;
			counter++;
		}
		return foundStud;
	}
}