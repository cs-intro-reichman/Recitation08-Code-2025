public class Fibo {
    public static int badFibo(int n) {
        if (n == 0) {
            return 0;
        }

        return badFibo(n - 1) + badFibo(n - 2);
    }

    public static int fibonacci(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        int number = 6;
        System.out.println("Fibonacci of " + number + " is: " + fibonacci(number));
    }
}
