import java.util.Scanner;

public class Kadane {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        
        int max_so_far = arr[0];
        int current_max = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > current_max + arr[i]) {
                current_max = arr[i];
            } else {
                current_max = current_max + arr[i];
            }
            
            if (current_max > max_so_far) {
                max_so_far = current_max;
            }
        }
        
        System.out.println("Maximum subarray sum is: " + max_so_far);
    }
}
