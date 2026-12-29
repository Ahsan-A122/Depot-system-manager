package util;
import model.InvalidParcelDataException;
import model.Customer;
import model.Parcel;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/** Loads parcel and customer records from comma-separated UTF-8-compatible text files. */
public final class DataLoader {
    private DataLoader() {
    }

    public static List<Parcel> loadParcels(String filePath)throws IOException, InvalidParcelDataException {
        List<Parcel> result = new ArrayList<Parcel>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#"))continue;
                String[] f = line.split(",", -1);
                if (f.length != 6)throw new InvalidParcelDataException("Line "+lineNo+" must contain six fields");
                try {
                    result.add(new Parcel(f[0].trim(), Double.parseDouble(f[1].trim()), Double.parseDouble(f[2].trim()), Double.parseDouble(f[3].trim()), Double.parseDouble(f[4].trim()), Integer.parseInt(f[5].trim())));
                }
                catch (NumberFormatException ex) {
                    throw new InvalidParcelDataException("Invalid numeric data on line "+lineNo);
                }
            }
        }
        return result;
    }

    public static List<Customer> loadCustomers(String filePath)throws IOException {
        List<Customer> result = new ArrayList<Customer>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#"))continue;
                String[] f = line.split(",", -1);
                if (f.length != 3)throw new IOException("Line "+lineNo+" must contain three fields");
                try {
                    result.add(new Customer(Integer.parseInt(f[0].trim()), f[1].trim(), f[2].trim()));
                }
                catch (IllegalArgumentException ex) {
                    throw new IOException("Invalid customer data on line "+lineNo, ex);
                }
            }
        }
        return result;
    }
}
