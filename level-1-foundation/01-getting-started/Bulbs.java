import java.util.*;

public class Bulbs {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a numbers: ");
        int n = s.nextInt();

        for(int i = 1; i * i <= n; i++){
            System.out.println(i* i);
        }
        
        s.close();
    }
}
