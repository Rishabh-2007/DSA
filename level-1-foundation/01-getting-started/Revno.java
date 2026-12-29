import java.util.*;

public class Revno {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();
        
        int rev = 0;
        while(n != 0 ){
            rev = rev *10 + n % 10;
            n /= 10;
        }     
        System.out.println("Reverse No. is: " + rev);   
        s.close();
    }
}
