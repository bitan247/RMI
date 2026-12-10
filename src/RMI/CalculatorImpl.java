package RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {

    public CalculatorImpl() throws RemoteException {
        super(); // exports the object
    }

    @Override
    public long add(long a, long b) throws RemoteException { return a + b; }

    @Override
    public long sub(long a, long b) throws RemoteException { return a - b; }

    @Override
    public long mul(long a, long b) throws RemoteException { return a * b; }

    @Override
    public long div(long a, long b) throws RemoteException {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }
}