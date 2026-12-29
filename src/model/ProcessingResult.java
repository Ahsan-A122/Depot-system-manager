package model;
/** Immutable outcome of processing one customer. */
public final class ProcessingResult {
    private boolean success;
    private String message;
    private Customer customer;
    private Parcel parcel;
    private double fee;

    private ProcessingResult(boolean success, String message, Customer customer, Parcel parcel, double fee) {
        this.success = success;
        this.message = message;
        this.customer = customer;
        this.parcel = parcel;
        this.fee = fee;
    }

    public static ProcessingResult success(Customer customer, Parcel parcel, double fee) {
        String msg = "Parcel "+parcel.getId()+" collected by "+customer.getName()+", fee £"+String.format(java.util.Locale.ROOT,"%.2f", fee);
        return new ProcessingResult(true, msg, customer, parcel, fee);
    }

    public static ProcessingResult failure(String message) {
        return new ProcessingResult(false, message, null, null, 0.0);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Parcel getParcel() {
        return parcel;
    }

    public double getFee() {
        return fee;
    }
    @Override public String toString() {
        return message;
    }
}
