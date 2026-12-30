import java.util.*;

public class Pattern4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int sp = 0;
        int st = n;
        for(int i = 1; i<=n;i++){
            for(int j = 1; j <= sp;j++){
                System.out.print(" ");
            }
            for(int j =1; j <=st;j++){
                System.out.print("*");   
            }
            st--;
            sp++;
            System.out.println();
        }
        
        

        s.close();
    }
}
