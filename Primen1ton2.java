package nawaz_projects;

import java.util.Scanner;

public class Prime2 {

    public static void printPrime(int n1, int n2) {

        for(int n = n1; n <= n2; n++) {

            if(n <= 1){
                continue;
            }

            int count = 0;

            for(int i = 2; i < n; i++){
                if(n % i == 0){
                    count++;
                    break;
                }
            }

            if(count == 0){
                System.out.print(n + " ");
            }
        }
    }

    public static void Primen1ton2(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        printPrime(n1, n2);   
    }
}
