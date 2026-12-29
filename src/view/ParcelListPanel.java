package view;
import model.Parcel;
import model.ParcelMap;
import javax.swing.*;
import java.awt.*;
import java.util.List;
/** Displays parcels awaiting collection. */
public class ParcelListPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<String>();

    private final JList<String> parcelList = new JList<String>(listModel);

    public ParcelListPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Parcels Awaiting Collection"));
        add(new JScrollPane(parcelList), BorderLayout.CENTER);
    }

    public void refresh(ParcelMap parcelMap) {
        listModel.clear();
        if (parcelMap == null)return;
        List<Parcel> parcels = parcelMap.getUncollectedSortedByDaysInDepot();
        for (Parcel p:parcels)listModel.addElement(p.getId()+" | "+p.getWeight()+" kg | "+p.getDaysInDepot()+" days in depot");
    }
}
