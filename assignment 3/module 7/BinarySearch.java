public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int target = 5;

        System.out.println("Iterative Result: " + iterativeSearch(arr, target));
        System.out.println("Recursive Result: " + recursiveSearch(arr, target, 0, arr.length - 1));
    }

    static int iterativeSearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target)
                return mid;
            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    static int recursiveSearch(int[] arr, int target, int low, int high) {
        if (low > high)
            return -1;
        int mid = (low + high) / 2;
        if (arr[mid] == target)
            return mid;
        if (arr[mid] < target)
            return recursiveSearch(arr, target, mid + 1, high);
        return recursiveSearch(arr, target, low, mid - 1);
    }
}
