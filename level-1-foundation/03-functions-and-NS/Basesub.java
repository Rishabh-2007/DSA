import java.util.*;

public class Basesub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int b = sc.nextInt();
        System.out.print("Enter 1st number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int n2 = sc.nextInt();

        int res = base_Sub(b, n1, n2);
        System.out.println("Difference is: " + res);
        sc.close();
    }
    public static int base_Sub(int b, int n1, int n2){
        int rv = 0;
        int i = 1;
        int borrow = 0;
        while (n2 !=0){
            int d = 0;
            int d1 = n1 % 10;
            int d2 = n2 % 10 - borrow;
            n1 /= 10;
            n2 /= 10;
            borrow = 0;
            if(d2 < d1){
                d = (d2 + b) - d1;
                borrow++;
            } else {
                d = d2 - d1;
            }
           
            rv += d * i;
            i = i * 10; 
            
        }
        return rv;
    } 
     
}

