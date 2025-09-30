import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;

public class UserGUI extends JFrame {

    private JPanel           panel;
    private JLabel           labelRecentPost, labelSuggestedFriend;
    private JTextField       textFieldName, textFieldMail;
    private JButton          buttonBack, buttonPost, sortButton;
    private JTextArea        textAreaPost;
    private JScrollPane      scrollPane1, scrollPane2;
    private JList            list, listSuggFriend;
    private DefaultListModel model;

    public UserGUI(User user, ArrayList<User> allUsers)
    {
        
        panel = new JPanel();

        textFieldName       = new JTextField(user.getName(),7);
        textFieldMail       = new JTextField(user.getEmail());

        buttonBack = new JButton("Back to Login Screen");
        buttonPost = new JButton("Post");
        sortButton = new JButton("Ταξινόμηση");

        labelRecentPost      = new JLabel("Recent Post by Friends");
        labelSuggestedFriend = new JLabel("Suggested Friends");

        textAreaPost         = new JTextArea(13, 30);

        scrollPane1  = new JScrollPane(textAreaPost, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        model        = new DefaultListModel();
        list         = new JList();
       
        scrollPane2  = new JScrollPane(list, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        list.setModel(model);

        textAreaPost.setLineWrap(true);
        textAreaPost.setWrapStyleWord(true);

        panel.add(textFieldName);
        panel.add(textFieldMail);
        panel.add(buttonBack);
        panel.add(scrollPane1);
        panel.add(buttonPost);
        panel.add(labelRecentPost);
        panel.add(scrollPane2);
        panel.add(labelSuggestedFriend);
        panel.add(sortButton);

        buttonBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                panel.setVisible(false);
                new EnterGUI(allUsers);
            }
        });
        buttonPost.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                model.addElement((new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(Calendar.getInstance().getTime()) + " " + user.getName() + ", \n" + textAreaPost.getText() + "\n"));
              
            }
        });
        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<String> posts = Collections.list(model.elements());
                Collections.sort(posts);
                model.clear();
                for(String s: posts) {
                    model.addElement(s);
                }
            }
        });

        this.setContentPane(panel);
        this.setTitle("Σελίδα χρήστη");
        this.setVisible(true);
        textAreaPost.requestFocus();
        this.setResizable(true);
        this.setSize(500, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
