/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apumedical1.pkg0;

/**
 *
 * @author ASUS
 */
import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Time extends JLabel {
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    public Time() {
        setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        setHorizontalAlignment(SwingConstants.CENTER);

        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
        updateTime(); // show immediately
    }

    private void updateTime() {
        setText(sdf.format(new Date()));
    }
}

