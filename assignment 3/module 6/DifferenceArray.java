public class DifferenceArray {
    public static void main(String[] args) {
        int[] arr = {10, 10, 10, 10, 10};
        int n = arr.length;
        int[] diff = new int[n + 1];
        
        // Update range [1, 3] by adding 5
        int l = 1, r = 3, val = 5;
        diff[l] = diff[l] + val;
        diff[r + 1] = diff[r + 1] - val;
        
        // Apply updates
        int current = 0;
        for (int i = 0; i < n; i++) {
            current = current + diff[i];
            arr[i] = arr[i] + current;
        }
        
        System.out.println("Array after update:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
