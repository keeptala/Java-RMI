import org.junit.jupiter.api.*;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {
    private static Calculator calc;

    @BeforeAll
    public static void setUp() throws Exception {
        // Start RMI registry and server only once
        Registry registry = LocateRegistry.createRegistry(1099);
        CalculatorImplementation calcImpl = new CalculatorImplementation();
        registry.rebind("CalculatorService", calcImpl);

        // Lookup the remote object
        calc = (Calculator) registry.lookup("CalculatorService");
    }

    @Test
    @Order(1)
    public void testPushAndPopSingleClient() throws Exception {
        calc.pushValue(10);
        calc.pushValue(20);
        assertFalse(calc.isEmpty());
        int result = calc.pop();
        assertEquals(20, result);
    }

    @Test
    @Order(2)
    public void testPushOperationMin() throws Exception {
        calc.pushValue(7);
        calc.pushValue(3);
        calc.pushValue(9);
        calc.pushOperation("min");
        int result = calc.pop();
        assertEquals(3, result);
    }

    @Test
    @Order(3)
    public void testPushOperationMax() throws Exception {
        calc.pushValue(7);
        calc.pushValue(3);
        calc.pushValue(9);
        calc.pushOperation("max");
        int result = calc.pop();
        assertEquals(9, result);
    }

    @Test
    @Order(4)
    public void testPushOperationGcd() throws Exception {
        calc.pushValue(12);
        calc.pushValue(18);
        calc.pushOperation("gcd");
        int result = calc.pop();
        assertEquals(6, result);
    }

    @Test
    @Order(5)
    public void testPushOperationLcm() throws Exception {
        calc.pushValue(4);
        calc.pushValue(6);
        calc.pushOperation("lcm");
        int result = calc.pop();
        assertEquals(12, result);
    }

    @Test
    @Order(6)
    public void testDelayPop() throws Exception {
        calc.pushValue(42);
        long start = System.currentTimeMillis();
        int result = calc.delayPop(500); // half second delay
        long elapsed = System.currentTimeMillis() - start;

        assertEquals(42, result);
        assertTrue(elapsed >= 500, "delayPop did not delay long enough");
    }

    @Test
    @Order(7)
    public void testMultipleClients() throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);

        Calculator client1 = (Calculator) registry.lookup("CalculatorService");
        Calculator client2 = (Calculator) registry.lookup("CalculatorService");

        client1.pushValue(15);
        client2.pushValue(25);
        client1.pushOperation("max");

        int result = client1.pop();
        assertEquals(25, result, "Shared stack did not work correctly with multiple clients");
    }
}
