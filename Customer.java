package nawaz_projects;
import java.util.*;
class Buyer{
	private int cId;
	private String cName;
	private int cBill;
	
	public Buyer() {
		 
	}

	public Buyer(int cId, String cName, int cBill) {
		this.cId = cId;
		this.cName = cName;
		this.cBill = cBill;
	}

	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public int getcBill() {
		return cBill;
	}

	public void setcBill(int cBill) {
		this.cBill = cBill;
	}
	
	
	
	
	
}
public class Customer {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the no of Customers");
	int n=sc.nextInt();
	sc.nextLine();
	Buyer[] buyar= new Buyer[n];
	for(int i=0;i<n;i++) {
		System.out.println("Enter the Customer Customer Details");
		String s=sc.nextLine();
		String[] ar=s.split(",");
		int cId=Integer.parseInt(ar[0]);
		String cName=ar[1];
		int cBill=Integer.parseInt(ar[2]);
		
		
		buyar[i]=new Buyer(cId,cName,cBill);
		
		
		
		
	}
	for(int i=0;i<n;i++) {
		System.out.println(buyar[i].getcId()+""+buyar[i].getcName()+""+buyar[i].getcBill());
	}

	}

}
