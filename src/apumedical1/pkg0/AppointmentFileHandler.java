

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
public class AppointmentFileHandler {
    private static final String FILE_NAME = "Appointment.txt";
    
    //read all appointsment from file
    public static List<Appointment> readAppointments(){
        List<Appointment> appointments = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()){
            return appointments;
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
           while ((line = br.readLine()) !=null){
               String[] data = line.split(",");
               if (data.length ==8){
                   String appointmentId = data[0].trim();
                   String staffId = data[1].trim();
                   String customerId = data[2].trim();
                   String customerName = data[3].trim();
                   String specialism = data[4].trim();
                   String doctorId = data[5].trim();
                   String doctorName = data[6].trim();
                   String date = data[7].trim();
                   
                   appointments.add(new Appointment(
                           appointmentId, staffId, customerId, customerName, specialism, doctorId, doctorName, date
                   ));
               }
           } 
           
        } catch (IOException e){
            e.printStackTrace();
        }
        
        return appointments;
    }
    
    //write all appointments to file
    public static void writeAppointments(List<Appointment> appointments){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))){
            for (Appointment a: appointments){
                bw.write(a.toFileString());
                bw.newLine();
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    
    //generate next id
    public static String getNextAppointmentId(List<Appointment> appointments) {
        int maxId = 0;

        for (Appointment a : appointments) {
            String idNum = a.getID().substring(1); // remove 'A'
            int num = Integer.parseInt(idNum);
            if (num > maxId) {
                maxId = num;
            }
        }

        // increment maxId
        int nextId = maxId + 1;
        return String.format("A%04d", nextId);
    }
    
}
