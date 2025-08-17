import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    // Push a value onto the stack
    void pushValue(int val) throws RemoteException;

    // Push an operation onto the stack ("min", "max", "lcm", "gcd")
    void pushOperation(String operator) throws RemoteException;

    // Pop the top value from the stack
    int pop() throws RemoteException;

    // Check if stack is empty
    boolean isEmpty() throws RemoteException;

    // Pop with a delay in milliseconds
    int delayPop(int millis) throws RemoteException;
}
