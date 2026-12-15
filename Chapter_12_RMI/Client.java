
import java.rmi.*;
import java.rmi.registry.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        try {

            // Connect to RMI registry
            Registry rgsty = LocateRegistry.getRegistry(
                "localhost", 1888
            );

            // Lookup remote object
            Rem remObj = (Rem) rgsty.lookup("Rem");

            // Call remote methods
            int sum = remObj.addNum(a, b);
            int diff = remObj.subNum(a, b);

            System.out.println(
                "\n=== Result from Remote Method Invocation ==="
            );

            System.out.println("Sum = " + sum);
            System.out.println("Diff = " + diff);

        }
        catch (Exception e) {

            System.out.println("Client Exception: " + e.getMessage());

            e.printStackTrace();
        }
        finally {
            sc.close();
        }
    }
}
