
public class ClosedGroup extends Group{

	public ClosedGroup(String n, String d) {
		super(n, d);
	}
	
	public void addUser(User u) {
		
		for(int i=0; i<this.gList.size(); i++) {
			if(this.gList.contains(u)) {
				System.out.println(u.getName() + " is already enrolled in the closed group!");
			}
		}
		
		if(this.gList.size() == 0) {
			this.gList.add(u);
			System.out.println(u.getName() + " has successfully enrolled in " + this.name + " group!");
		}
		else {
			for(int i=0; i<this.gList.size(); i++) {
				if(this.gList.get(i).isFriend(u)) {
					this.gList.add(u);
					System.out.println(u.getName() + " has successfully enrolled in " + this.name + " group!");
				}
				else {
					System.out.println(u.getName() + " doesn't have common friends, so she/he cannot enrolled in!");
				}
			}
		}
		
	}

}
