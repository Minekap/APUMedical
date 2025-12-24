/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

import static apumedical1.pkg0.AccountManager.Edit;
import static apumedical1.pkg0.AccountManager.Register;
import static apumedical1.pkg0.AccountManager.doctorfilename;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;
/**
 *
 * @author ASUS
 */
public class AccountManager {
    private String Id;
    private String Name;
    private String Gender;
    private String Email;
    private String Password;
    public static final String managerfilename = "Manager.txt";
    public static final String stafffilename = "Staff.txt";
    public static final String doctorfilename = "Doctor.txt";
    public static final String customerfilename = "Customer.txt";
    public static final String blankfilename = "blank.txt";
    
    public AccountManager(String i , String n , String G , String E , String P)
    {
        this.Id = i ;
        this.Name = n;
        this.Gender = G;
        this.Email = E;
        this.Password = P; 
    }
    
    public String getId()
    {
       return Id;
    }
    public String getName()
    {
        return Name;
    }
    public String getGender()
    {
        return Gender;
    }
    public String getEmail()
    {
        return Email;
    }
    public String getPassword()
    {
        return Password;
    }
    public String toCSV() {
        return String.join(",", Id, Name, Gender, Email, Password);
    }
    
    
   public static String Register(String info, String filename, String Id) {
       try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
           writer.write(info);
           writer.newLine();
           return "Success! New ID = " + Id;
       } catch (IOException e) {
           return "Error " ;
    }
   }
       
    public static String DeletebyId(String filename, String id) {
    File file = new File(filename);       // original file
    File tempFile = new File("temp.txt"); // temporary file

    boolean found = false;

    try (BufferedReader reader = new BufferedReader(new FileReader(file));
         BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

        String line;
        while ((line = reader.readLine()) != null) { // <- correct spelling
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(",");
            String targetId = parts[0].trim();

            if (targetId.equals(id)) {
                found = true;  // skip this line
                continue;
            }

            writer.write(line);
            writer.newLine();
        }
    } catch (IOException e) {
        return "Error: " + e.getMessage();
    }

    // Replace old file with temp file
    if (!file.delete() || !tempFile.renameTo(file)) {
        return "Error updating file";
    }

    return found ? "Deleted successfully" : "ID not found";
}
   public static String Edit(String filename, String id,String Content) {
    File file = new File(filename);       // original file
    File tempFile = new File("temp.txt"); // temporary file

    boolean found = false;

    try (BufferedReader reader = new BufferedReader(new FileReader(file));
         BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

        String line;
        while ((line = reader.readLine()) != null) { // <- correct spelling
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(",");
            String targetId = parts[0].trim();

            if (targetId.equals(id)) {
                found = true;  // skip this line
                writer.write( Content);
            } else {
                 writer.write(line);
            }
            
            writer.newLine();
        }
    } catch (IOException e) {
        return "Error: " + e.getMessage();
    }

    // Replace old file with temp file
    if (!file.delete() || !tempFile.renameTo(file)) {
        return "Error updating file";
    }

    return found ? "Updated successfully" : "ID not found";
} 

    
}
class ManagerRegister extends AccountManager
{   
    public ManagerRegister(String n, String G, String E, String P)
    {   
        // Generate ID first
        ManagerId obj1 = new ManagerId();
        String i = obj1.Generate();

        // Pass real ID to parent constructor
        super(i, n, G, E, P);
    }
    public ManagerRegister(String i,String n, String G, String E, String P)
    {   
        super(i, n, G, E, P);
    }
    
    public String  managerregister()
    {
        String data = toCSV(); // now contains real ID
        String filename = managerfilename;
        return Register(data, filename, getId());
        
    }
    public String managerupdate(String id)
    {
        String data = toCSV();
        String filename = managerfilename;
        return Edit(filename,id,data);
    }
}

class StaffRegister extends AccountManager
{   
    public StaffRegister(String n, String G, String E, String P)
    {   
        
        StaffId obj1 = new StaffId();
        String i = obj1.Generate();

        
        super(i, n, G, E, P);
    }
    public StaffRegister(String i,String n, String G, String E, String P)
    {   
        super(i, n, G, E, P);
    }
    
    
    public String staffregister()
    {
        String data = toCSV(); // now contains real ID
        String filename = stafffilename;
        return Register(data, filename, getId());
         
    }
    public String staffupdate(String id)
    {
        String data = toCSV();
        String filename = stafffilename;
        return Edit(filename,id,data);
    }
}

class DoctorRegister extends AccountManager
{   
    private final String Special;
    private String id;
    public DoctorRegister(String n, String G, String E,String S, String P)
    {   
        
        DoctorId obj1 = new DoctorId();
        String i = obj1.Generate();
        this.Special = S;
        
        super(i, n, G, E, P);
    }
    public DoctorRegister(String id, String n, String G, String E, String S, String P)
    {   
        this.Special = S;
        this.id =id;
        super(id, n, G, E, P);  // Use EXISTING ID
    }
    @Override
    public String toCSV() {
    return String.join(",", getId(), getName(), getGender(), Special, getEmail(), getPassword());
    }

    
    public String doctorregister()
    {
        String data = toCSV(); // now contains real ID
        String filename = doctorfilename;
        return Register(data, filename, getId());
         
    }
    public String doctorupdate()
    {
        String data = toCSV();
        String filename = doctorfilename;
        return Edit(filename,id,data);
    }
    
}
class CustomerRegister extends AccountManager
{   
    private String ic;
    private String id;
    public CustomerRegister(String id, String IC , String n, String G, String E, String P)
    {   
        this.ic = IC;
        this.id =id;
        super(id, n, G, E, P);  
    }
    @Override
    public String toCSV() {
    return String.join(",", getId(), ic,getName(), getGender(), getEmail(), getPassword());
    }

    
    public String customerregister()
    {
        String data = toCSV(); // now contains real ID
        String filename = customerfilename;
        return Register(data, filename, getId());
         
    }
    public String customerupdate()
    {
        String data = toCSV();
        String filename = customerfilename;
        return Edit(filename,id,data);
    }
    
}

     
     

