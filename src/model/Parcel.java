package model;
import java.util.Objects;
import java.util.regex.Pattern;
/** Represents a single parcel held at the depot. */
public class Parcel {
    private static final Pattern ID_PATTERN = Pattern.compile("^[CX][0-9]{2,3}$");
    private String id;
    private double weight, length, width, height;
    private int daysInDepot;
    private boolean collected;

    public Parcel(String id, double weight, double length, double width, double height, int daysInDepot)throws InvalidParcelDataException {
        if (id == null || !ID_PATTERN.matcher(id.trim()).matches())throw new InvalidParcelDataException("Invalid parcel ID");
        if (!Double.isFinite(weight) || weight <= 0)throw new InvalidParcelDataException("Weight must be positive");
        if (!Double.isFinite(length) || length <= 0 || !Double.isFinite(width) || width <= 0 || !Double.isFinite(height) || height <= 0)throw new InvalidParcelDataException("Dimensions must be positive");
        if (daysInDepot<0)throw new InvalidParcelDataException("Days in depot must not be negative");
        this.id = id.trim();
        this.weight = weight;
        this.length = length;
        this.width = width;
        this.height = height;
        this.daysInDepot = daysInDepot;
        this.collected = false;
    }

    public String getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public int getDaysInDepot() {
        return daysInDepot;
    }

    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    public double getVolume() {
        return length*width*height;
    }
    @Override public boolean equals(Object o) {
        if (this == o)return true;
        if (!(o instanceof Parcel))return false;
        return Objects.equals(id, ((Parcel)o).id);
    }
    @Override public int hashCode() {
        return Objects.hash(id);
    }
    @Override public String toString() {
        return "Parcel "+id+" | weight="+weight+" | dimensions="+length+"x"+width+"x"+height+" | days in depot="+daysInDepot+" | collected="+collected;
    }
}
