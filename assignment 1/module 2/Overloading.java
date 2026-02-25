public class Overloading {
    public static void main(String[] args) {
        add(10, 20);
        add(10, 20, 30);
    }
    
    public static void add(int a, int b) {
        System.out.println("Sum of two: " + (a + b));
    }
    
    public static void add(int a, int b, int c) {
        System.out.println("Sum of three: " + (a + b + c));
    }
}
