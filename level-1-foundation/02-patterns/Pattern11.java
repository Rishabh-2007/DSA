import java.util.*;

public class Pattern11 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();
        int t = 1;
        for(int i = 1;i<= n;i++){
            for(int j = 1; j <= i; j++){
                System.out.print(t + "\t");
                t++;
            }
            System.out.println();
        }
        
        s.close();
    }
}
