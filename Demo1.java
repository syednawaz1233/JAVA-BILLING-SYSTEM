package nawaz_projects;
class Encapsulation{
	private int cId;
	private String cName;
	private long cPhone;
	public Encapsulation(int cId , String cName , long cPhone ) {
		this.cId=cId;
		this.cName=cName;
		this.cPhone=cPhone;	
	}
	public int getCid() {
		return cId;
	}
	public String getName() {
		return cName;
		
	}
	public long getcPhone() {
		return cPhone;
	}
}

public class Demo1 {

	public static void main(String[] args) {
		Encapsulation s= new Encapsulation(1,"nawaz",947552399l);
		System.out.println(s.getCid());
		System.out.println(s.getName());
		System.out.println(s.getcPhone());
		

	}

}
