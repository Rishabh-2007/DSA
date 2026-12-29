import java.util.*;

public class Triplet {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 3 numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        int a1 = a*a;
        int b1 = b*b;
        int c1 = c*c;
        if(a1 == b1 + c1 || b1 == a1 + c1 || c1 == a1 + b1){
            System.out.println("Pythagorean Triplet");
        } else {
            System.out.println("Not a Pythagorean Triplet");
        }

        s.close();
    }
}
