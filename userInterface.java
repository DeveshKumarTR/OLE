
import java.applet.Applet;
import java.applet.AudioClip;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JApplet;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

/**
 * This class presents a frame for user interface where the questions are
 * displayed and the user enters his choices.This inturn instant- iates a Client
 * object which is responsible for establishing the c- onnection.The client
 * infoPacket is used to retrieve to Question - objects to be displayed on the
 * screen.
 */
@SuppressWarnings("serial")
public class userInterface extends JComponent implements Runnable {
	JFrame userInterfaceFrame;
	JFrame topicFrame;
	boolean sentResults = false;
	Thread timer;
	SimpleDateFormat df = new SimpleDateFormat("HH:mm:ss");
	GregorianCalendar cal = new GregorianCalendar();
	Date dat = null;
	Date startTime;
	Date stopTime;
	Client client;
	int totalQuestions;
	int currentAnswer = 0;
	int currentQuestion = 1;
	int correctAnswers = 0;
	int incorrectAnswers = 0;
	int[] answerArray;
	JCheckBox ch1, ch2, ch3, ch4;
	JLabel heading1;
	JLabel heading2;
	JLabel qLabel;
	JScrollPane questionScrollPane;
	JTextArea questionArea;
	JPanel choicePanel;
	JPanel jpanel;
	JButton next, previous, submit;
	JLabel timeLabel;
	AudioClip clip;
	JProgressBar progressBar;
	public JTextArea textArea = new JTextArea();
	Timer activityMonitor;
	SimulatedActivity activity;

	userInterface(String name, String accID, String host) {
		client = new Client(name, accID, host);
		userInterfaceFrame = new JFrame();
		topicFrame = new JFrame();
		userInterfaceFrame.getContentPane().setFont(new java.awt.Font("Dialog", 0, 12));
		userInterfaceFrame.setTitle("MULTIPLE CHOICE QUESTION");
		topicFrame.setResizable(true);
		userInterfaceFrame.setSize(200, 470);
		userInterfaceFrame.setResizable(true);
		userInterfaceFrame.getContentPane().setBounds(200, 200, 550, 1000);
		userInterfaceFrame.setSize(600, 500);

		ch1 = new JCheckBox();
		ch1.setBounds(new Rectangle(24, 184, 420, 24));

		ch2 = new JCheckBox();
		ch2.setBounds(new Rectangle(24, 211, 420, 24));

		ch3 = new JCheckBox();
		ch3.setBounds(new Rectangle(24, 238, 420, 24));

		ch4 = new JCheckBox();
		ch4.setBounds(new Rectangle(24, 265, 420, 24));

		choicePanel = new JPanel();
		choicePanel.setBounds(new Rectangle(12, 170, 575, 128));
		choicePanel.setBorder(new TitledBorder("Choices"));

		heading1 = new JLabel();
		heading1.setBounds(new Rectangle(13, 15, 433, 21));
		heading1.setFont(new java.awt.Font("Dialog", 1, 13));

		heading2 = new JLabel();
		heading2.setBounds(new Rectangle(13, 30, 423, 21));
		heading2.setFont(new java.awt.Font("Dialog", 1, 12));

		qLabel = new JLabel();
		qLabel.setBounds(new Rectangle(14, 52, 150, 21));

		questionScrollPane = new JScrollPane();
		questionScrollPane.setBounds(new Rectangle(14, 72, 575, 92));
		questionScrollPane.setOpaque(true);

		questionArea = new JTextArea(600, 700);
		questionArea.setBackground(new Color(255, 255, 204));
		questionArea.setEditable(false);
		questionArea.setSize(900, 400);
		questionArea.setBounds(new Rectangle(120, 300, 600, 300));
		questionArea.setLineWrap(true);
		questionArea.setSize(400, 500);
		questionScrollPane.getViewport().setView(questionArea);
		JPanel navigationPanel = new JPanel(false);
		navigationPanel.setBorder(new EtchedBorder());
		navigationPanel.setBounds(new Rectangle(14, 303, 210, 140));

		ImageIcon left = new ImageIcon("images/duke1.gif");
		ImageIcon leftDown = new ImageIcon("images/Bijay.gif");
		ImageIcon leftRollover = new ImageIcon("images/Left.gif");

		ImageIcon right = new ImageIcon("images/E_spin.gif");
		ImageIcon rightDown = new ImageIcon("images/globe.gif");
		ImageIcon rightRollover = new ImageIcon("images/Right.gif");

		previous = new JButton(left);
		previous.setPressedIcon(leftDown);
		previous.setRolloverIcon(leftRollover);

		previous.setRolloverEnabled(true);
		previous.setToolTipText("Previous Question");
		navigationPanel.add(previous);
		previous.setText("previous");

		next = new JButton(right);
		next.setPressedIcon(rightDown);
		next.setRolloverIcon(rightRollover);

		next.setRolloverEnabled(true);
		next.setText("     next");
		next.setToolTipText("Next Question");
		navigationPanel.add(next);
		navigationPanel.add(Box.createVerticalBox());

		timeLabel = new JLabel();
		timeLabel.setBounds(new Rectangle(535, 303, 50, 26));
		JPanel panel = new JPanel();
		progressBar = new JProgressBar();
		progressBar.setBounds(new Rectangle(230, 330, 360, 20));
		progressBar.setStringPainted(true);
		panel.add(progressBar);

		submit = new JButton();
		submit.setToolTipText("Submit answers & end session");
		submit.setBounds(new Rectangle(500, 360, 81, 52));
		submit.setText("Submit");

		userInterfaceFrame.getContentPane().setLayout(null);
		userInterfaceFrame.getContentPane().add(ch1);
		userInterfaceFrame.getContentPane().add(ch2);
		userInterfaceFrame.getContentPane().add(ch3);
		userInterfaceFrame.getContentPane().add(ch4);
		userInterfaceFrame.getContentPane().add(choicePanel);
		userInterfaceFrame.getContentPane().add(heading1);
		userInterfaceFrame.getContentPane().add(heading2);
		userInterfaceFrame.getContentPane().add(qLabel);
		userInterfaceFrame.getContentPane().add(questionScrollPane);
		userInterfaceFrame.getContentPane().add(navigationPanel);
		userInterfaceFrame.getContentPane().add(timeLabel);
		userInterfaceFrame.getContentPane().add(submit);
		userInterfaceFrame.getContentPane().add(panel);
		userInterfaceFrame.getContentPane().add(progressBar);
		// userInterfaceFrame.show();
		userInterfaceFrame.setVisible(true);

		client.connect();
		try {
			client.getInfo();
		} catch (Exception p) {
			System.out.println("in get inf");
		}
		int minutes = client.infopacket.minutes;
		heading1.setText(client.infopacket.heading1);
		heading2.setText(client.infopacket.heading2);
		totalQuestions = client.infopacket.questionarr.vec.size();
		qLabel.setText("Question 1 of" + totalQuestions);
		answerArray = new int[totalQuestions];
		for (int i = 0; i < totalQuestions; i++)
			answerArray[i] = 0;
		questionArea.setText(((Question) client.infopacket.questionarr.vec.firstElement()).question);
		ch1.setText("1." + ((Question) client.infopacket.questionarr.vec.firstElement()).choice1);
		ch2.setText("2." + ((Question) client.infopacket.questionarr.vec.firstElement()).choice2);
		ch3.setText("3." + ((Question) client.infopacket.questionarr.vec.firstElement()).choice3);
		ch4.setText("4." + ((Question) client.infopacket.questionarr.vec.firstElement()).choice4);
		previous.setEnabled(false);
		startTime = new Date();
		stopTime = startTime;
		stopTime.setMinutes(startTime.getMinutes() + minutes);
		timeLabel.setToolTipText("Test ends at" + df.format(stopTime));
		this.start();

		activityMonitor = new Timer(100, new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				int current = activity.getCurrent();
				// show progress
				textArea.append(current + "\n");
				progressBar.setValue(current);

				// check if task is completed
				if (current == activity.getTarget()) {
					activityMonitor.stop();
				}
			}
		});

		progressBar.setMaximum(600 * minutes);
		activity = new SimulatedActivity(600 * minutes);

		activity.start();

		activityMonitor.start();

		next.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentQuestion++;
				qLabel.setText("Question " + currentQuestion + "of" + totalQuestions);
				questionArea.setText("\n\n\n\n\n");
				questionArea.setText(
						((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).question);
				ch1.setText(
						"1." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice1);
				ch2.setText(
						"2." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice2);
				ch3.setText(
						"3." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice3);
				ch4.setText(
						"4." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice4);
				ch1.setSelected(false);
				ch2.setSelected(false);
				ch3.setSelected(false);
				ch4.setSelected(false);
				switch (answerArray[currentQuestion - 1]) {
				case (1):
					ch1.setSelected(true);
					break;
				case (2):
					ch2.setSelected(true);
					break;
				case (3):
					ch3.setSelected(true);
					break;
				case (4):
					ch4.setSelected(true);
					break;
				}
				if (currentQuestion == totalQuestions)
					next.setEnabled(false);
				previous.setEnabled(true);
				String s = "sound/Nextlink.wav";
				clip = Applet.newAudioClip(getClass().getResource(s));
				clip.play();
			}
		});
		previous.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentQuestion--;
				qLabel.setText("Question " + currentQuestion + "of" + totalQuestions);
				questionArea.setText("\n\n\n\n\n");
				questionArea.setText(
						((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).question);
				ch1.setText(
						"1." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice1);
				ch2.setText(
						"2." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice2);
				ch3.setText(
						"3." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice3);
				ch4.setText(
						"4." + ((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).choice4);
				ch1.setSelected(false);
				ch2.setSelected(false);
				ch3.setSelected(false);
				ch4.setSelected(false);
				switch (answerArray[currentQuestion - 1]) {
				case (1):
					ch1.setSelected(true);
					break;
				case (2):
					ch2.setSelected(true);
					break;
				case (3):
					ch3.setSelected(true);
					break;
				case (4):
					ch4.setSelected(true);
					break;
				}
				if (currentQuestion == 1)
					previous.setEnabled(false);
				next.setEnabled(true);
				String t = "sound/prelink.wav";
				clip = JApplet.newAudioClip(getClass().getResource(t));
				clip.play();

			}
		});

		submit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sentResults = true;
				submit.setEnabled(false);
				next.setEnabled(false);
				previous.setEnabled(false);
				ch1.setEnabled(false);
				ch2.setEnabled(false);
				ch3.setEnabled(false);
				ch4.setEnabled(false);
				for (int i = 0; i < totalQuestions; i++) {
					if (answerArray[i] != 0) {
						if (answerArray[i] == (((Question) client.infopacket.questionarr.vec.elementAt(i)).answer))
							correctAnswers++;
						else
							incorrectAnswers++;
					}
				}
				oneResult oneresult = new oneResult(client.studentname, client.accID,
						client.infopacket.rf.getMarks(correctAnswers, incorrectAnswers));
				try {
					client.sendInfo(oneresult);

					client.sendInfo(oneresult);
				} catch (Exception k) {
				}
				client.disconnect();
				Dialog resultDialog = new Dialog(userInterfaceFrame);
				//System.exit(0);
				try {
					resultDialog.toFront();

				} catch (Exception p) {
				}
				resultDialog.setTitle("Result");
				resultDialog.add(new JLabel("" + client.studentname), "North");
				resultDialog.add(
						new JLabel("your score is" + client.infopacket.rf.getMarks(correctAnswers, incorrectAnswers)),
						"Center");
				JButton okDialog = new JButton("Ok");
				okDialog.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						userInterfaceFrame.setVisible(false);
						long m = 0;
						for (int i = 0; i < totalQuestions; i++) {
							m = m * 10 + answerArray[i];
						}
						//ResultDialogInterface dev = new ResultDialogInterface(m, client);
						System.out.println("userInterface");
						System.exit(0);
					}
				});
				resultDialog.add(okDialog, "South");
				resultDialog.setBounds(200, 300, 350, 125);
				//resultDialog.show();
				resultDialog.setVisible(true);
			}
		});
		ch1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ch2.setSelected(false);
				ch3.setSelected(false);
				ch4.setSelected(false);
				currentAnswer = 0;
				if (ch1.isSelected() == true)
					currentAnswer = 1;
				if (ch2.isSelected() == true)
					currentAnswer = 2;
				if (ch3.isSelected() == true)
					currentAnswer = 3;
				if (ch4.isSelected() == true)
					currentAnswer = 4;

				answerArray[currentQuestion - 1] = currentAnswer;
			}
		});
		ch2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ch1.setSelected(false);
				ch3.setSelected(false);
				ch4.setSelected(false);
				currentAnswer = 0;
				if (ch1.isSelected() == true)
					currentAnswer = 1;
				if (ch2.isSelected() == true)
					currentAnswer = 2;
				if (ch3.isSelected() == true)
					currentAnswer = 3;
				if (ch4.isSelected() == true)
					currentAnswer = 4;

				answerArray[currentQuestion - 1] = currentAnswer;
			}
		});
		ch3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ch2.setSelected(false);
				ch1.setSelected(false);
				ch4.setSelected(false);
				currentAnswer = 0;
				if (ch1.isSelected() == true)
					currentAnswer = 1;
				if (ch2.isSelected() == true)
					currentAnswer = 2;
				if (ch3.isSelected() == true)
					currentAnswer = 3;
				if (ch4.isSelected() == true)
					currentAnswer = 4;

				answerArray[currentQuestion - 1] = currentAnswer;
			}
		});
		ch4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ch2.setSelected(false);
				ch3.setSelected(false);
				ch1.setSelected(false);
				currentAnswer = 0;
				if (ch1.isSelected() == true)
					currentAnswer = 1;
				if (ch2.isSelected() == true)
					currentAnswer = 2;
				if (ch3.isSelected() == true)
					currentAnswer = 3;
				if (ch4.isSelected() == true)
					currentAnswer = 4;

				answerArray[currentQuestion - 1] = currentAnswer;
			}
		});
	}

	void start() {
		if (timer == null) {
			timer = new Thread(this);
			timer.start();
		}
	}

	void stop() {
		timer = null;
	}

	public void run() {
		while (timer != null) {
			try {
				Thread.sleep(100); // thread multiprogramed for 100 millisec.
			} catch (InterruptedException e) {
				
			}
			String today;
			dat = new Date();
			cal.setTime(dat);
			if (dat.before(stopTime)) {
				int s = (int) cal.get(Calendar.SECOND);
				int m = (int) cal.get(Calendar.MINUTE);
				int h = (int) cal.get(Calendar.HOUR_OF_DAY);
				today = df.format(dat);
				timeLabel.setText(today);
				dat = null;
			} else {
				if (sentResults == false) {
					submit.setEnabled(false);
					next.setEnabled(false);
					previous.setEnabled(false);
					ch1.setEnabled(false);
					ch2.setEnabled(false);
					ch3.setEnabled(false);
					ch4.setEnabled(false);
					for (int i = 0; i < totalQuestions; i++) {
						if (answerArray[i] != 0) {
							if (answerArray[i] == (((Question) client.infopacket.questionarr.vec.elementAt(i)).answer))
								correctAnswers++;
							else
								incorrectAnswers++;
						}
					}
					try {
						oneResult oneresult = new oneResult(client.studentname, client.accID,
								client.infopacket.rf.getMarks(correctAnswers, incorrectAnswers));
						client.sendInfo(oneresult);
						client.disconnect();
					} catch (Exception l) {
					}
					Dialog resultDialog = new Dialog(userInterfaceFrame);
					resultDialog.toFront();
					resultDialog.setTitle("Result");
					resultDialog.add(new JLabel("" + client.studentname), "North");
					resultDialog.add(
							new JLabel(
									"your score is" + client.infopacket.rf.getMarks(correctAnswers, incorrectAnswers)),
							"Center");
					JButton okDialog = new JButton("Ok");
					okDialog.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							userInterfaceFrame.setVisible(false);
							long m = 0;
							for (int i = 0; i < totalQuestions; i++) {
								m = m * 10 + answerArray[i];
							}
//	 							ResultDialogInterface dev= new ResultDialogInterface(m,client);	

						}
					});
					resultDialog.add(okDialog, "South");
					resultDialog.setBounds(200, 300, 350, 125);
					//resultDialog.show();
					resultDialog.setVisible(true);
				}
				timer.stop();
			}
		}
		timer = null;
		//userInterfaceFrame.show();
		userInterfaceFrame.setVisible(true);
	}
}
