import java.util.*;

public class GcdLcm {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a = s.nextInt();
        System.out.print("Enter 2nd number: ");
        int b = s.nextInt();
        int a1 = a;
        int b1 = b;
        
        while(a % b != 0){
            int rem = a % b;
            a = b;
            b = rem;
        }

        int gcd = b;
        int lcm = (a1 * b1) / gcd;
        System.out.println("GCD: " + b);
        System.out.println("LCM: " + lcm);
        s.close();
    }
}


