public class Factorial {
    public static long factorialIterative(int n) {
        if (n <= -1) {
            return -1;
        } 
        if (n <= 1) {
            return 1;
        } 
        long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }
    public static long factorial(int n) {
        if (n <= -1) {
            return -1; 
        } 
        if (n <= 1) {
            return 1;
        } 
        long res = n * factorial(n - 1);
        return res;
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + " is: " + factorial(number));
    }
}
