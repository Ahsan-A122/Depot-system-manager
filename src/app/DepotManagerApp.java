package app;
import controller.DepotController;
import model.CustomerQueue;
import model.Log;
import model.ParcelMap;
import model.Worker;
import view.DepotManagerFrame;
import javax.swing.*;
/** Application entry point. */
public class DepotManagerApp {
    public static void main(String[] args) {
        final ParcelMap parcels = new ParcelMap();
        final CustomerQueue queue = new CustomerQueue();
        final Worker worker = new Worker("Depot Worker");
        final DepotController controller = new DepotController(parcels, queue, worker);
        try {
            controller.loadParcelsFromFile("data/parcels.txt");
        }
        catch (Exception ex) {
            System.err.println("Warning: could not load parcels: "+ex.getMessage());
            Log.getInstance().logEvent("Parcel loading failed: "+ex.getMessage());
        }
        try {
            controller.loadCustomersFromFile("data/customers.txt");
        }
        catch (Exception ex) {
            System.err.println("Warning: could not load customers: "+ex.getMessage());
            Log.getInstance().logEvent("Customer loading failed: "+ex.getMessage());
        }
        SwingUtilities.invokeLater(new Runnable(){public void run(){DepotManagerFrame frame = new DepotManagerFrame(controller);frame.setVisible(true);}});
    }
}
