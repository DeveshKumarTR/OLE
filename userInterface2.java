/*
 * This class is not used in the project. This was experimental
 */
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
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

/**
 * This class presents a frame for user interface where the questions are
 * displayed and the user enters his answer in text box.This inturn instantiates
 * a Client object which is responsible for establishing the connection.The
 * client infoPacket is used to retrieve to Question objects to be displayed on
 * the screen.
 */
@SuppressWarnings("serial")
public class userInterface2 extends JComponent implements Runnable {
	JFrame userInterfaceFrame;

	boolean sentResults = false;
	Thread timer1;
	SimpleDateFormat df = new SimpleDateFormat("HH:mm:ss");
	GregorianCalendar cal = new GregorianCalendar();
	Date dat = null;
	Date startTime;
	Date stopTime;
	Client client;
	int totalQuestions;
	String currentAnswer;

	int currentQuestion = 0;

	String answerArray[];
	String jaiho;
	StringBuffer sb;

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
	public JTextArea textArea1 = new JTextArea();

	JTextField t;

	Timer activityMonitor;
	SimulatedActivity activity;

	@SuppressWarnings("deprecation")
	userInterface2(String name, String accID, String host) {

		client = new Client(name, accID, host);
		userInterfaceFrame = new JFrame();

		userInterfaceFrame.getContentPane().setFont(new java.awt.Font("Dialog", 0, 12));
		userInterfaceFrame.setTitle("FILL IN THE BLANKS");

		// userInterfaceFrame.resize(200,470);
		userInterfaceFrame.setSize(200, 470);
		userInterfaceFrame.setResizable(true);

		userInterfaceFrame.getContentPane().setBounds(200, 200, 550, 600);
		// userInterfaceFrame.resize(600,500);
		userInterfaceFrame.setSize(600, 500);

		userInterfaceFrame.setBackground(new Color(255, 0, 0));

		choicePanel = new JPanel();
		choicePanel.setBounds(new Rectangle(12, 177, 575, 42));
		choicePanel.setBorder(new TitledBorder("Fill In the Blanks"));

		t = new JTextField();
		t.setBounds(new Rectangle(120, 190, 462, 20));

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
		// questionArea.resize(400,500);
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
		// previous.setLabel("previous");
		previous.setText("previous");

		next = new JButton(right);
		next.setPressedIcon(rightDown);
		next.setRolloverIcon(rightRollover);
		next.setRolloverEnabled(true);
		// next.setLabel(" next");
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
		// submit.setLabel("Submit");
		submit.setText("Submit");

		userInterfaceFrame.getContentPane().setLayout(null);
		userInterfaceFrame.getContentPane().add(t);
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
		/******************************************************************************/
		answerArray = new String[totalQuestions];
		jaiho = new String();
		jaiho = null;
		sb = new StringBuffer(1000);
		/////////////////////////////////////////////
		for (int i = 0; i < totalQuestions; i++)
			answerArray[i] = "";
		// INITIALISATION OF ANSWER ARRAY
		//////////////////////////////////////////////
		questionArea.setText(((Question) client.infopacket.questionarr.vec.firstElement()).question);

		previous.setEnabled(false);
		startTime = new Date();
		stopTime = startTime;
		stopTime.setMinutes(startTime.getMinutes() + minutes);

		// cal.set(Calendar.MINUTE, minutes).
		timeLabel.setToolTipText("Test ends at" + df.format(stopTime));
		this.start();

		activityMonitor = new Timer(100, new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				int current = activity.getCurrent();

				// show progress
				textArea1.append(current + "\n");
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
				answerArray[currentQuestion] = (String) t.getText();
				currentQuestion++;
				qLabel.setText("Question " + currentQuestion + "of" + totalQuestions);
				questionArea.setText("\n\n\n\n\n");
				questionArea
						.setText(((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion)).question);
				t.setText(answerArray[currentQuestion]);
				t.setEditable(true);
				if (currentQuestion == (totalQuestions - 1))
					next.setEnabled(false);
				previous.setEnabled(true);
				String s = "sound/Nextlink.wav";
				clip = Applet.newAudioClip(getClass().getResource(s));
				clip.play();

			}
		});

		previous.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				answerArray[currentQuestion] = (String) t.getText();
				currentQuestion--;
				qLabel.setText("Question " + currentQuestion + "of" + totalQuestions);
				questionArea.setText("\n\n\n\n\n");
				questionArea
						.setText(((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion)).question);
				t.setText(answerArray[currentQuestion]);
				t.setEditable(true);
				if (currentQuestion == 0)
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
				t.setEditable(false);
				try {
					try {
						for (int i = 0; i < totalQuestions; i++)
							sb.append(answerArray[i] + "#");
						jaiho = sb.toString();
						System.out.println("Concat hua->" + jaiho);
					} catch (Exception k) {
						System.out.println("Concat nahi hua");
					}
					client.sendInfo(jaiho);
				}catch (Exception k) {
					System.out.println("client cannot sent info .In userinterface2");
				}
				client.disconnect();
				Dialog resultDialog = new Dialog(userInterfaceFrame);
				try {
					resultDialog.toFront();

				} catch (Exception p) {
				}
				resultDialog.setTitle("Result");
				resultDialog.add(new JLabel("" + client.studentname), "North");
				resultDialog.add(new JLabel("your score will be send to you at your e-mail id"), "Center");
				JButton okDialog = new JButton("Ok");
				okDialog.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						userInterfaceFrame.setVisible(false);
						FillResult fr = new FillResult(jaiho, client);
						System.out.println("userInterface2)");
						System.exit(0);
					}
				});
				resultDialog.add(okDialog, "South");
				resultDialog.setBounds(200, 300, 350, 125);
				// resultDialog.show();
				resultDialog.setVisible(true);
			}
		});

		t.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentQuestion++;
				qLabel.setText("Question " + currentQuestion + "of" + totalQuestions);
				questionArea.setText("\n\n\n\n\n");
				questionArea.setText(
						((Question) client.infopacket.questionarr.vec.elementAt(currentQuestion - 1)).question);
				answerArray[currentQuestion - 1] = (String) t.getText();
				System.out.println(answerArray[currentQuestion - 1]);
				t.setText(answerArray[currentQuestion - 1]);
				t.setEditable(true);

				if (currentQuestion == totalQuestions)
					t.setEditable(false);
				t.setText("");
				previous.setEnabled(true);

				String t = "sound/Nextlink.wav";
				clip = JApplet.newAudioClip(getClass().getResource(t));
				clip.play();
			}
		});
		// SET ANS TO ANS ARRAY
	}

	void start() {
		if (timer1 == null) {
			timer1 = new Thread(this);
			timer1.start();
		}
	}

	void stop() {
		timer1 = null;
	}

	@SuppressWarnings("deprecation")
	public void run() {
		while (timer1 != null) {
			try {
				Thread.sleep(100);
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
					t.setEditable(false);

					try {
						try {
							try {
								for (int i = 0; i < totalQuestions; i++)
									sb.append(answerArray[i]);
								jaiho = sb.toString();
								System.out.println("Concat hua->  " + jaiho);
							} catch (Exception k) {
								System.out.println("Concat nahi hua");
							}
							client.sendInfo(jaiho);
						} catch (Exception k) {
							System.out.println("client cannot sent info .In userinterface2");
						}
						client.disconnect();
					} catch (Exception l) {
						System.out.println("Disconnect nahi hua" + l.toString());
					}
					Dialog resultDialog = new Dialog(userInterfaceFrame);
					resultDialog.toFront();
					resultDialog.setTitle("Result");
					resultDialog.add(new JLabel("" + client.studentname), "North");
					resultDialog.add(new JLabel("your score will be send to you at your e-mail id"), "Center");
					JButton okDialog = new JButton("Ok");
					okDialog.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							System.exit(0);
						}
					});
					resultDialog.add(okDialog, "South");
					resultDialog.setBounds(200, 300, 350, 125);
					// resultDialog.show();
					resultDialog.setVisible(true);
				}
				timer1.stop();
			}
		}
		timer1 = null;
		// userInterfaceFrame.show();
		userInterfaceFrame.setVisible(true);
	}

}
