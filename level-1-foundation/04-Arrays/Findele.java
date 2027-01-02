import java.util.*;

public class Findele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.print("Enter " + n + " elements: ");
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to find: ");
        int ele = sc.nextInt();
        int idx = -1;

        for(int i = 0;i < arr.length; i++){
            if( ele == arr[i]){
                idx = i;
                break;
            } 
        }
        System.out.println(idx);

        

        sc.close();
    }    
}
