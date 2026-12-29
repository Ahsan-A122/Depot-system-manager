package controller;
import model.InvalidParcelDataException;
import model.Customer;
import model.CustomerQueue;
import model.Log;
import model.Parcel;
import model.ParcelMap;
import model.ProcessingResult;
import model.Worker;
import util.DataLoader;
import util.ReportWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/** MVC controller coordinating model operations and notifying observers. */
public class DepotController {
    public interface DepotListener {
        void onDepotUpdated();
    }
    private ParcelMap parcelMap;
    private CustomerQueue customerQueue;
    private Worker worker;

    private final List<DepotListener> listeners = new ArrayList<DepotListener>();

    public DepotController(ParcelMap parcelMap, CustomerQueue customerQueue, Worker worker) {
        if (parcelMap == null || customerQueue == null || worker == null)throw new IllegalArgumentException("Model objects must not be null");
        this.parcelMap = parcelMap;
        this.customerQueue = customerQueue;
        this.worker = worker;
    }

    public void addListener(DepotListener listener) {
        if (listener != null && !listeners.contains(listener))listeners.add(listener);
    }

    public void removeListener(DepotListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        List<DepotListener> copy = new ArrayList<DepotListener>(listeners);
        for (DepotListener listener:copy)listener.onDepotUpdated();
    }

    public ParcelMap getParcelMap() {
        return parcelMap;
    }

    public CustomerQueue getCustomerQueue() {
        return customerQueue;
    }

    public void addParcel(Parcel parcel) {
        parcelMap.addParcel(parcel);
        Log.getInstance().logEvent("Parcel "+parcel.getId()+" added to depot");
        notifyListeners();
    }

    public void addCustomerToQueue(Customer customer) {
        customerQueue.enqueue(customer);
        Log.getInstance().logEvent("Customer "+customer.getName()+" joined the queue");
        notifyListeners();
    }

    public ProcessingResult processNextCustomer() {
        ProcessingResult result = worker.processNextCustomer(customerQueue, parcelMap);
        notifyListeners();
        return result;
    }

    public void loadParcelsFromFile(String filePath)throws IOException, InvalidParcelDataException {
        List<Parcel> loaded = DataLoader.loadParcels(filePath);
        for (Parcel parcel:loaded)parcelMap.addParcel(parcel);
        Log.getInstance().logEvent(loaded.size()+" parcels loaded from "+filePath);
        notifyListeners();
    }

    public void loadCustomersFromFile(String filePath)throws IOException {
        List<Customer> loaded = DataLoader.loadCustomers(filePath);
        for (Customer customer:loaded)customerQueue.enqueue(customer);
        Log.getInstance().logEvent(loaded.size()+" customers loaded from "+filePath);
        notifyListeners();
    }

    public void endDay(String reportFilePath, String logFilePath)throws IOException {
        Log.getInstance().logEvent("End of day report generated");
        ReportWriter.writeReport(reportFilePath, parcelMap);
        Log.getInstance().writeToFile(logFilePath);
    }
}
