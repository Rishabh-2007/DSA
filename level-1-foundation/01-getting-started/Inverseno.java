import java.util.Scanner;

public class Inverseno {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();
        int inv = 0;
        int posb = 1;
        while (n != 0) {
            int digb = n % 10;
            int posa = (int) Math.pow(10, digb - 1); 
            inv += posa * posb;
            n = n / 10;
            posb++;
        }
 
        System.out.println("Inverse No. is: " + inv);   
        s.close();
    }
}
