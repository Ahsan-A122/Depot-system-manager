package model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Stores parcels keyed by ID, preserving insertion order. */
public class ParcelMap {
    private final Map<String, Parcel> parcels = new LinkedHashMap<>();

    public void addParcel(Parcel parcel) {
        if (parcel == null)throw new IllegalArgumentException("Parcel must not be null");
        parcels.put(parcel.getId(), parcel);
    }

    public Parcel getParcel(String id) {
        return parcels.get(id);
    }

    public boolean containsParcel(String id) {
        return parcels.containsKey(id);
    }

    public Parcel removeParcel(String id) {
        return parcels.remove(id);
    }

    public int size() {
        return parcels.size();
    }

    public List<Parcel> getAllParcels() {
        return Collections.unmodifiableList(new ArrayList<Parcel>(parcels.values()));
    }

    public List<Parcel> getUncollectedParcels() {
        List<Parcel> result = new ArrayList<Parcel>();
        for (Parcel p:parcels.values())if (!p.isCollected())result.add(p);
        return result;
    }

    public List<Parcel> getUncollectedSortedByDaysInDepot() {
        List<Parcel> result = getUncollectedParcels();
        for (int i = 1;i<result.size();i++) {
            Parcel current = result.get(i);
            int j = i-1;
            while (j >= 0 && result.get(j).getDaysInDepot()<current.getDaysInDepot()) {
                result.set(j+1, result.get(j));
                j--;
            }
            result.set(j+1, current);
        }
        return result;
    }
}
