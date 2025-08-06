import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

public class ResultDialogInterface {

	ResultDialogInterface(long b, Client client) {
		JLabel heading7 = new JLabel(client.studentname);
		heading7.setBounds(new Rectangle(40, 35, 100, 21));
		heading7.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		JLabel heading8 = new JLabel(client.accID);
		heading8.setBounds(new Rectangle(40, 55, 100, 21));
		heading8.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		//int correctAnswers = 0;
		//int incorrectAnswers = 0;

		JPanel panel1 = new JPanel();
		panel1.setBounds(new Rectangle(35, 100, 400, 300));
		panel1.setBorder(new EtchedBorder());

		Frame frame = new Frame("RESULT...");
		frame.setBounds(100, 100, 470, 460);
		frame.setResizable(false);
		frame.setBackground(new Color(255, 204, 255));

		JButton cancel = new JButton();
		cancel.setBounds(new Rectangle(200, 415, 80, 30));
		cancel.setFont(new java.awt.Font("TimesNewRoman", Font.BOLD + Font.ITALIC, 12));
		cancel.setToolTipText("Thanks for visiting.");
		cancel.setText("OK");

		cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});

		long ans[] = new long[16];
		int g = 0;
		if (b == 0)
			for (int t = 0; t < 16; t++)
				ans[t] = 0;
		else {
			while (b != 0) {
				ans[g++] = (long) b % 10;
				b = (long) b / 10;
			}
		}

		panel1.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 22));
		panel1.setLayout(new GridLayout(17, 3));

		JLabel heading1 = new JLabel("Question No.");
		heading1.setBounds(new Rectangle(13, 15, 433, 21));
		heading1.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		JLabel heading2 = new JLabel("Selected Answer");
		heading2.setBounds(new Rectangle(13, 15, 453, 21));
		heading2.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		JLabel heading3 = new JLabel("Correct Answer");
		heading3.setBounds(new Rectangle(13, 15, 473, 21));
		heading3.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		panel1.add(heading1);
		panel1.add(heading2);
		panel1.add(heading3);

		for (int i = 0; i < 16; i++) {
			JLabel heading4 = new JLabel();
			heading4.setBounds(new Rectangle(13, 15, 433, 21));
			heading4.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));
			heading4.setText("           " + (i + 1));
			panel1.add(heading4);
			JLabel heading5 = new JLabel();
			heading5.setBounds(new Rectangle(13, 15, 433, 21));
			heading5.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));
			heading5.setText("           " + ans[ans.length - i - 1]);
			panel1.add(heading5);
			JLabel heading6 = new JLabel();
			heading6.setBounds(new Rectangle(13, 15, 433, 21));
			heading6.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));
			heading6.setText("           " + (((Question) client.infopacket.questionarr.vec.elementAt(i)).answer));
			panel1.add(heading6);
		}
		JLabel heading9 = new JLabel("Have a nice day...");
		heading9.setBounds(new Rectangle(40, 75, 300, 21));
		heading9.setFont(new java.awt.Font("SansSerif", Font.BOLD + Font.ITALIC, 15));

		/*
		 * JLabel navigationPanel=new JLabel(); //navigationPanel.setBorder(new
		 * EtchedBorder()); navigationPanel.setBounds(new Rectangle(580,35,50,50));
		 * ImageIcon left=new ImageIcon("images/E_spin.gif"); JLabel previous=new
		 * JLabel(left); previous.setToolTipText("Hi Friend!...");
		 * navigationPanel.add(previous); navigationPanel.add(Box.createVerticalBox());
		 * frame.add(navigationPanel);
		 */

		frame.setLayout(null);
		frame.add(panel1);
		frame.add(heading7);
		frame.add(heading8);
		frame.add(heading9);

		frame.add(cancel, "South");

		//frame.show();
		frame.setVisible(true);

		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}
}
