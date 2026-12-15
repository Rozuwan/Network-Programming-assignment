
import java.rmi.*;
import java.rmi.server.*;

public class Rem_impt extends UnicastRemoteObject implements Rem {

    public Rem_impt() throws RemoteException {
        super();
    }

    @Override
    public int addNum(int a, int b) throws RemoteException {
        return a + b;
    }

    @Override
    public int subNum(int a, int b) throws RemoteException {
        return a - b;
    }
}
