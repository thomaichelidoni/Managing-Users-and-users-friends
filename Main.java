import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		ArrayList<User> users = new ArrayList<>();
		
		User u1 = new User("Makis", "iis1998@uom.edu.gr");
		User u2 = new User("Petros", "ics1924@uom.edu.gr");
		User u3 = new User("Maria", "iis2012@uom.edu.gr");
		User u4 = new User("Gianna", "iis19133@uom.edu.gr");
		User u5 = new User("Nikos", "dai1758@uom.edu.gr");
		User u6 = new User("Babis", "ics19104@uom.edu.gr");
		User u7 = new User("Stella", "dai1827@uom.edu.gr");
		User u8 = new User("Eleni", "ics2086@gmail.com");
		
		Group g1 = new Group("WebGurus","A group for web passionates");
		ClosedGroup g2 = new ClosedGroup("ExamSolutions","Solutions to common exam questions");
		
		users.add(u1);
		users.add(u2);
		users.add(u3);
		users.add(u4);
		users.add(u5);
		users.add(u6);
		users.add(u7);
		users.add(u8);
		
		u1.addUser(u2);
		u1.addUser(u5);
		u5.addUser(u6);
		u3.addUser(u4);
		u3.addUser(u2);
		u4.addUser(u6);
		u5.addUser(u3);
		u1.addUser(u6);
		u5.addUser(u2);
		u7.addUser(u1);
		
		u5.commonFriends(u4);
		u1.commonFriends(u5);
		
		u1.printFriends();
		u3.printFriends();
		
		g1.addMember(u2);
		g1.addMember(u3);
		g1.addMember(u4);
		
		g2.addMember(u4);
		g2.addMember(u5);
		g2.addMember(u6);
		g2.addMember(u5);
		
		u4.printGroups();
		
		g1.printInfo();
		g2.printInfo();

		new EnterGUI(users); 
		
	}

}
