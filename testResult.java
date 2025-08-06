//testResult.java
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * This class displays a dialog box indicating the marks the user has scored.
 */
public class testResult {
	/**
	 * Creates a testResult object based on parameters.
	 * 
	 * @param parent the parent frame of the dialog box.
	 * @param name   name of the student.
	 * @param marks  marks this student has scored.
	 */
	public testResult(JFrame parent, String name, int marks) {
		Dialog testResultDialog = new Dialog(parent);
		JLabel result = new JLabel("Your score is:" + marks);
		JButton ok = new JButton("Ok");

		testResultDialog.setBounds(240, 200, 330, 110);
		testResultDialog.setResizable(false);
		testResultDialog.setModal(true);
		testResultDialog.add(new JLabel(name), "North");
		testResultDialog.add(result, "Center");
		testResultDialog.add(ok, "South");
		ok.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		testResultDialog.show();
		testResultDialog.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}
}