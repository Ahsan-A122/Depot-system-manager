package util;
import model.Parcel;
import model.ParcelMap;
import model.Worker;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
/** Writes the end-of-day depot report. */
public final class ReportWriter {
    private ReportWriter() {
    }

    public static void writeReport(String filePath, ParcelMap parcelMap)throws IOException {
        if (parcelMap == null)throw new IllegalArgumentException("Parcel map must not be null");
        List<Parcel> all = parcelMap.getAllParcels();
        int collected = 0;
        double totalFees = 0.0;
        Worker worker = new Worker("Report");
        try(PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            out.println("=== END OF DAY REPORT ===");
            out.println("COLLECTED PARCELS:");
            boolean any = false;
            for (Parcel p:all)if (p.isCollected()) {
                any = true;
                collected++;
                double fee = worker.calculateFee(p);
                totalFees += fee;
                out.println(p.getId()+" - £"+String.format(java.util.Locale.ROOT,"%.2f", fee));
            }
            if (!any)out.println("(none)");
            out.println();
            out.println("UNCOLLECTED PARCELS:");
            any = false;
            for (Parcel p:all)if (!p.isCollected()) {
                any = true;
                out.println(p.getId()+" - weight: "+p.getWeight()+", dimensions: "+p.getLength()+"x"+p.getWidth()+"x"+p.getHeight()+", days in depot: "+p.getDaysInDepot());
            }
            if (!any)out.println("(none)");
            out.println();
            out.println("SUMMARY:");
            out.println("Total parcels: "+all.size());
            out.println("Collected: "+collected);
            out.println("Uncollected: "+(all.size()-collected));
            out.println("Total fees collected: £"+String.format(java.util.Locale.ROOT,"%.2f", totalFees));
            if (out.checkError())throw new IOException("Unable to write report");
        }
    }
}
