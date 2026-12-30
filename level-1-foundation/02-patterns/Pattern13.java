import java.util.*;

public class Pattern13 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();


        for(int i = 0;i< n;i++){
            int icj = 1;   
            for(int j = 0; j <= i; j++){
                System.out.print(icj+"\t");
                int icjplus1 =  ( icj * (i - j))/ (j + 1);
                icj = icjplus1;
            }
            System.out.println();
            
        }
        
        s.close();
    }
}
