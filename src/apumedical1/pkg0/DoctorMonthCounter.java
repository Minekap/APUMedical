/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;
import java.io.*;
import java.util.HashSet;
import java.util.Set;
/**
 *
 * @author ASUS
 */
public class DoctorMonthCounter {
    private static final String appointmentfile= "Appointment.txt";
    private static final String commentfile = "Comment.txt";

    public static int getAppointmentCount(String doctorId, String monthTarget) {
        int count = 0;
        try (BufferedReader r = new BufferedReader(new FileReader(appointmentfile))) {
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
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return count;
    }

    public static int getCommentCount(String doctorId, String monthTarget) {
        // 1) collect appointment IDs for doctor + month
        Set<String> apptIds = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new FileReader(appointmentfile))) {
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
                        apptIds.add(parts[0]); // appointment id at index 0
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 2) count comment rows that link to those appointments AND are about the doctor
        int count = 0;
        try (BufferedReader r = new BufferedReader(new FileReader(commentfile))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();

                // need at least appointment id at [1] and person id at [4]
                if (parts.length > 4) {
                    String apptId = parts[1];
                    String personId = parts[4]; // could be staff (Sxxx) or doctor (Dxxx)

                    if (apptIds.contains(apptId) && doctorId.equals(personId)) {
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return count;
    }
}
