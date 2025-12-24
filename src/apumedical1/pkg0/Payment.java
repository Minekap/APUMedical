/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public class Payment extends Record {
    private String payment_id;
    private String appointment_id;
    private String staff_id;
    private double amount;
    private String receipt_id;
    private String customer_id;
    private String customer_name;
    private String paymentMethod;
    
    public Payment(String payment_id, String appointment_id, String staff_id, double amount, String receipt_id, String customer_id, String customer_name, String paymentMethod){
        this.payment_id = payment_id;
        this.appointment_id = appointment_id;
        this.staff_id = staff_id;
        this.amount = amount;
        this.receipt_id = receipt_id;
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.paymentMethod = paymentMethod;
    }
    
    //getters
    public String getPayment_Id() { return payment_id; }
    public String getAppointment_Id() { return appointment_id; }
    public String getStaff_Id() { return staff_id; }
    public double getAmount() { return amount; }
    public String getReceipt_Id() { return receipt_id; }
    public String getCustomer_Id() { return customer_id; }
    public String getCustomer_Name() { return customer_name; }
    public String getPaymentMethod() { return paymentMethod; }
    
    

    @Override
    public String getID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String toFileString() {
        return payment_id + "," +
            appointment_id + "," +
            staff_id + "," +
            amount + "," +
            receipt_id + "," +
            customer_id + "," +
            customer_name + "," +
            paymentMethod;
    }
    
        
    
}
