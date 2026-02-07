public class Calculator {

    // add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // multiply two integers
    public static int multiply(int a, int b) {
        return a * b;
    }

    // square an integer
    public static int square(int a) {
        return multiply(a, a);
    }

    public static void main(String[] args) {

        // Expression 1: (3 * 4 + 5 * 7)^2
        int part1 = add(multiply(3, 4), multiply(5, 7));
        int result1 = square(part1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int left = square(add(4, 7));
        int right = square(add(8, 3));
        int result2 = add(left, right);

        // Output results
        System.out.println("Result of (3 * 4 + 5 * 7)^2 = " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}
