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
import java.util.ArrayList;

import java.util.HashSet;
public class StatusLoad {
    private final String appointmentFile = "Appointment.txt";
    private final String paymentFile = "Payment.txt";
    private final String targetStatus; // "Paid" or "Unpaid"

    public StatusLoad(String status) {
        this.targetStatus = status;
    }
    public String getafile()
    {
        return appointmentFile;
    }
    public String getpfile()
    {
        return paymentFile;
    }
    public String getStatus()
    {
        return targetStatus;
    }
    public ArrayList<String[]> loadData() {
        ArrayList<String[]> rows = new ArrayList<>();
        HashSet<String> paymentIds = new HashSet<>();
        File payFile = new File(getpfile());
        if (payFile.exists()) {
            try (BufferedReader r = new BufferedReader(new FileReader(payFile))) {
                String line;
                while ((line = r.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length > 2) {
                        paymentIds.add(parts[1].trim());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        
        File appFile = new File(getafile());
        if (!appFile.exists()) return rows;

        try (BufferedReader r = new BufferedReader(new FileReader(appFile))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length > 0) {
                    String id = parts[0].trim();
                    boolean isPaid = paymentIds.contains(id);

                    if ("Paid".equalsIgnoreCase(getStatus()) && isPaid) {
                        rows.add(parts);
                    } else if ("Unpaid".equalsIgnoreCase(getStatus()) && !isPaid) {
                        rows.add(parts);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return rows;
    }
}
