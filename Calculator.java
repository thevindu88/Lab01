public class Calculator {

    // Static method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Static method to multiply two integers
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Static method to square an integer
    public static int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        // Expression 1: (3 * 4 + 5 * 7)^2
        int result1 = square(add(multiply(3, 4), multiply(5, 7)));
        System.out.println("Result of (3 * 4 + 5 * 7)^2 = " + result1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int result2 = add(square(add(4, 7)), square(add(8, 3)));
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}
