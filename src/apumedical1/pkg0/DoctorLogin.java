/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author ASUS
 */
public class DoctorLogin extends User implements LoginReturn {
    
    String Special; 
    
    public DoctorLogin(String id , String N , String G ,String S ,String E ,String P )
    {
        super(id, N , G , E , P);
        this.Special = S;
    }

    @Override
    public void showform()
    {
        DoctorForm objl = new DoctorForm(getNames(),getIds());
        objl.setVisible(true);
    }
    
    @Override
    public String getIds()
    {
        return super.getId();
    }
    
    @Override
    public String getNames()
    {
        return super.getName();
    }
}
