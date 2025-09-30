import java.util.ArrayList;

public class Group {
	
	protected String name;
	protected String description;
	protected ArrayList <User> gList;
	
	public String getName() {
		return name;
	}
	
	public Group(String n, String d) {
		name = n;
		description = d;
		gList = new ArrayList<User>();
	}
	
	public boolean isMember(User u) {
		
		boolean found = false;
		for(int i=0; i<gList.size(); i++) {
			if(gList.get(i).equals(u)) {
				found = true;
			}
		}
	    return found;
	}
	
	public void addMember(User u) {
		if(!this.isMember(u)) {
			gList.add(u);
			System.out.println(u.getName() + " has been successfully enrolled in group " + this.getName());
		}
		else {
			System.out.println("FAILED: " + u.getName() + " cannot be enrolled in group " + this.getName());
		}
	}
	
	public void printInfo() {
		System.out.println("*********************************");
		System.out.println("Members of group " + this.getName());
		System.out.println("*********************************");
		int counter = 0;
		
		for(User u : gList) {
			counter += 1;
			System.out.println(counter + ":" + u.getName());
		}
		System.out.println("-------------------------------");
	}
	
	

}
