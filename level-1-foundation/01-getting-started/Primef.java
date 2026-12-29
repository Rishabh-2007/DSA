import java.util.*;

public class Primef {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        for(int i = 2; i * i <= n; i++){
            while(n % i == 0){
                n = n / i;
                System.out.print(i + " ");
            }
        }
        if(n != 1){
            System.out.print(n);
        }
        
        s.close();
    }
}