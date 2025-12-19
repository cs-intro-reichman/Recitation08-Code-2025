public class Power {
    public static double badPower(double base, int exp) {
        if (base == 0 || base == 1) {
            return base;
        }
        if (exp == 0) {
            return 1;
        }
        return base * badPower(base, exp - 1);
    }

    public static double pow(double base, int exp) {
        if (base == 0 || base == 1) {
             return base;
        }
        if (exp < 0) {
             return pow(1 / base, exp * (-1));
        }
        if (exp == 0) {
             return 1;
        }
        return base * pow(base, exp - 1);	
    }
    
    public static void main(String[] args) {
        double base = 2.0;
        int exponent = 3;
        System.out.println(base + " raised to the power of " + exponent + " is: " + pow(base, exponent));
    }
}
