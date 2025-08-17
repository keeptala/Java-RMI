import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Stack;

public class CalculatorImplementation extends UnicastRemoteObject implements Calculator {
    private final Stack<Integer> stack;

    public CalculatorImplementation() throws RemoteException {
        stack = new Stack<>();
    }

    @Override
    public synchronized void pushValue(int val) throws RemoteException {
        stack.push(val);
        System.out.println("val pushed: " + val);
    }

    @Override
    public synchronized void pushOperation(String operator) throws RemoteException {
        if (stack.isEmpty()) return;

        int result = stack.pop();

        while (!stack.isEmpty()) {
            int next = stack.pop();
            switch (operator.toLowerCase()) {
                case "min":
                    result = Math.min(result, next);
                    break;
                case "max":
                    result = Math.max(result, next);
                    break;
                case "gcd":
                    result = gcd(result, next);
                    break;
                case "lcm":
                    result = lcm(result, next);
                    break;
                default:
                    throw new RemoteException("Unknown operator: " + operator);
            }
        }
        stack.push(result);
        System.out.println("Operation " + operator + " performed. Result pushed: " + result);
    }

    @Override
    public synchronized int pop() throws RemoteException {
        if (stack.isEmpty()) throw new RemoteException("Stack is empty!");
        int val = stack.pop();
        System.out.println("Value popped: " + val);
        return val;
    }

    @Override
    public synchronized boolean isEmpty() throws RemoteException {
        return stack.isEmpty();
    }

    @Override
    public synchronized int delayPop(int millis) throws RemoteException {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RemoteException("Interrupted during delayPop", e);
        }
        return pop();
    }

    // Helper: GCD
    private int gcd(int a, int b) {
        return (b == 0) ? a : gcd(b, a % b);
    }

    // Helper: LCM
    private int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
