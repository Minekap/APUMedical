package apumedical1.pkg0;
import java.io.*;
import java.util.*;

/**
 *
 * @author cheng
 */
public class CustomerFileHandler {
    private static final String FILE_NAME = "Customer.txt";

    // Ensure file exists
    static {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                file.createNewFile(); // create empty Customer.txt
                System.out.println("Customer.txt created!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Customer> readCustomers() {
        List<Customer> customers = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int lineNo = 0;
            while ((line = br.readLine()) != null) {
                lineNo++;
                if (line == null) continue;
                line = line.trim();
                if (line.isEmpty()) {
                    continue; // skip blank lines
                }

                // Remove BOM if present
                if (line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }

                // Preserve trailing empty fields
                String[] data = line.split(",", -1);

                // If fewer than 6 fields, pad with empty strings (so searches / loads still work)
                if (data.length < 6) {
                    String[] padded = new String[6];
                    for (int i = 0; i < 6; i++) {
                        if (i < data.length && data[i] != null) padded[i] = data[i].trim();
                        else padded[i] = "";
                    }
                    System.err.println("Warning: malformed line " + lineNo + " (padded): \"" + line + "\"");
                    data = padded;
                } else {
                    // trim the first 6 fields to remove accidental spaces
                    for (int i = 0; i < 6; i++) {
                        if (data[i] != null) data[i] = data[i].trim();
                        else data[i] = "";
                    }
                }

                // Create customer (same field order as before)
                customers.add(new Customer(
                        data[0], data[1], data[2], data[3], data[4], data[5]
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return customers;
    }

    public static void writeCustomers(List<Customer> customers) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Customer c : customers) {
                // write consistent CSV order (id, ic, name, gender, email, password)
                bw.write(c.getCustomer_id() + "," + c.getCustomer_ic() + "," +
                         c.getCustomer_name() + "," + c.getCustomer_gender() + "," +
                         c.getCustomer_email() + "," + c.getCustomer_password());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //generate next id
    public static String generateNextID(List<Customer> customers){
        int max = 0;
        for (Customer c : customers){
            String id = c.getCustomer_id();
            if (id == null) continue;
            id = id.trim();
            if (!id.startsWith("C")) continue;
            try {
                int num = Integer.parseInt(id.substring(1)); // remove "C"
                if (num > max){
                    max = num;
                }
            } catch (NumberFormatException ex) {
                System.err.println("Ignoring malformed ID: " + id);
            }
        }

        int next = max + 1;
        return String.format("C%04d", next);

    }

    public static void deleteCustomer(String CustomerId){
        List<Customer> customers = readCustomers();
        List<Customer> updated = new ArrayList<>();

        // keep only customers who are NOT the one to delete
        for (Customer c : customers) {
            if (!c.getCustomer_id().equals(CustomerId)) {
                updated.add(c);
            }
        }

        // rewrite file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Customer c : updated) {
                bw.write(c.getCustomer_id() + "," + c.getCustomer_ic() + "," +
                         c.getCustomer_name() + "," + c.getCustomer_gender() + "," +
                         c.getCustomer_email() + "," + c.getCustomer_password());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
