/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author cheng
 */
public class StaffFileHandler {
    private static final String FILE_NAME = "Staff.txt";

    // Read staff from file
    public static List<Staff> readStaff() {
        List<Staff> staffList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) { 
                    String id = parts[0];
                    String name = parts[1];
                    String gender = parts[2];
                    String email = parts[3];
                    String password = parts[4];
                    staffList.add(new Staff(id, name, gender, email, password));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return staffList;
    }

    // Write staff to file
    public static void writeStaff(List<Staff> staffList) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Staff s : staffList) {
                bw.write(s.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
