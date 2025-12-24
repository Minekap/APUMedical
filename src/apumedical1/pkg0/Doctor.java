/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public class Doctor extends Record {
    private String doctor_id;
    private String doctor_name;
    private String doctor_gender;
    private String specialism;
    private String doctor_email;
    private String doctor_password;
    
    public Doctor(String doctor_id, String doctor_name, String doctor_gender, String specialism, String doctor_email, String doctor_password){
        this.doctor_id = doctor_id;
        this.doctor_name = doctor_name;
        this.doctor_gender = doctor_gender;
        this.specialism = specialism;
        this.doctor_email = doctor_email;
        this.doctor_password = doctor_password;
    }

    @Override
    public String getID() {
        return doctor_id;
    }

    @Override
    public String toFileString() {
        return doctor_id + "," + doctor_name + "," + doctor_gender + "," + 
               specialism + "," + doctor_email + "," + doctor_password;
    }
    
    public String getDoctor_id() { return doctor_id; }
    public String getDoctor_name() { return doctor_name; }
    public String getDoctor_gender() { return doctor_gender; }
    public String getSpecialism() { return specialism; }
    public String getDoctor_email() { return doctor_email; }
    public String getDoctor_password() { return doctor_password; }
}
