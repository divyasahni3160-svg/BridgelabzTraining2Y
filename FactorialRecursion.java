public class FactorialRecursion {

    public static long factorial(int n) {
        // Base case: stops recursion when n is 0 or 1
        if (n == 0 || n == 1) {
            return 1;
        }
        // Recursive case: reduces problem size from n to n - 1
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        long result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}
