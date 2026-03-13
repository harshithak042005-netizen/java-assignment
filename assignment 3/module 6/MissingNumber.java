public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5, 6 };
        int n = 6;

        int totalSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum = actualSum + arr[i];
        }

        int missing = totalSum - actualSum;
        System.out.println("The missing number is: " + missing);
    }
}
