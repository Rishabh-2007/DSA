import java.util.*;

public class Digitf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter digit to check: ");
        int d = sc.nextInt();

        int f = count(n, d);
        System.out.println("No. of Repetition: " + f);
        sc.close();
    }
    public static int count(int a, int b){
    int count = 0;
        while(a != 0){
            int d = a % 10;
            if(d == b){
                count++;
            }
            a /= 10;
        }
        return count;
    } 
}
