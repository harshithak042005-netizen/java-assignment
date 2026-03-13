public class FirstLastOccurrence {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 2, 3, 4, 5 };
        int x = 2;

        int first = findFirst(arr, x);
        int last = findLast(arr, x);

        System.out.println("First occurrence: " + first);
        System.out.println("Last occurrence: " + last);
    }

    static int findFirst(int[] arr, int x) {
        int low = 0, high = arr.length - 1, res = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                res = mid;
                high = mid - 1;
            } else if (arr[mid] < x)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return res;
    }

    static int findLast(int[] arr, int x) {
        int low = 0, high = arr.length - 1, res = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                res = mid;
                low = mid + 1;
            } else if (arr[mid] < x)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return res;
    }
}
