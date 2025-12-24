/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author cheng
 */
public abstract class Record {
    
    //every record will have an id
    public abstract String getID();
    
    //every record will convert to file string
    public abstract String toFileString();
    
    //override
    public String toString(){
        return toFileString();
    }
    
}
