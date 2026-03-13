import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        
        Arrays.sort(arr);
        
        int left = 0;
        int right = arr.length - 1;
        
        while (left < right) {
            int currentSum = arr[left] + arr[right];
            if (currentSum == target) {
                System.out.println("Indices with sum " + target + " found.");
                return;
            } else if (currentSum < target) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("No pair found.");
    }
}
