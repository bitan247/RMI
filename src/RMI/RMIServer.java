package RMI;

import java.rmi.Naming;

public class RMIServer {
    public static void main(String[] args) {
        try {
            Calculator calculator = new CalculatorImpl();
            // Bind to the registry (registry must already be running)
            Naming.rebind("rmi://localhost:1099/CalculatorService", calculator);
            System.out.println("Calculator service is running...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
            e.printStackTrace();
        }
    }
}