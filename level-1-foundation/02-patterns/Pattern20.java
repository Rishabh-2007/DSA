import java.util.*;

public class Pattern20 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        for(int i = 1;i<= n;i++){
            for(int j = 1; j<=n;j++){
                if ( (j == 1 || j == n) ){
                    System.out.print("*\t");
                } else if((i == j || i +j == n+1) && i > n/2){
                    System.out.print("*\t");
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
        
        
        s.close();
    }
}
