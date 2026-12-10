package RMI;

import java.rmi.Naming;

public class RMIClient {
    public static void main(String[] args) {
        try {
            // Look up the remote object by name
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost:1099/CalculatorService");

            System.out.println("add: " + calc.add(10, 5));
            System.out.println("sub: " + calc.sub(10, 5));
            System.out.println("mul: " + calc.mul(10, 5));
            System.out.println("div: " + calc.div(10, 5));

        } catch (Exception e) {
            System.out.println("Client error: " + e);
            e.printStackTrace();
        }
    }
}