package model;
/** Processes customers and calculates parcel collection fees. */
public class Worker {
    private String name;

    public Worker(String name) {
        if (name == null || name.trim().isEmpty())throw new IllegalArgumentException("Worker name must not be blank");
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public double calculateFee(Parcel parcel) {
        if (parcel == null)throw new IllegalArgumentException("Parcel must not be null");
        double fee = parcel.getWeight()*0.5+parcel.getVolume()*0.1+parcel.getDaysInDepot()*0.2;
        if (parcel.getId().startsWith("X"))fee *= 0.9;
        return Math.round(fee*100.0)/100.0;
    }

    public ProcessingResult processNextCustomer(CustomerQueue queue, ParcelMap parcels) {
        if (queue == null || parcels == null)throw new IllegalArgumentException("Queue and parcel map must not be null");
        Customer customer = queue.dequeue();
        if (customer == null)return ProcessingResult.failure("No customer in queue to process");
        Parcel parcel = parcels.getParcel(customer.getParcelId());
        if (parcel == null) {
            Log.getInstance().logEvent("Parcel "+customer.getParcelId()+" not found for customer "+customer.getName());
            return ProcessingResult.failure("Parcel "+customer.getParcelId()+" not found for customer "+customer.getName());
        }
        if (parcel.isCollected()) {
            Log.getInstance().logEvent("Parcel "+parcel.getId()+" already collected");
            return ProcessingResult.failure("Parcel "+parcel.getId()+" already collected");
        }
        double fee = calculateFee(parcel);
        parcel.setCollected(true);
        Log.getInstance().logEvent("Parcel "+parcel.getId()+" collected by "+customer.getName()+", fee £"+fee);
        return ProcessingResult.success(customer, parcel, fee);
    }
}
