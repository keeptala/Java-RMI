import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Calculator calc = (Calculator) registry.lookup("CalculatorService");

            // Example test
            calc.pushValue(10);
            calc.pushValue(18);
            calc.pushOperation("gcd");
            System.out.println("GCD: " + calc.pop());

            calc.pushValue(4);
            calc.pushValue(5);
            calc.pushOperation("lcm");
            System.out.println("LCM: " + calc.pop());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
