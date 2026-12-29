import java.util.*;

public class Limit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Lower limit: ");
        int n = sc.nextInt();
        System.out.print("Enter Upper limit: ");
        int m = sc.nextInt();

        System.out.println("Prime numbers between " + n + " and " + m + " are:");
        for (int i = n; i <= m; i++) {
            boolean isPrime = true;
            if (i <= 1) {
                isPrime = false;
            } else {
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}