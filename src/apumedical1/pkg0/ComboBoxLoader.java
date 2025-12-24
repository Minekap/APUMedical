/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package apumedical1.pkg0;
import javax.swing.*;
import java.io.*;
import java.text.DateFormatSymbols;
import java.util.*;
/**
 *
 * @author ASUS
 */
public class ComboBoxLoader {
    protected String filename;
    public ComboBoxLoader (String f)
    {
        this.filename = f;
    }
    public List<String> loadData()
    {
        return readAllLines(filename);
    }
    
    public List<String>readAllLines(String part)
    {
        List<String> lines = new ArrayList<>();
        File file = new File(part);
        if (!file.exists())
        {
            System.out.println("File not Find" + part);
            return lines;
        }
        try (BufferedReader r = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = r.readLine())!= null) {
                lines.add(line.trim());
            }
        }catch (IOException ex) {
            System.err.println("Error reading file: " + part);
            ex.printStackTrace();
        }
        return lines;
    }
}

class DoctorIdLoader extends ComboBoxLoader
{

    public DoctorIdLoader(String f) {
        super(f);
    }
    
    public List<String> loadData()
    {
        List<String> raw = super.loadData();
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        for(String line : raw)
        {
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length > 0)
            {
                String id = parts[0].trim();
                if (id.startsWith("D"))
                {
                    ids.add(id);
                }
            }
        }
        return new ArrayList<>(ids);
    }

}
class StaffIdLoader extends ComboBoxLoader
{

    public StaffIdLoader(String f) {
        super(f);
    }
    
    public List<String> loadData()
    {
        List<String> raw = super.loadData();
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        for(String line : raw)
        {
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length > 0)
            {
                String id = parts[0].trim();
                if (id.startsWith("S"))
                {
                    ids.add(id);
                }
            }
        }
        return new ArrayList<>(ids);
    }

}
class CustomerIdLoader extends ComboBoxLoader
{

    public CustomerIdLoader(String f) {
        super(f);
    }
    
    public List<String> loadData()
    {
        List<String> raw = super.loadData();
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        for(String line : raw)
        {
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length > 0)
            {
                String id = parts[0].trim();
                if (id.startsWith("C"))
                {
                    ids.add(id);
                }
            }
        }
        return new ArrayList<>(ids);
    }

}
class AppointmentIdLoader extends ComboBoxLoader
{

    public AppointmentIdLoader(String f) {
        super(f);
    }
    
    public List<String> loadData()
    {
        List<String> raw = super.loadData();
        LinkedHashSet<String> ids = new LinkedHashSet<>();
        for(String line : raw)
        {
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length > 0)
            {
                String id = parts[0].trim();
                if (id.startsWith("A"))
                {
                    ids.add(id);
                }
            }
        }
        return new ArrayList<>(ids);
    }

}
class DateLoader extends ComboBoxLoader {

    public DateLoader(String f) {
        super(f);
    }
    
    @Override
    public List<String> loadData() {
        List<String> raw = super.loadData();
        LinkedHashSet<String> values = new LinkedHashSet<>();
        
        for (String line : raw) {
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            
            if (parts.length > 7) {  // make sure index 7 exists
                String date = parts[7].trim(); 
                if (!date.isEmpty()) {
                    values.add(date);
                }
            }
        }
        
        return new ArrayList<>(values);
    }
}
