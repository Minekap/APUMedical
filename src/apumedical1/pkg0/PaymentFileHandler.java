/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author cheng
 */
public class PaymentFileHandler {
    private static final String FILE_NAME = "Payment.txt";
    
    //read all payments from file
    public static List<Payment> readPayments(){
        List<Payment> payments = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    Payment p = new Payment(
                        parts[0], // payment_id
                        parts[1], // appointment_id
                        parts[2], // staff_id
                        Double.parseDouble(parts[3]), // amount
                        parts[4], // receipt_id
                        parts[5], // customer_id
                        parts[6], // customer_name
                        parts[7]  // payment_method
                    );
                    payments.add(p);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return payments;
    }
    
    //write all payments back to file
    public static void writePayments(Payment payments){
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
        writer.write(payments.toFileString());
        writer.newLine();
    } catch (IOException e) {
        e.printStackTrace();
    }
}
    
    //append to file
    public static void addPayment(Payment payment) {
        List<Payment> payments = readPayments();
        payments.add(payment);
        writePayments(payment);
    }
    
    //generate next payment id
    public static String generatePaymentId() {
        List<Payment> payments = readPayments();
        int maxId = 0;
        for (Payment p : payments) {
            String numStr = p.getPayment_Id().substring(1); // remove 'P'
            int num = Integer.parseInt(numStr);
            if (num > maxId) maxId = num;
        }
        return String.format("P%04d", maxId + 1);
    }
    
    //generate next receipt id
    public static String generateReceiptId() {
        List<Payment> payments = readPayments();
        int maxId = 0;
        for (Payment p : payments) {
            String numStr = p.getReceipt_Id().substring(1); // remove 'R'
            int num = Integer.parseInt(numStr);
            if (num > maxId) maxId = num;
        }
        return String.format("R%04d", maxId + 1);
    }
    
    //get latest payment
    public static Payment getLastPayment(){
        List<Payment> payments = readPayments();
        if (!payments.isEmpty()){
            return payments.get(payments.size() - 1);
            
        }
        return null;
    }
    
}
