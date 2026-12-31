import java.util.*;

public class Basemul {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int b = sc.nextInt();
        System.out.print("Enter 1st number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int n2 = sc.nextInt();

        int res = product(b, n1, n2);
        System.out.println("Result of Multiplication is: " + res);
        sc.close();
    }

    public static int product(int b, int n1,int n2){
        int rv = 0;
        int p = 1;
        while(n2 != 0){
            int d2 = n2 % 10;
            n2 /= 10;

            int sprd = multiplywithSD(b,n1,d2);
            rv = base_addition(b, rv,sprd * p);
            p *= 10; 
        }
        return rv; 
    }

    public static int multiplywithSD(int b, int n1,int d2){
        int rv = 0;

        int p = 1;
        int q = 0;
        while(n1 != 0 || q != 0){
            int d1 = n1 % 10;
            n1 /= 10;

            int d = d1 * d2 + q;

            q = d / b;
            d = d % b;

            rv += d * p;
            p *= 10;
        }
        return rv;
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

