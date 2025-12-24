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
import java.util.Arrays;

public class LoadConditionData {
    String target;
    int part;
    
    
    public LoadConditionData(String t, int p)
    {
        
        this.target = t;
        this.part = p;
    }    
 
     public ArrayList<String[]> readFile(String filename){
        ArrayList<String[]> rows = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return rows;
        
        try (BufferedReader r = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = r.readLine())!= null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                 for (int i = 0; i < parts.length; i++)
                 {
                     parts[i] = parts[i].trim();
                 }
                 if (part < parts.length && parts[part].equals(target)) 
                 {
                    rows.add(parts);
                 }
            }
        }catch (IOException e) 
        {
        e.printStackTrace();
        }
        return rows;
    }
}

class DoctoridLoad extends LoadConditionData
{
    private final String filename = "Appointment.txt";
    private String customerId;
    
    public DoctoridLoad(String target, int i)
    {
        super(target,i);
    }
     public DoctoridLoad(String target, int i, String customerId) {
        super(target, i);
        this.customerId = customerId;
    }
    @Override
     public ArrayList<String[]> readFile(String filename) {
        ArrayList<String[]> rows = new ArrayList<>();
        File file = new File(this.filename);
        if (!file.exists()) return rows;

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                boolean mainMatch = (part < parts.length && parts[part].equals(target));

                boolean customerMatch = (customerId == null ||  // if no customer filter, allow all
                                         (parts.length > 2 && parts[2].equalsIgnoreCase(customerId)));

                if (mainMatch && customerMatch) {
                    rows.add(parts);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return rows;
    }
     
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class CustomeridLoad extends LoadConditionData
{
    private final String filename = "Appointment.txt";
    
    public CustomeridLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class DoctorsidLoad extends LoadConditionData
{
    private final String filename = "Doctor.txt";
    
    public DoctorsidLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class MonthLoad extends LoadConditionData {
    private final String filename = "Appointment.txt";

    public MonthLoad(String targetMonth , int part) {
        super(targetMonth, part);
    }

    @Override
    public ArrayList<String[]> readFile(String filename) {
        ArrayList<String[]> rows = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return rows;

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                if (7 < parts.length) {
                    String[] dateParts = parts[part].split("-"); 
                    if (dateParts.length >= 2) {
                        String month = dateParts[1]; 
                        if (month.equals(target)) {
                            rows.add(parts);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }

    public ArrayList<String[]> loadData() {
        return readFile(filename);
    }
}

class NameLoad extends LoadConditionData
{
    private final String filename = "Appointment.txt";
    
    public NameLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}

class FeedbackLoad extends LoadConditionData
{
    private final String filename = "Feedback.txt";
    
    public FeedbackLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         
         return readFile(filename);
     
     }

}
class CommentLoad extends LoadConditionData
{
    private final String filename = "Comment.txt";
    
    public CommentLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class CustomerSearchLoad extends LoadConditionData {
    private final String searchValue;
    private final String filename = "Appointment.txt";

    public CustomerSearchLoad(String customerID, String searchValue) {
        super(customerID, 2); // part=2 → column index for CustomerID
        this.searchValue = searchValue != null ? searchValue.trim() : "";
    }

    @Override
    public ArrayList<String[]> readFile(String filename) {
        ArrayList<String[]> rows = new ArrayList<>();
        File file = new File(this.filename);
        if (!file.exists()) return rows;

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length < 8) continue; // Appointment.txt must have at least 8 columns
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                // 1️⃣ Must match the CustomerID first (column 2)
                boolean isCustomerMatch = parts[2].equalsIgnoreCase(target);

                // 2️⃣ Then check if ANY column matches searchValue (or allow all if searchValue empty)
                boolean isSearchMatch = searchValue.isEmpty();
                if (isCustomerMatch && !searchValue.isEmpty()) {
                    for (String value : parts) {
                        if (value.equalsIgnoreCase(searchValue)) {
                            isSearchMatch = true;
                            break;
                        }
                    }
                }

                // ✅ Only add rows that match both conditions
                if (isCustomerMatch && isSearchMatch) {
                    rows.add(Arrays.copyOf(parts, 8)); // only take the first 8 columns
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return rows;
    }

    public ArrayList<String[]> loadData() {
        return readFile(filename);
    }
}
class DateLoad extends DoctoridLoad
{
    private final String filename = "Appointment.txt";
    
    public DateLoad(String target, int i, String date) {
        super(date, i, target); 
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class StaffidLoad extends LoadConditionData
{
    private final String filename = "Staff.txt";
    
    public StaffidLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}
class PaymentLoad extends LoadConditionData
{
    private final String filename = "Payment.txt";
    
    public PaymentLoad(String target, int i)
    {
        super(target,i);
    }
    
     public ArrayList<String[]>loadData()
     {
         return readFile(filename);
     
     }

}



