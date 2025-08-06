import java.applet.Applet;
import java.applet.AudioClip;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

@SuppressWarnings("serial")
public class DisplayResults extends JDialog implements ActionListener// , WindowListener
{
	Object rowData[][];
	JLabel result;
	JButton review;
	AudioClip clip;
	JScrollPane scrollpane;
	JTable table;
	JPanel panel;
	Object columnHeadings[] = { "Question No.", "Selected Answer", "Correct Answer" };

	public DisplayResults() {
		result = new JLabel();
		review = new JButton("Done");
		rowData = new Object[10][columnHeadings.length];
		for (int i = 0; i < columnHeadings.length; i++) {
			for (int j = 0; j < 10; j++)
				rowData[j][i] = "";

		}
		int k = calculateResult();
		table = new JTable(rowData, columnHeadings);
		table.setFont(new Font("Arial", 0, 14));
		table.setBackground(new Color(255, 255, 204));
		table.setEnabled(false);
		scrollpane = new JScrollPane(table);
		review.setToolTipText("All Correct responses");
		review.addActionListener(this);
		Container container = getContentPane();
		container.setLayout(new BorderLayout());
		container.add("Center", scrollpane);
		container.add("North", result);
		container.add("South", review);
		String s = "resources/pass.wav";
		clip = Applet.newAudioClip(getClass().getResource(s));
		clip.play();
		setTitle("DisplayResults...");
		setSize(400, 300);
		setModal(true);
		setVisible(true);
	}

	public void actionPerformed(ActionEvent actionevent) {
		dispose();
	}

	public int calculateResult() {
		int i = 0;
		float f = 0.0F;
		int j = 0;
		//Object obj = null;
		for (int k = 0; k < rowData.length; k++) {
			String s = ((String) rowData[k][1]).trim();
			String s1 = ((String) rowData[k][2]).trim();
			if (s.compareTo(s1) == 0)
				i++;
		}

		f = ((float) i / (float) rowData.length) * 100F;
		j = (int) f;
		if ((double) f < 70D)
			result.setText("Your Score is : " + String.valueOf(j) + "%, Better LUCK Next Time");
		else
			result.setText("Your Score is : " + String.valueOf(j) + "%, C O N G R A T U L A T I O N S");
		result.setHorizontalTextPosition(0);
		result.setFont(new Font("Arial", 1, 16));
		return j;
	}
}