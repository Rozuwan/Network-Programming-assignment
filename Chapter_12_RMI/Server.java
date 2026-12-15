
import java.rmi.*;
import java.rmi.registry.*;

public class Server {

    public static void main(String[] args) {

        try {

            // Create remote object
            Rem_impt locobj = new Rem_impt();

            // Create RMI registry
            Registry rgsty = LocateRegistry.createRegistry(1888);

            // Register remote object
            rgsty.rebind("Rem", locobj);

            System.out.println(
                "RMI Server is running and object is registered..."
            );

        }
        catch (RemoteException re) {

            System.out.println("Server Exception: " + re.getMessage());

            re.printStackTrace();
        }
    }
}
