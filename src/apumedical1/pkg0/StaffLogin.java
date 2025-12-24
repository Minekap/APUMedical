/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author ASUS
 */

public class StaffLogin extends User
{
    public StaffLogin(String id , String N , String G ,String E ,String P )
    {
        super(id, N , G , E , P);
    }

    public void showform()
    {
        StaffFrame objl = new StaffFrame(getName(),getId());
        objl.setVisible(true);
    }
    
    
}
