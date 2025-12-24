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

public abstract class DataLoader {
    
    protected String filename;
    
    public String getFilename()
    {
        return filename;
    }
    
    public abstract ArrayList<String[]> loadData();
    
    public abstract String[] ColumnName();
    
    public ArrayList<String[]> readFile(){
        ArrayList<String[]> rows = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return rows;
        
        try (BufferedReader r = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = r.readLine())!= null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                 for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();
                 rows.add(parts);
            }
        }catch (IOException e) 
        {
        e.printStackTrace();
        }
        return rows;
    }
}

class  ManagerLoader extends DataLoader
{
    { filename = "Manager.txt";}
    
    private final String[] colums = {"ID","Name","Gender","Email","Password"};
    
    public ArrayList<String[]>loadData(){
        
        return readFile();
    }
    
    public String[] ColumnName()
    {
        return colums;
    }
}

class StaffLoader extends DataLoader
{
    { filename = "Staff.txt";}
    
    private final String[] colums = {"ID","Name","Gender","Email","Password"};
    
    public ArrayList<String[]>loadData(){
        
        return readFile();
    }
    
    public String[] ColumnName()
    {
        return colums;
    }
}
class DoctorLoader extends DataLoader
{
    { filename = "Doctor.txt";}
    
    private final String[] colums = {"ID","Name","Gender","Specialism","Email","Password"};
    
    public ArrayList<String[]>loadData(){
        
        return readFile();
    }
    
    public String[] ColumnName()
    {
        return colums;
    }
}
class CustomerLoader extends DataLoader
{
    { filename = "Customer.txt";}
    
    private final String[] colums = {"ID","IC","Name","Gender","Email","Password"};
    
    public ArrayList<String[]>loadData(){
        
        return readFile();
    }
    
    public String[] ColumnName()
    {
        return colums;
    }
}
