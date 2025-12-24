/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cheng
 */
public class ChargeFileHandler {
    private static final String FILE_NAME = "Charge.txt";

    // Read all charges
    public static List<String[]> readCharges() {
        List<String[]> charges = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    charges.add(parts);  // [appointment_id, doctor_id, amount]
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return charges;
    }

    // Get amount by appointment id
    public static double getAmountByAppointmentId(String appointmentId) {
        List<String[]> charges = readCharges();
        for (String[] charge : charges) {
            if (charge[0].equals(appointmentId)) {
                try {
                    return Double.parseDouble(charge[2]); // convert amount to double
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    return 0.0;
                }
            }
        }
        return 0.0; // not found
    }
}
