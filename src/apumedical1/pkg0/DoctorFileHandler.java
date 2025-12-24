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
public class DoctorFileHandler {
    private static final String FILE_NAME = "Doctor.txt";

    // Read doctors from file
    public static List<Doctor> readDoctors() {
        List<Doctor> doctorList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) { 
                    String id = parts[0];
                    String name = parts[1];
                    String gender = parts[2];
                    String specialism = parts[3];
                    String email = parts[4];
                    String password = parts[5];
                    doctorList.add(new Doctor(id, name, gender, specialism, email, password));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return doctorList;
    }

    // Write doctors to file
    public static void writeDoctors(List<Doctor> doctorList) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Doctor d : doctorList) {
                bw.write(d.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //find doctor name by specialism
    public static String findDoctorNameBySpecialism(String doctorName, String specialism) {
    List<Doctor> doctors = readDoctors();
    for (Doctor d : doctors) {
        if (doctorName.equals(d.getDoctor_name()) && specialism.equals(d.getSpecialism())) {
            // If your Doctor extends Record and getId() returns doctor_id:
            return d.getID();
            // or return d.getDoctor_id();
        }
    }
    return null; // not found
}
}
