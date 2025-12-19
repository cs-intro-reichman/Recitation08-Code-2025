public class PizzaPlace {
    private static int cashier = 100;
    public static void sellPizza() {
        System.out.println("Thank you for your purchase!");
        updateBalance(50);
    }
    private static void updateBalance(int amount) {
        cashier += amount;
    }
}
