package model;
import java.util.Objects;
/** Represents a customer waiting in the queue to collect a parcel. */
public class Customer {
    private int sequenceNumber;
    private String name;
    private String parcelId;

    public Customer(int sequenceNumber, String name, String parcelId) {
        if (sequenceNumber<0) throw new IllegalArgumentException("Sequence number must not be negative");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name must not be blank");
        if (parcelId == null || parcelId.trim().isEmpty()) throw new IllegalArgumentException("Parcel ID must not be blank");
        this.sequenceNumber = sequenceNumber;
        this.name = name.trim();
        this.parcelId = parcelId.trim();
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    public String getName() {
        return name;
    }

    public String getParcelId() {
        return parcelId;
    }
    @Override public boolean equals(Object o) {
        if (this == o)return true;
        if (!(o instanceof Customer))return false;
        Customer c = (Customer)o;
        return sequenceNumber == c.sequenceNumber && Objects.equals(name, c.name) && Objects.equals(parcelId, c.parcelId);
    }
    @Override public int hashCode() {
        return Objects.hash(sequenceNumber, name, parcelId);
    }
    @Override public String toString() {
        return "Customer #"+sequenceNumber+": "+name+" (Parcel "+parcelId+")";
    }
}
