import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class VirusGUI extends JFrame{
	
	 private JButton button;
	 private JPanel panel;
	 private JTextField textField;
	 
	 public VirusGUI(User user, ArrayList<User> users) {
		 
		 panel = new JPanel();
		 
		 button = new JButton("Back to Login Screen");
		 textField = new JTextField("              ");
		 
		 panel.add(button);
		 panel.add(textField);
		 
		 button.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				if(e.getSource().equals(button)) {
					panel.setVisible(false);
	                new EnterGUI(users);
				}
			}  
		 });
		 
		 this.setContentPane(panel);
	     this.setTitle("Πιθανή Μετάδοση Ιού");
	     this.setVisible(true);
	     this.setSize(300, 200);
	     this.setResizable(false);
	     this.setLocationRelativeTo(null);
	     this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 }
}
