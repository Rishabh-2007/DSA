import java.util.*;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of 1st array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        
        System.out.print("Enter " + n1 + " elements: ");
        for(int i = 0; i < arr1.length; i++){
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter the size of 2nd array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        
        System.out.print("Enter " + n2 + " elements: ");
        for(int i = 0; i < arr2.length; i++){
            arr2[i] = sc.nextInt();
        }

        int max = n1 > n2 ? n1 : n2;
        int[] res = new int[max]; 
        int a = n1-1;
        int b = n2-1;
        int k = max-1;
        int carry = 0;
        while(k >= 0){
            int d=carry;
                if(a>=0 ){
                    d += arr1[a];
                }
                if(b>=0){
                    d += arr2[b];
                }

                carry = d / 10;
                d = d % 10;

                res[k] = d;
                a--;
                b--;
                k--;
            }

        System.out.println("Result of addition: ");
        if(carry !=0 ){
            System.out.println(carry);
        }
        for(int i = 0; i< res.length;i++){
            System.out.println(res[i]);;
        }

        sc.close();
    }    
}
