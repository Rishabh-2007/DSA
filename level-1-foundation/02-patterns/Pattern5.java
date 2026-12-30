import java.util.*;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int sp = n/2;
        int st = 1;
        for(int i = 1; i<=n;i++){
            for(int j = 1; j <= sp;j++){
                System.out.print("\t");
            }
            for(int j =1; j <=st;j++){
                System.out.print("*\t");   
            }
            if(i <= n/2){ 
                st += 2;
                sp --;
            } else{
                sp++;
                st-=2;
            }
            System.out.println();
        }
        s.close();
    }
}
