import java.util.*;

public class Pattern16 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int sp = 2*n - 3;
        int st = 1;
        for(int i = 1;i<= n;i++){
            int val = 1;
            for(int j = 1;j <= st; j++){
                System.out.print(val + "\t");
                val++;
            }
            for(int j = 1; j <= sp;j++){
                System.out.print("\t");
            }
            if( i == n){
                st--;
                val--;
            }
            for(int j = st;j >= 1; j--){
                val--;
                System.out.print(val + "\t");
            }
            sp-=2;
            st++;
            System.out.println();
        }
        
        s.close();
    }
}
