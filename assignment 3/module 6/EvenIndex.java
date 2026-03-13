public class EvenIndex {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };

        // Find even numbers and put them in even spots if possible
        // This is a very simple way
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0 && arr[i] % 2 != 0) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] % 2 == 0) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                        break;
                    }
                }
            }
        }

        System.out.println("Modified array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
