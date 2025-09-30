import java.awt.Component;
import java.util.ArrayList;

public class User {
	private String name;
	private String email;
	private ArrayList<User> uList;
	private ArrayList<Group> gList;
	private ArrayList<User>commonUsers = new ArrayList<User>();
	private ArrayList<User> suggestedFriend = new ArrayList<User>();
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public User(String n, String e) {
		name = n;
		if(e.startsWith("dai") && e.startsWith("ics") && e.startsWith("iis") || e.endsWith("@uom.edu.gr")) {
			email = e;
		}
		else {
			System.out.println("User " + this.name + " has not been created. Email format is not acceptable.");
		}
		uList = new ArrayList<User>();
		gList = new ArrayList<Group>();
	}
	
	 public User(){
	    }

	public boolean isFriend(User u) {
	
        boolean found = false;
		
		if(this.getName().equals(u.getName()) && this.getEmail().equals(u.getEmail()))
			found = false;
		
		for(User u1 : this.uList) {
			if(u1.getName().equalsIgnoreCase(u.getName()) && u1.getEmail().equalsIgnoreCase(u.getEmail())) 
				found = true;
			if(found)break;
		}
		return found;
	}
	
	public void addUser(User u) {
		if(this.isFriend(u)) {
			System.out.println("You already have this friend!");
		}
		else {
			if(this.getName().equals(u.getName()) && this.getEmail().equals(u.getEmail())) {
				System.out.println("You can't add yourself!");
			}
			else {
				uList.add(u);
				System.out.println(this.name + " and " + u.name + " are friends now!");
			}	
		}
	
    }
	
	public ArrayList<User> commonFriends(User u) {
		
		System.out.println("*************************");
		System.out.println("Common friends of " + this.name + " and " + u.name);
		System.out.println("*************************");
		
		int counter = 0;
		
		for(User u1 : this.uList) {
			for(User u2 : u.uList) {
				if(u1.getName().equals(u2.getName()) && u1.getEmail().equals(u2.getEmail())) {
					commonUsers.add(u2);
					counter += 1;
				    System.out.println(counter + ":" + u2.getName());
				    break;
				}
			}
		}
		System.out.println("-----------------------------");
		return commonUsers;
	}

	public void printFriends() {
		System.out.println("***************************");
		System.out.println("Friends of " + this.name);
		System.out.println("***************************");
		
		int counter = 0;
		for(User u : this.uList) {
			counter +=1;
			System.out.println(counter + ":" + u.getName());
		}	
		System.out.println("-----------------------------");
	}
	
	public void printGroups() {
		System.out.println("***************************");
		System.out.println("Groups that " + this.name + " has been enrolled in");
		System.out.println("***************************");
		
		int count = 0;
		for(Group g : this.gList) {
			count += 1;
			System.out.println(count + ":" + g.getName());
		}
		System.out.println("-----------------------------");
	}
	
	public ArrayList<User> getUList() {  
		return uList;    
	}
	
	public ArrayList<User> suggestedFriends() {
		
		if(uList.isEmpty()) {
			System.out.println("Your friends' list is empty!");
		}
		else {
			for(User u1: uList) {
				for(User u2: u1.getUList()) {
					if(!u2.equals(this) && !u2.isFriend(this)) {
						suggestedFriend.add(u2);
					}
				}
			}
		}
		for(User u: suggestedFriend) {
			System.out.println("Suggested friends of " + this.getName() + " is: " + u.getName());
		}
		return suggestedFriend;
	}
	
	public ArrayList<User> getSuggestedFriends()  { 
		return suggestedFriends();  
	}

}
