import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class EnterGUI extends JFrame {
    private JButton     enterButton, infButton;
    private JTextField  text;
    private JPanel      panel;
    private boolean     flag = false;

    public EnterGUI(ArrayList<User> allUsers)
    {
        panel   = new JPanel();
        enterButton  = new JButton("Enter User Page");
        infButton = new JButton("Show Potential Infections");
        text = new JTextField(15);

        text.setText("Please enter your name");

        panel.add(text);
        panel.add(enterButton);
        panel.add(infButton);

        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                User user = null;
                if(e.getSource().equals(enterButton))
                {
                    String name = text.getText();
                    for(User u: allUsers)
                    {
                        if(u.getName().equals(name))
                        {
                            flag = true;
                            user = u;
                        }
                    }
                    if(flag == true)
                    {
                    	 new UserGUI(user, allUsers);
                         panel.setVisible(false);

                    }
                    else {
                    	JOptionPane.showMessageDialog(EnterGUI.this, "User " + name + " not found", "Message", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        infButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				User user = null;
				if(e.getSource().equals(infButton)) {
					new VirusGUI(user, allUsers);
                	panel.setVisible(false);
				}
				
			}
        	
        });

        this.setContentPane(panel);
        this.setTitle("Είσοδος Χρήστη");
        this.setVisible(true);
        this.setSize(300, 200);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}