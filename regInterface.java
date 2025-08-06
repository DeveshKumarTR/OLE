
//regInterface.java

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class regInterface {
	Frame frame;
	JTextField nameField;
	JTextField accIDField;
	JLabel nameLabel;
	JLabel accIDLabel;
	JLabel projLabel2;
	JPanel panel1;
	JButton ok;
	JButton cancel;
	JButton back;
	PreparedStatement ps;
	Studentarr studentarr;
	Login li;
	// JDBC driver name and database URL
	// JDBC driver name and database URL
	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String DB_URL = "jdbc:mysql://192.168.1.16:3306/students";

	// Database credentials
	static final String USER = "sqluser1";
	static final String PASS = "sqlpass1";

	regInterface(String name, String accID) {
		try {
			// Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
			Class.forName(JDBC_DRIVER);
		} catch (ClassNotFoundException e) {
			System.out.println(" Error: Unable to load jdbc-odbc driver " + e.toString());
		}
		try {
			// String url="jdbc:odbc:Devesh";
			Connection con;
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			ps = con.prepareStatement("insert into student values(?,?)");

			frame = new Frame("Registration Screen...");
			frame.setBounds(100, 200, 400, 200);
			frame.setResizable(false);
			frame.setBackground(new Color(200, 0, 200));

			nameField = new JTextField();
			nameField.setBounds(new Rectangle(170, 69, 140, 20));

			accIDField = new JTextField();
			accIDField.setBounds(new Rectangle(170, 99, 140, 20));

			nameLabel = new JLabel();
			nameLabel.setBounds(new Rectangle(120, 69, 50, 20));
			nameLabel.setText("Name");

			accIDLabel = new JLabel();
			accIDLabel.setBounds(new Rectangle(83, 99, 80, 20));
			accIDLabel.setText("eMail-ID @...");

			projLabel2 = new JLabel();
			projLabel2.setBounds(new Rectangle(83, 99, 60, 20));
			projLabel2.setFont(new java.awt.Font("SansSerif", Font.BOLD, 14));
			projLabel2.setText("_____________");

			panel1 = new JPanel();
			panel1.setBounds(new Rectangle(70, 49, 270, 90));
			panel1.setBorder(new EtchedBorder());

			ok = new JButton();
			ok.setBounds(new Rectangle(70, 150, 80, 30));
			ok.setText("OK");
			ok.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					//Vector vec = new Vector(30, 10);
					new Vector<Object>(30, 10);
					ok.setEnabled(false);
					frame.setVisible(false);
					Student student = new Student();
					student.name = (String) nameField.getText().trim();
					student.accID = (String) accIDField.getText().trim();
					System.out.println("Ur Data is sent to the SERVER");
					//Statement stmt=con.createStatement();
					try {

						/**
						 * Pass the name and email to the database...
						 */
						ps.setString(1, student.name);
						/* String ID= */ps.setString(2, student.accID);
						// ResultSet rs=stmt.executeQuery(" SELECT * FROM Devesh");
						/*
						 * while(rs.next()) { student.accID=rs.getString(2).trim();
						 * if(ID.compareTo(student.accID)==0) if(!rs.next())
						 */
						ps.executeUpdate();
						// }

					} catch (SQLException te) {
						System.out
						.println(" Error:  your query not working Unable to execute SQL query" + te.toString());
					}
					li = new Login();
					// Pass the name and email to the database...
				}
			});
		} catch (SQLException te) {
			System.out.println(" Error:  your query not working Unable to execute SQL query" + te.toString());
		}
		cancel = new JButton();
		cancel.setBounds(new Rectangle(165, 150, 80, 30));
		cancel.setText("Cancel");
		cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		back = new JButton();
		back.setBounds(new Rectangle(260, 150, 80, 30));
		back.setText("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				back.setEnabled(false);
				frame.setVisible(false);
				li = new Login();
			}
		});
		frame.setLayout(null);
		frame.add(nameField);
		frame.add(accIDField);
		frame.add(nameLabel);
		frame.add(accIDLabel);
		frame.add(projLabel2);
		frame.add(panel1);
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
}