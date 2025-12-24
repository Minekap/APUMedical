/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;
import java.io.*;
/**
 *
 * @author ASUS
 */
public class CommentFileHandler {
    private String CommentId;
    private String AppointmentId;
    private String CustomerId;
    private String CustomerName;
    private String RoleId;
    private String RoleName;
    private String CommentText;

    public static final String commentfilename = "Comment.txt";
     public CommentFileHandler(String cid, String aid, String custId, String custName,
                          String rid, String rname, String ctext) {
        this.CommentId = cid;
        this.AppointmentId = aid;
        this.CustomerId = custId;
        this.CustomerName = custName;
        this.RoleId = rid;
        this.RoleName = rname;
        this.CommentText = ctext;
    }
     public String getId()
     {
         return CommentId;
     }
     public String toCSV() {
        return String.join(",", CommentId, AppointmentId, CustomerId,
                           CustomerName, RoleId, RoleName, CommentText);
    }
     public static String Register(String info, String filename, String CommentId) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(info);
            writer.newLine();
            return "Success! Thank You for your comments!";
        } catch (IOException e) {
            return "Error";
        }
    }
}
class CommentRegister extends CommentFileHandler {   
    
    // Constructor for NEW Comment (auto-generate cid)
    public CommentRegister(String aid, String cusid, String cusname,
                           String rid, String rname, String ctext) {   
        CommentId obj1 = new CommentId();   // generate COXXXX
        String cid = obj1.Generate();
        super(cid, aid, cusid, cusname, rid, rname, ctext);
    }
    

    // Register new Comment
    public String commentRegister() {
        String data = toCSV(); 
        String filename = commentfilename;
        return Register(data, filename,getId() );
    }
}
