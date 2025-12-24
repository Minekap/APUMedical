/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author ASUS
 */
import java.io.*;
import java.util.*;
public class DoctorPaymentHelper {
    private static final String APPT_FILE = "Appointment.txt";
    private static final String PAY_FILE = "Payment.txt";

    // Get payment rows for given doctor and month
    public static List<String[]> getPayments(String doctorId, String monthTarget) {
        Set<String> apptIds = new HashSet<>();

        // Step 1: Collect appointment IDs for doctor + month
        try (BufferedReader r = new BufferedReader(new FileReader(APPT_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();

                if (parts.length > 7) {
                    String rowDoctor = parts[5];
                    String dateField = parts[7];
                    String[] dateParts = dateField.split("-");
                    String month = (dateParts.length >= 2) ? dateParts[1].trim() : "";

                    if (doctorId.equals(rowDoctor) && month.equals(monthTarget)) {
                        apptIds.add(parts[0]); // appointmentId
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Step 2: Read payment.txt and match appointment IDs
        List<String[]> payments = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(PAY_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();

                if (parts.length > 2) {
                    String apptId = parts[1];
                    if (apptIds.contains(apptId)) {
                        payments.add(parts);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // Calculate total revenue for doctor + month
    public static double getTotalRevenue(String doctorId, String monthTarget) {
        List<String[]> payments = getPayments(doctorId, monthTarget);
        double total = 0.0;
        for (String[] row : payments) {
            try {
                total += Double.parseDouble(row[3]); // amount
            } catch (NumberFormatException e) {
                // skip invalid numbers
            }
        }
        return total;
    }
}
