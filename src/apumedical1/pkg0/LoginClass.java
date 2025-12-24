package apumedical1.pkg0;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LoginClass {
    public static final String managerfilename = "Manager.txt";
    public static final String stafffilename = "Staff.txt";
    public static final String doctorfilename = "Doctor.txt";
    public static final String customerfilename = "Customer.txt";

    private String Password;
    private String Id;

    public LoginClass(String p , String id)
    {
        this.Password = (p == null) ? "" : p;
        this.Id = (id == null) ? "" : id.trim();
    }

    public String getPassword(){
        return Password;
    }
    public String getId(){
        return Id;
    }

    public User login_check_id() {
        if (getId() == null || getId().isEmpty()) {
            return null;
        }

        char prefix = Character.toUpperCase(getId().charAt(0));
        switch (prefix) {
            case 'M':
                return managerlogin(getId(), getPassword());
            case 'S':
                return stafflogin(getId(), getPassword());
            case 'D':
                return doctorlogin(getId(), getPassword());
            case 'C':
                return customerlogin(getId(), getPassword());
            default:
                System.out.println("Invalid ID prefix: " + prefix);
                return null;
        }
    }

    public User managerlogin(String id , String p)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(managerfilename))){
            String line;
            while ((line = reader.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] part = line.split(",");
                if (part.length < 5) continue;
                String pid = part[0].trim();
                String pname = part[1].trim();
                String pgender = part[2].trim();
                String pemail = part[3].trim();
                String ppass = part[4].trim();
                if (pid.equals(id) && ppass.equals(p))
                {
                    return new Manager(pid,pname,pgender,pemail,ppass);
                }
            }
        }catch (IOException e){
            e.printStackTrace();
            System.out.println("Error reading " + managerfilename);
        }
        return null;
    }

    public User stafflogin(String id , String p)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(stafffilename))){
            String line;
            while ((line = reader.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] part = line.split(",");
                if (part.length < 5) continue;
                String pid = part[0].trim();
                String pname = part[1].trim();
                String pgender = part[2].trim();
                String pemail = part[3].trim();
                String ppass = part[4].trim();
                if (pid.equals(id) && ppass.equals(p))
                {
                    return new StaffLogin(pid,pname,pgender,pemail,ppass);
                }
            }
        }catch (IOException e){
            e.printStackTrace();
            System.out.println("Error reading " + stafffilename);
        }
        return null;
    }

    public User doctorlogin(String id , String p)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(doctorfilename))){
            String line;
            while ((line = reader.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] part = line.split(",");
                if (part.length < 6 ) continue;
                String pid = part[0].trim();
                String pname = part[1].trim();
                String pgender = part[2].trim();
                String pspecial = part[3].trim();
                String pemail = part[4].trim();
                String ppass = part[5].trim();
                if (pid.equals(id) && ppass.equals(p))
                {
                    return new DoctorLogin(pid,pname,pgender,pspecial,pemail,ppass);
                }
            }
        }catch (IOException e){
            e.printStackTrace();
            System.out.println("Error reading " + doctorfilename);
        }
        return null;
    }

    public User customerlogin(String id , String p)
    {
       try(BufferedReader reader = new BufferedReader(new FileReader(customerfilename))){
            String line;
            while ((line = reader.readLine()) != null){
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] part = line.split(",");
                if (part.length < 6 ) continue;
                String pid = part[0].trim();
                String pic = part[1].trim();
                String pname = part[2].trim();
                String pgender = part[3].trim();
                String pemail = part[4].trim();
                String ppass = part[5].trim();
                if (pid.equals(id) && ppass.equals(p))
                {
                    return new CustomerLogin(pid,pic,pname,pgender,pemail,ppass);
                }
            }
        }catch (IOException e){
            e.printStackTrace();
            System.out.println("Error reading " + doctorfilename);
        }
        return null;
    }
}
