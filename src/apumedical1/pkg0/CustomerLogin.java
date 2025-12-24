/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author ASUS
 */
public class CustomerLogin extends User{
    String IC; 
    
    public CustomerLogin(String id , String ic , String N ,String G ,String E ,String P )
    {
        super(id, N , G , E , P);
        this.IC = ic;
    }

    public void showform()
    {
        CustomerForm objl = new CustomerForm(getName(),getId());
        objl.setVisible(true);
    }
}
