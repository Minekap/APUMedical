/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author User
 */
public abstract class User {
    
    private String Id;
    private String Name;
    private String Gender;
    private String Email;
    private String Password;
    
    
    public User(String id , String N , String G ,String E ,String P )
    {
        this.Id = id ;
        this.Name = N ;
        this.Gender = G ;
        this.Email = E ; 
        this.Password = P ;
        
    }
    
    public String getId()
    {
        return Id;
    }
    public String getName()
    {
        return Name;
    }
    public String getGender()
    {
        return Gender;
    }
    public String getEmail()
    {
        return Email;
    }
    public String getPassword()
    {
        return Password;
    }
    
    public abstract void showform();
    
    
    
    
}






