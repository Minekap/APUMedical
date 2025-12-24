/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public class Appointment extends Record {
    
    private String appointment_id;
    private String staff_id;
    private String customer_id;
    private String customer_name;
    private String specialism;
    private String doctor_id;
    private String doctor_name;
    private String date;
    
    public Appointment(String appointment_id, String staff_id, String customer_id, String customer_name, String specialism, String doctor_id, String doctor_name, String date){
        this.appointment_id = appointment_id;
        this.staff_id = staff_id;
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.specialism = specialism;
        this.doctor_id = doctor_id;
        this.doctor_name = doctor_name;
        this.date = date;
    }
    
    //getters
    public String getAppointment_id() { return appointment_id; }
    public String getStaff_id() { return staff_id; }
    public String getCustomer_id() { return customer_id; }
    public String getCustomer_name() { return customer_name; }
    public String getSpecialism() { return specialism; }
    public String getDoctor_id() { return doctor_id; }
    public String getDoctor_name() { return doctor_name; }
    public String getDate() { return date; }
    
    //setters
    public void setCustomer_name(String customer_name) { this.customer_name = customer_name; }
    public void setSpecialism(String specialism) { this.specialism = specialism; }
    public void setDoctor_id(String doctor_id) { this.doctor_id = doctor_id; }
    public void setDoctor_name(String doctor_name) { this.doctor_name = doctor_name; }
    public void setDate(String date) { this.date = date; }
   

    @Override
    public String getID() {
        return appointment_id;
    }

    @Override
    public String toFileString() {
        return appointment_id + "," + staff_id + "," + customer_id + "," + customer_name + "," +
               specialism + "," + doctor_id + "," + doctor_name + "," + date;
    }
    
    public String toString() {
        return "Appointment[" + appointment_id + " - " + customer_name + " with " + doctor_name + " on " + date + "]";
    }
    
}
