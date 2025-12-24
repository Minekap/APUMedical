package apumedical1.pkg0;

public class Manager extends User
{
    public Manager(String id , String N , String G ,String E ,String P )
    {
        super(id, N , G , E , P);
    }

    public void showform()
    {
        ManagerFrame objl = new ManagerFrame(getName(),getId());
        objl.setVisible(true);
    }
    
    
}
