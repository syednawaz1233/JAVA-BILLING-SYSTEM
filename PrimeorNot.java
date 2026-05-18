package nawaz_projects;
import java.util.Scanner;

public class PrimeorNot {
	public static void primeOrnot(int n) {
		if(n<=1) {
			System.out.println("not prime");
			return;
		}
		for(int i=2;i*i<n;i++) {
			if(n%i==0) {
				System.out.println("not prime");
				return;
				
			}
		}
		System.out.println("prime");
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		primeOrnot(n);

	}

}
