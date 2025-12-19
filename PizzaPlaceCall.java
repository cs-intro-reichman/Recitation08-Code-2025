public class PizzaPlaceCall {
    public static void main(String[] args) {
        PizzaPlace.sellPizza();
        // PizzaPlace.updateBalance(-100000); // This line would cause a compilation error because updateBalance is private
        // PizzaPlace.cashier += 500; // This line would also cause a compilation error because cashier is private
    }
}
