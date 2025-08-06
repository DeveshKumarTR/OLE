//serverInterface
import java.awt.Color;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

/**
 * This class presents test administration interface frame where the
 * administrator specifies the test details.These details are packaged in a
 * testDetails object and a Server object is instantiated with it.
 */
public class serverInterface {
	Frame frame;
	Frame topic;
	JLabel enterLabel;
	JLabel heading1;
	JLabel heading2;
	JLabel duration;
	JLabel dbSource;
	JLabel tableStudents;
	JLabel tableQuestions;
	JLabel fileLabel;
	JLabel formulaLabel;
	JLabel scoreLabel;
	JLabel correctLabel;
	JLabel incorrectLabel;
	JLabel topic1;
	JLabel topic2;
	JLabel topic3;
	JLabel topic4;
	JLabel topic5;
	JLabel topic6;
	JLabel topic7;
	JButton but;
	JButton back;
	// JLabel incorrectLabel;
	JTextField h1f;
	JTextField h2f;
	JTextField df;
	JTextField dbsf;
	JTextField tqf;
	JTextField tsf;
	JTextField ff;
	JTextField rwf;
	JTextField wwf;

	JButton done;
	JPanel panel1;

	serverInterface() {
		frame = new Frame("ADMIN's DATA ACCESS PERMISSION...");
		topic = new Frame("TOPIC TO BE SELECTED FOR EXAM...");
		frame.setBounds(100, 10, 455, 385);
		frame.setResizable(false);
		topic.setBounds(10, 10, 450, 200);
		topic.setResizable(true);
		frame.setBackground(new Color(255, 204, 204));
		enterLabel = new JLabel();
		enterLabel.setBounds(new Rectangle(17, 29, 180, 20));
		enterLabel.setText("Please enter the exam details:");
		topic1 = new JLabel();
		topic.setBackground(new Color(200, 255, 255));
		topic1.setBounds(new Rectangle(17, 29, 350, 20));
		topic1.setText("For the Administrator to select the Topic for the Exam");
		JTextArea textarea = new JTextArea();
		textarea.setBackground(new Color(205, 205, 205));
		topic2 = new JLabel();
		topic2.setBounds(new Rectangle(17, 49, 140, 20));
		// topic2.setBackground(new Color(17, 79,140,20));
		topic2.setText("C#                  java");

		topic4 = new JLabel();
		topic4.setBounds(new Rectangle(17, 69, 150, 20));
		topic4.setText("oracle           .NET ");

		topic6 = new JLabel();
		topic6.setBounds(new Rectangle(17, 99, 150, 20));
		topic6.setText("     C                    C++");

		but = new JButton("PROCEED FOR ADMINISTRATOR DETAILS...");
		// but.setBounds(new Rectangle(300,50,80,30));
		topic.add(topic1);
		topic.add(topic2);

		topic.add(topic4);

		topic.add(topic6);

		topic.add(but, "South");
		but.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				topic.setVisible(false);
				frame.show();
			}
		});
		topic.show();
		topic.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

		heading1 = new JLabel();
		heading1.setBounds(new Rectangle(17, 59, 150, 20));
		heading1.setText("Heading 1: Institute Name");

		heading2 = new JLabel();
		heading2.setBounds(new Rectangle(17, 89, 140, 20));
		heading2.setText("Heading 2: Exam Name");

		duration = new JLabel();
		duration.setBounds(new Rectangle(17, 119, 150, 20));
		duration.setText("Exam Duration(in mins)");

		dbSource = new JLabel();
		dbSource.setBounds(new Rectangle(17, 149, 150, 20));
		dbSource.setText("Data Source");

		tableQuestions = new JLabel();
		tableQuestions.setBounds(new Rectangle(17, 179, 150, 20));
		tableQuestions.setText("Table Name(Questions)");

		tableStudents = new JLabel();
		tableStudents.setBounds(new Rectangle(17, 209, 150, 20));
		tableStudents.setText("Table Name(Students)");

		fileLabel = new JLabel();
		fileLabel.setBounds(new Rectangle(17, 239, 150, 20));
		fileLabel.setText("File to hold result");

		ff = new JTextField();
		ff.setBounds(new Rectangle(177, 239, 190, 20));

		formulaLabel = new JLabel();
		formulaLabel.setBounds(new Rectangle(17, 269, 150, 20));
		formulaLabel.setText("Score Calculation Formula");

		scoreLabel = new JLabel();
		scoreLabel.setBounds(new Rectangle(17, 290, 50, 20));
		scoreLabel.setText("Score=");

		rwf = new JTextField();
		rwf.setBounds(new Rectangle(70, 290, 20, 20));

		correctLabel = new JLabel();
		correctLabel.setBounds(new Rectangle(100, 290, 130, 20));
		correctLabel.setText("X Correct Answers--");

		wwf = new JTextField();
		wwf.setBounds(new Rectangle(230, 290, 20, 20));

		incorrectLabel = new JLabel();
		incorrectLabel.setBounds(new Rectangle(260, 290, 130, 20));
		incorrectLabel.setText("X InCorrect Answers--");

		h1f = new JTextField();
		h1f.setBounds(new Rectangle(177, 59, 250, 20));

		h2f = new JTextField();
		h2f.setBounds(new Rectangle(177, 89, 250, 20));

		df = new JTextField();
		df.setBounds(new Rectangle(177, 119, 60, 20));

		dbsf = new JTextField();
		dbsf.setBounds(new Rectangle(177, 149, 190, 20));

		tqf = new JTextField();
		tqf.setBounds(new Rectangle(177, 179, 190, 20));

		tsf = new JTextField();
		tsf.setBounds(new Rectangle(177, 209, 190, 20));

		done = new JButton();
		done.setBounds(new Rectangle(172, 345, 100, 30));
		done.setText("Done");
		done.addActionListener(new ActionListener() {
			@SuppressWarnings("static-access")
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);

				testDetails testdetails = new testDetails();
				testdetails.heading1 = h1f.getText();
				testdetails.heading2 = h2f.getText();
				testdetails.duration = Integer.parseInt(df.getText());
				testdetails.dataSource = dbsf.getText();
				testdetails.tableQuestions = tqf.getText();
				testdetails.tableStudents = tsf.getText();
				testdetails.fileName = ff.getText();
				testdetails.rightWeight = Integer.parseInt(rwf.getText());
				testdetails.wrongWeight = Integer.parseInt(wwf.getText());

				System.out.println(testdetails.heading1);
				System.out.println(testdetails.heading2);
				System.out.println(testdetails.duration);
				System.out.println(testdetails.dataSource);
				System.out.println(testdetails.tableQuestions);
				System.out.println(testdetails.tableStudents);
				System.out.println(testdetails.fileName);
				System.out.println(testdetails.rightWeight);
				System.out.println(testdetails.wrongWeight);

				Server server = new Server(testdetails);
			}
		});
		panel1 = new JPanel();
		panel1.setBounds(new Rectangle(11, 49, 430, 275));
		panel1.setBorder(new EtchedBorder());

		frame.setLayout(null);
		frame.add(enterLabel);
		frame.add(heading1);
		frame.add(heading2);
		frame.add(duration);
		frame.add(dbSource);
		frame.add(tableQuestions);
		frame.add(tableStudents);
		frame.add(fileLabel);
		frame.add(formulaLabel);
		frame.add(scoreLabel);
		frame.add(correctLabel);
		frame.add(incorrectLabel);
		frame.add(h1f);
		frame.add(h2f);
		frame.add(df);
		frame.add(dbsf);
		frame.add(tqf);
		frame.add(tsf);
		frame.add(ff);
		frame.add(rwf);
		frame.add(wwf);
		frame.add(done);
		frame.add(panel1);
		topic.add(topic1);
		topic.add(topic2);

		topic.add(topic4);

		topic.add(topic6);

		//topic.show();
		topic.setVisible(true);
		topic.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

	}
}