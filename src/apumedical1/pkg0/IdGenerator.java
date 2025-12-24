/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

import java.io.*;

public class IdGenerator {
   
    String Role;
    String id;
    
    
    public IdGenerator(String r)
    {
        this.Role = r;
    }
    public String GetId()
    {
        return id;
    }
    
    public void CalculateId(String filename) {
        String prefix = Prefix();
        int MaxNumber = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String Line;
            while ((Line = reader.readLine()) != null) {
                if (Line.trim().isEmpty()) continue;
                String[] parts = Line.split(",");
                if (parts.length < 1) continue;              
                String existingId = parts[0].trim();         
                if (existingId.startsWith(prefix)) {
                    String number = existingId.substring(prefix.length());
                    try {
                        int realnumber = Integer.parseInt(number);
                        if (realnumber > MaxNumber) MaxNumber = realnumber;
                    } 
                    catch (NumberFormatException ex) {
                    
                }
            }
        }
    } catch (IOException e) {
        System.out.println("File Not FInd");
    }

    int idnumber = MaxNumber + 1;
    if (idnumber > 9999) {           
        throw new RuntimeException("ID limit exceeded");
    }
    id = prefix + digitformat(idnumber);
}

    public static String digitformat(int n) {
        return String.format("%04d", n); 
    }

    
    public String Prefix()
    {
        String prefix = "";
        switch (Role)
        {
            case "manager" -> prefix = "M";
               
            case "staff" -> prefix = "S";
            case "doctor" -> prefix = "D";
            case "customer" -> prefix = "C";
            case "comment" -> prefix = "CO";
            default -> System.out.println("Error");
                
        }
        return prefix;        
    }
    
}

class ManagerId extends IdGenerator{
    public static final String managerfilename = "Manager.txt";
    
    
    public ManagerId()
    {
        super("manager");
    }
    public String Generate()
    {
        CalculateId(managerfilename);
        return GetId();
    }
    
}

class StaffId extends IdGenerator{
    public static final String stafffilename = "Staff.txt";
    
    
    public StaffId()
    {
        super("staff");
    }
    public String Generate()
    {
        CalculateId(stafffilename);
        return GetId();
    }
    
}

class DoctorId extends IdGenerator{
    public static final String doctorfilename = "Doctor.txt";
    
    
    public DoctorId()
    {
        super("doctor");
    }
    public String Generate()
    {
        CalculateId(doctorfilename);
        return GetId();
    }
    
}
class CommentId extends IdGenerator{
    public static final String commentfilename = "Comment.txt";
    
    
    public CommentId()
    {
        super("comment");
    }
    public String Generate()
    {
        CalculateId(commentfilename);
        return GetId();
    }
    
}
