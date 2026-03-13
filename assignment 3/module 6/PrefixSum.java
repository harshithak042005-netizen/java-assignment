public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int n = arr.length;
        int[] prefix = new int[n];
        
        prefix[0] = arr[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        
        // Example query: sum from index 1 to 3
        int start = 1;
        int end = 3;
        int sum;
        
        if (start == 0) {
            sum = prefix[end];
        } else {
            sum = prefix[end] - prefix[start - 1];
        }
        
        System.out.println("Sum of range [1, 3] is: " + sum);
    }
}
