package nawaz_projects;
class Default{
	private int  aNumber;
	private String aName;
	private long aPhone;
	public Default() {
		aNumber=532845;
		aName="syed";
		aPhone=9347552399l;
		
	}
	public int getNumber() {
		return aNumber;
	}
	public String getName() {
		return aName;
	}
	public long getPhone() {
		return aPhone;
	}
	
}

public class Defaulcon {

	public static void main(String[] args) {
		Default ac=new Default();
		System.out.println(ac.getNumber());
		System.out.println(ac.getName());
		System.out.println(ac.getPhone());
		

	}

}
