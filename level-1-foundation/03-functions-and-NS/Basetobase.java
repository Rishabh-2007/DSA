import java.util.*;

public class Basetobase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter base1: ");
        int b1 = sc.nextInt();
        System.out.print("Enter base2: ");
        int b2 = sc.nextInt();

        int dec = convert_to_d(n, b1);
        int res = decimal_to_base(dec, b2);
        System.out.println("Corresponding value in base(" + b2 + ") "+ "is: " + res);
        sc.close();
    }
    public static int convert_to_d(int a, int b){
        int rv = 0;
        int i = 1;
        while (a != 0){
            int d = a % 10;
            rv += d * i;
            i = i * b; 
            a /= 10;
        }
        return rv;
    } 
    public static int decimal_to_base(int a, int b){
        int rv = 0;
        int i =1;
        while (a != 0){
            int d = a % b;
            rv += d * i;
            i = i * 10;
            a /= b;
        }
        return rv;
    } 
}

