import java.awt.Container;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class DataExchangeTest extends JFrame implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JButton back;
	JFrame f, g;

	DataExchangeTest() {
		setTitle("ADMINISTRATOR's PERMISSION.......");
		setSize(300, 125);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});

		JMenuBar mbar = new JMenuBar();
		setJMenuBar(mbar);
		JMenu fileMenu = new JMenu("Admin");
		mbar.add(fileMenu);
		connectItem = new JMenuItem("Connect");
		connectItem.addActionListener(this);
		fileMenu.add(connectItem);
		exitItem = new JMenuItem("Exit");
		exitItem.addActionListener(this);
		fileMenu.add(exitItem);
	}

	public void actionPerformed(ActionEvent evt) {
		Object source = evt.getSource();
		if (source == connectItem) {
			ConnectInfo transfer = new ConnectInfo("", "");
			if (dialog == null)
				dialog = new ConnectDialog(this);
			if (dialog.showDialog(transfer)) {
				String uname = transfer.username;
				String pwd = transfer.password;
				Container contentPane = getContentPane();
				if (uname.compareTo("Supervisor") == 0) {
					if (pwd.compareTo("administrator") == 0) {
						setVisible(false);
						serverInterface si = new serverInterface();
						validate();
					}
				} else {
					setVisible(false);
					OnlineExam oe = new OnlineExam();
				}
			}
		} else if (source == exitItem)
			System.exit(0);
	}

	private ConnectDialog dialog = null;
	private JMenuItem connectItem;
	private JMenuItem exitItem;
}

class ConnectInfo {
	public String username;
	public String password;

	public ConnectInfo(String u, String p) {
		username = u;
		password = p;
	}
}

class ConnectDialog extends JDialog implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ConnectDialog(JFrame parent) {
		super(parent, "CONNECT", true);
		Container contentPane = getContentPane();
		JPanel p1 = new JPanel();
		p1.setLayout(new GridLayout(2, 2));
		p1.add(new JLabel("User name:"));
		p1.add(username = new JTextField(""));
		p1.add(new JLabel("Password:"));
		p1.add(password = new JPasswordField(""));
		contentPane.add("Center", p1);

		Panel p2 = new Panel();
		okButton = addButton(p2, "Ok");
		cancelButton = addButton(p2, "Cancel");

		// JButton backButton=addButton(p2,"<<Back");
		contentPane.add("South", p2);
		setSize(240, 120);
	}

	JButton addButton(Container c, String name) {
		JButton button = new JButton(name);
		button.addActionListener(this);
		c.add(button);
		return button;
	}

	public void actionPerformed(ActionEvent evt) {
		Object source = evt.getSource();
		if (source == okButton) {
			ok = true;
			setVisible(false);
		} else if (source == cancelButton) {
			setVisible(false);
		}
		/*
		 * else { setVisible(false); OnlineExam oe = new OnlineExam(); }
		 */
	}

	public boolean showDialog(ConnectInfo transfer) {
		username.setText(transfer.username);
		password.setText(transfer.password);
		ok = false;
		show();
		if (ok) {
			transfer.username = username.getText();
			transfer.password = new String(password.getPassword());
		}
		return ok;
	}

	private JTextField username;
	private JPasswordField password;
	private boolean ok;
	private JButton okButton;
	private JButton cancelButton;
}