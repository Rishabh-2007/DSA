import java.util.*;

public class Baseadd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int b = sc.nextInt();
        System.out.print("Enter 1st number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int n2 = sc.nextInt();

        int res = base_addition(b, n1, n2);
        System.out.println("Result of Addition is: " + res);
        sc.close();
    }
    public static int base_addition(int b, int n1, int n2){
        int rv = 0;
        int i = 1;
        
        int carry = 0;
        while (n1 != 0 || n2 !=0 || carry != 0){
            int d1 = n1 % 10;
            int d2 = n2 % 10;
            n1 /= 10;
            n2 /= 10;
            int c = d1 + d2 + carry;
            carry = c / b;
            c = c % b;
            rv += c * i;
            i = i * 10; 
        }
        return rv;
    } 
     
}

