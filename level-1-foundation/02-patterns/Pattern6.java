import java.util.*;

public class Pattern6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int sp = 1;
        int st = n/2+1;
        for(int i = 1; i<=n;i++){
            for(int j = 1; j<=st; j++){
                System.out.print("*\t");
            }
            for(int j = 1; j<=sp; j++){
                System.out.print("\t");
            }
            for(int j = 1; j<=st; j++){
                System.out.print("*\t");
            }
            
            if(i < n/2+1){
                sp +=2;
                st --;
            } else {
                sp -=2;
                st++;
            }
            System.out.println();
        }
        s.close();
    }
}
