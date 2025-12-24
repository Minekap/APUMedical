/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public class Staff extends Record {
    private String staff_id;
    private String staff_name;
    private String staff_gender;
    private String staff_email;
    private String staff_password;
    
    public Staff(String staff_id, String staff_name, String staff_gender, String staff_email, String staff_password){
        this.staff_id = staff_id;
        this.staff_name = staff_name;
        this.staff_gender = staff_gender;
        this.staff_email = staff_email;
        this.staff_password = staff_password;
    }

    @Override
    public String getID() {
        return staff_id;
    }

    @Override
    public String toFileString() {
        return staff_id + "," + staff_name + "," + staff_gender + "," + 
               staff_email + "," + staff_password;
    }
    
    public String getStaff_id(){return staff_id;}
    public String getStaff_name() {return staff_name;}
    public String getStaff_gender() {return staff_gender;}
    public String getStaff_email() {return staff_email;}
    public String getStaff_password() {return staff_password;}
}
