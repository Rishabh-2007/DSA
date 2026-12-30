import java.util.*;

public class Pattern10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int osp = n/2;
        int isp = -1;

        for(int i = 1; i<=n;i++){
            for(int j = 1; j <= osp;j++){
                System.out.print("\t");
            }
            System.out.print("*\t");
            for(int j = 1; j <= isp;j++){
                System.out.print("\t");
            }
            if(i > 1 && i < n){
                System.out.print("*\t");
            }
            if(i <= n/2){ 
                isp +=2;
                osp--;
            } else{
                osp++;
                isp-=2;
            }
            System.out.println();
        }
        s.close();
    }
}
