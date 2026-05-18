package nawaz_projects;
class Bankbal{
	private int bAl;
	public void setData(int bAl) {
		 
		if(bAl<=0) {
			System.out.println("Invalid");
		}
		else {
			
			System.out.println(bAl);
		}
	}
	public int getData() {
		return bAl;
	}
}
public class Bank {

	public static void main(String[] args) {
	Bankbal	ba =new Bankbal();
		ba.setData(0);
		System.out.println(ba.getData());

	}

}
