import java.util.*;

public class SpanofArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter element at position[" + i + "]: ");
            arr[i] = sc.nextInt();
        }
        
        int max = arr[0];
        int min = arr[0];
        for(int i = 1;i < arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
            }
            if(min > arr[i]){
                min = arr[i];
            }
        }
        int span = max - min;
        System.out.println(span);
        sc.close();
    }    
}
