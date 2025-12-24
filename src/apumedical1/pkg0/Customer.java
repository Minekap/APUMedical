/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public class Customer extends Record {
    private String customer_id;
    private String customer_ic;
    private String customer_name;
    private String customer_gender;
    private String customer_email;
    private String customer_password;
    
    //Constructor
    public Customer(String customer_id, String customer_ic, String customer_name, String customer_gender, String customer_email, String customer_password){
        this.customer_id = customer_id;
        this.customer_ic = customer_ic;
        this.customer_name = customer_name;
        this.customer_gender = customer_gender;
        this.customer_email = customer_email;
        this.customer_password = customer_password;
    }
    
    //Getters
    public String getCustomer_id(){return customer_id;}
    public String getCustomer_ic(){return customer_ic;}
    public String getCustomer_name(){return customer_name;}
    public String getCustomer_gender(){return customer_gender;}
    public String getCustomer_email(){return customer_email;}
    public String getCustomer_password(){return customer_password;}
    
    //Setters
    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setCustomer_ic(String customer_ic) {
        this.customer_ic = customer_ic;
    }

    public void setCustomer_email(String customer_email) {
        this.customer_email = customer_email;
    }

    public void setCustomer_gender(String customer_gender) {
        this.customer_gender = customer_gender;
    }   
    
    //Display in table
    public String[] toTableRow(){
        return new String[]{customer_id, customer_ic, customer_name, customer_gender, customer_email, customer_password};
    }
    
    //Override
    public String toString(){
        return customer_id + "," + customer_ic + "," + customer_name + "," + customer_gender + "," + customer_email + "," + customer_password;
    }

    @Override
    public String getID() {
        return customer_id;
    }

    @Override
    public String toFileString() {
        return customer_id + "," + customer_ic + "," + customer_name + "," + 
               customer_gender + "," + customer_email + "," + customer_password;
    }
}
