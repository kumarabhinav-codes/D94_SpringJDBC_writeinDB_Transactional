package in.scal.model;

public class Student {

//	@Component & @Scope will be removed
//	and therefore, Student's object is made in an usual way in main-app-class OR in runner-class
	private int roll;
	private String name;
	private double percentage;
	
	public int getRoll() {
		return roll;
	}
	
	public void setRoll(int roll) {
		this.roll = roll;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public double getPercentage() {
		return percentage;
	}
	
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
}
