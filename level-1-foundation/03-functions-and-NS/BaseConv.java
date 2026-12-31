import java.util.*;

public class BaseConv {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number in decimal: ");
        int n = sc.nextInt();
        System.out.print("Enter base to convert: ");
        int b = sc.nextInt();

        int res = convert(n, b);
        System.out.println("Corresponding value in base (" + b + ") is: " + res);
        sc.close();
    }
    public static int convert(int a, int b){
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
