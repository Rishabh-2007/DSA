import java.util.*;

public class Rotateno {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();
        System.out.print("Enter times to rotate: ");
        int m = s.nextInt();
        int cpy = n;
        int count = 0;

        while(cpy != 0){
            count++;
            cpy /= 10;
        }

        m = m % count;

        if(m < 0){
            m = m + count;
        }

        int div = 1;
        int mul = 1;

        for(int i = 1;i <= count; i++){
            if(i <= m){
                div *= 10;
            } else {
                mul *= 10;
            }
        }

        int r = n % div;
        int q = n / div;
        int rot = q  + mul * r; 
        System.out.println(rot);

        s.close();
    }
}