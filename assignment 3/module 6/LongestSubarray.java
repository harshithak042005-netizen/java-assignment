public class LongestSubarray {
    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, 9};
        int k = 15;
        int maxLength = 0;
        
        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;
            for (int j = i; j < arr.length; j++) {
                currentSum = currentSum + arr[j];
                if (currentSum == k) {
                    if (j - i + 1 > maxLength) {
                        maxLength = j - i + 1;
                    }
                }
            }
        }
        
        System.out.println("Longest subarray length: " + maxLength);
    }
}
