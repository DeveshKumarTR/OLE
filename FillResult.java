import javax.swing.border.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import java.lang.String.*;

public class FillResult  
{

	FillResult(String str,Client client)
	{
		String s1[]={"A Compiler","HLL","Number","8 character","0","At least once","PC DOS","BCPL","UNIX","1.1","NOVELL NETWARE","RDBMS","Bell Labs","4.5 million","1Ghz","Acknowledged Datagram"};
		JLabel heading7=new JLabel(client.studentname);
		heading7.setBounds(new Rectangle(40,35,100,21));
		heading7.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));	
		
		JLabel heading8=new JLabel(client.accID);
		heading8.setBounds(new Rectangle(40,55,100,21));
		heading8.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));

		//int correctAnswers=0;
		//int incorrectAnswers=0;
		
		JPanel panel1=new JPanel();
		panel1.setBounds(new Rectangle(35,100,600,300));
		panel1.setBorder(new EtchedBorder());
		Frame frame=new Frame("RESULT...");
		frame.setBounds(100,100,670,460);
		frame.setResizable(false);
		frame.setBackground(new Color(255,204,255));
		JButton cancel = new JButton();
		cancel.setBounds(new Rectangle(300,415,80,30));
		cancel.setFont(new java.awt.Font("TimesNewRoman",Font.BOLD+Font.ITALIC,12));
		cancel.setToolTipText("Thanks for visiting.");
		cancel.setText("OK");
		
		cancel.addActionListener(new ActionListener()
		 {
		 	
		 	 public void actionPerformed(ActionEvent e)
		 	 {
			 	System.exit(0); 
			 
		 	 }
		});
		
			String ans[]=new String[16];
			String a[]=new String[16];
			int g=0;
			if(str.compareTo("################")==0)
				for(int t=0;t<16;t++)
					a[t]=null;
			else
			{
				for(int j=0;j<16;j++)
				{
					
					StringBuffer sb=new StringBuffer(1000);
					while(str.charAt(g)!='#')
					{
						sb.append(str.charAt(g++));
					}
					g++;
					a[j]=sb.toString();
					System.out.println(a[j]);
				}
			}
	
		panel1.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,22));
		panel1.setLayout(new GridLayout(17,3));
	
			JLabel heading1=new JLabel("Question No.");
			heading1.setBounds(new Rectangle(13,15,433,21));
			heading1.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			
			JLabel heading2=new JLabel("Selected Answer");
			heading2.setBounds(new Rectangle(10,15,453,21));
			heading2.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			
			JLabel heading3=new JLabel("Correct Answer");
			heading3.setBounds(new Rectangle(13,15,473,21));
			heading3.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			
			panel1.add(heading1);
			panel1.add(heading2);
			panel1.add(heading3);
			
	
		for(int i=0;i<16;i++)
		{
			JLabel heading4=new JLabel();
			heading4.setBounds(new Rectangle(13,15,433,21));
			heading4.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			heading4.setText("           "+(i+1));	
			panel1.add(heading4);
			JLabel heading5=new JLabel();
			heading5.setBounds(new Rectangle(13,15,433,21));
			heading5.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			heading5.setText(" "+a[i]);	
			panel1.add(heading5);
			JLabel heading6=new JLabel();
			heading6.setBounds(new Rectangle(13,15,433,21));
			heading6.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
			heading6.setText("  "+s1[i]);
			panel1.add(heading6);
		}
		JLabel heading9=new JLabel("Have a nice day...");
		heading9.setBounds(new Rectangle(40,75,300,21));
		heading9.setFont(new java.awt.Font("SansSerif",Font.BOLD+Font.ITALIC,15));
		
		JPanel navigationPanel=new JPanel(false);
		navigationPanel.setBorder(new EtchedBorder());
		navigationPanel.setBounds(new Rectangle(580,35,50,50));
		ImageIcon left=new ImageIcon("images/E_spin.gif");
		JButton previous=new JButton(left);
		previous.setToolTipText("Hi Friend!...");
		navigationPanel.add(previous);
		navigationPanel.add(Box.createVerticalBox());
		frame.add(navigationPanel);
	
		
	frame.setLayout(null);
    frame.add(panel1);
    frame.add(heading7);
    frame.add(heading8);
    frame.add(heading9);
    
    frame.add(cancel,"South");
   
    //frame.show();
    frame.setVisible(true);
    
    frame.addWindowListener(new WindowAdapter()
    	{
    		public void windowClosing(WindowEvent e)
			{
				System.exit(0);
			}		
    	});
	}
}
		
		
		
		
		