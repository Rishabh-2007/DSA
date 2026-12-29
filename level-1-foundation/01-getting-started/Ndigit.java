import java.util.*;

public class Ndigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();
        int a = n;
        int count = 0;
        while(a != 0){
            a = a / 10;
            count ++;
        }
        
        int div = (int)Math.pow(10, count - 1);
        while(div !=0 ){
            int b =  n / div;
            System.out.println(b);
            n = n % div;
            div /= 10; 
        }        
        s.close();       
    }
}
