import java.util.*;

public class Basetod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter base of the number: ");
        int b = sc.nextInt();

        int dec = convert(n, b);
        System.out.println("Corresponding decimal No. is: " + dec);
        sc.close();
    }
    public static int convert(int a, int b){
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
}
