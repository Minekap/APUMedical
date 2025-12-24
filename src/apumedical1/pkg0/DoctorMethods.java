package apumedical1.pkg0;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class DoctorMethods {
    
    private String id;
    private String name;
    
    public DoctorMethods(String doctorId, String doctorName) {
        this.id = doctorId;
        this.name = doctorName;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    
    // Hide Welcome Tab Bar
    public void hideWelcomeTabBar(javax.swing.JTabbedPane welcomeTabPane) {
        welcomeTabPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected void paintTabArea(java.awt.Graphics g, int tabPlacement, int selectedIndex) {}
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int horizRunCount, int maxTabHeight) {
                return 0;
            }
            @Override
            protected int calculateTabAreaWidth(int tabPlacement, int vertRunCount, int maxTabWidth) {
                return 0;
            }
        });
    }
    
    // Setup Appointment Table
    public TableRowSorter<TableModel> setupAppointmentTable(JTable jTable2) {
        String[] cols = {
            "Appointment ID", "Staff ID", "Customer ID", "Customer Name", 
            "Specialism", "Doctor ID", "Doctor Name", "Date (DD/MM/YYYY)", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        jTable2.setModel(model);
        jTable2.setAutoCreateRowSorter(true);

        TableRowSorter<TableModel> sorter = new TableRowSorter<>(jTable2.getModel());
        jTable2.setRowSorter(sorter);

        return sorter;
    }
    
    // Tweak Appointment Columns
    public void tweakAppointmentColumns(JTable jTable2) {
        TableColumnModel cm = jTable2.getColumnModel();
        cm.getColumn(0).setPreferredWidth(120);
        cm.getColumn(1).setPreferredWidth(100);
        cm.getColumn(2).setPreferredWidth(120);
        cm.getColumn(3).setPreferredWidth(150);
        cm.getColumn(4).setPreferredWidth(150);
        cm.getColumn(5).setPreferredWidth(100);
        cm.getColumn(6).setPreferredWidth(150);
        cm.getColumn(7).setPreferredWidth(120);
        cm.getColumn(8).setPreferredWidth(100);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        cm.getColumn(7).setCellRenderer(center);
        cm.getColumn(8).setCellRenderer(center);

        jTable2.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
    }
    
    // Load Appointments with Status
    public void loadAppointmentsWithStatus(JTable jTable2, String appointmentFile, String paymentFile) {
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);

        Set<String> paidAppointments = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(paymentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 2 && !parts[1].trim().isEmpty()) {
                    paidAppointments.add(parts[1].trim());
                } else if (parts.length >= 1 && !parts[0].trim().isEmpty()) {
                    paidAppointments.add(parts[0].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Payment.txt read error: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(appointmentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 8) continue;

                String appointmentId = parts[0].trim();
                String staffId = parts[1].trim();
                String customerId = parts[2].trim();
                String details = parts[3].trim();
                String specialty = parts[4].trim();
                String doctorId = parts[5].trim();
                String doctorName = parts[6].trim();
                String date = parts[7].trim();

                if (!doctorId.equalsIgnoreCase(id)) continue;

                String status = paidAppointments.contains(appointmentId) ? "Paid" : "Unpaid";

                model.addRow(new Object[]{
                    appointmentId, staffId, customerId, details, specialty,
                    doctorId, doctorName, date, status
                });
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading Appointment.txt: " + e.getMessage());
        }
    }
    
    // Populate Filters
    public void populateFilters(JTable jTable2, javax.swing.JComboBox<String> combocid, 
                               javax.swing.JComboBox<String> combodate, javax.swing.JComboBox<String> combostatus) {
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();

        Set<String> customerIds = new LinkedHashSet<>();
        Set<String> dates = new LinkedHashSet<>();

        for (int i = 0; i < model.getRowCount(); i++) {
            customerIds.add(model.getValueAt(i, 2).toString());
            dates.add(model.getValueAt(i, 7).toString());
        }

        combocid.removeAllItems();
        combocid.addItem("All");
        for (String id : customerIds) {
            combocid.addItem(id);
        }

        combodate.removeAllItems();
        combodate.addItem("All");
        for (String d : dates) {
            combodate.addItem(d);
        }

        combostatus.removeAllItems();
        combostatus.addItem("All");
        combostatus.addItem("Paid");
        combostatus.addItem("Unpaid");
    }
    
    // Apply Filters
    public void applyFilters(TableRowSorter<TableModel> sorter, String selectedCustomer, 
                           String selectedDate, String selectedStatus) {
        RowFilter<TableModel, Object> rf = new RowFilter<TableModel, Object>() {
            public boolean include(Entry<? extends TableModel, ? extends Object> entry) {
                boolean match = true;

                if (!"All".equals(selectedCustomer) && !entry.getStringValue(2).equals(selectedCustomer)) {
                    match = false;
                }

                if (!"All".equals(selectedDate) && !entry.getStringValue(7).equals(selectedDate)) {
                    match = false;
                }

                if (!"All".equals(selectedStatus) && !entry.getStringValue(8).equalsIgnoreCase(selectedStatus)) {
                    match = false;
                }

                return match;
            }
        };

        sorter.setRowFilter(rf);
    }
    
    // Apply Search Filter
    public void applySearchFilter(TableRowSorter<TableModel> sorter, String keyword) {
        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
            return;
        }

        sorter.setRowFilter(new RowFilter<TableModel, Object>() {
            public boolean include(Entry<? extends TableModel, ? extends Object> entry) {
                for (int i = 0; i < entry.getValueCount(); i++) {
                    String cellValue = entry.getStringValue(i).toLowerCase();
                    if (cellValue.contains(keyword)) {
                        return true;
                    }
                }
                return false;
            }
        });
    }
    
    // Update Appointment in File
    public boolean updateAppointmentInFile(String appointmentFile, String appointmentId, 
                                         String staffId, String customerId, String customerName, 
                                         String specialism, String doctorId, String doctorName, String date) {
        
        if (appointmentId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No appointment selected!");
            return false;
        }

        File inputFile = new File(appointmentFile);
        File tempFile = new File("Appointment_temp.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 8) {
                    String currentAppointmentId = parts[0].trim();
                    String currentDoctorId = parts[5].trim();

                    if (currentAppointmentId.equals(appointmentId)) {
                        if (!currentDoctorId.equalsIgnoreCase(id)) {
                            writer.write(line);
                            writer.newLine();
                            continue;
                        }

                        String newLine = String.join(",",
                            appointmentId, staffId, customerId, customerName, 
                            specialism, doctorId, doctorName, date
                        );
                        writer.write(newLine);
                        writer.newLine();
                    } else {
                        writer.write(line);
                        writer.newLine();
                    }
                } else {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error updating file: " + ex.getMessage());
            return false;
        }

        if (!inputFile.delete() || !tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(null, "Error replacing appointment file.");
            return false;
        }

        return true;
    }
    
    // Setup Appointment History Table
    public TableRowSorter<TableModel> setupAppointmentHistoryTable(JTable jTable4) {
        String[] cols = {
            "Appointment ID", "Staff ID", "Customer ID", "Customer Name", 
            "Specialism", "Doctor ID", "Doctor Name", "Date (DD/MM/YYYY)",
            "Status", "Charges", "Feedback", "Comment"
        };

        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        jTable4.setModel(model);
        jTable4.setAutoCreateRowSorter(true);

        TableRowSorter<TableModel> sorterHistory = new TableRowSorter<>(jTable4.getModel());
        jTable4.setRowSorter(sorterHistory);

        return sorterHistory;
    }
    
    // Tweak Appointment History Columns
    public void tweakAppointmentHistoryColumns(JTable jTable4) {
        TableColumnModel cm = jTable4.getColumnModel();
        cm.getColumn(0).setPreferredWidth(120);
        cm.getColumn(1).setPreferredWidth(100);
        cm.getColumn(2).setPreferredWidth(120);
        cm.getColumn(3).setPreferredWidth(150);
        cm.getColumn(4).setPreferredWidth(150);
        cm.getColumn(5).setPreferredWidth(100);
        cm.getColumn(6).setPreferredWidth(150);
        cm.getColumn(7).setPreferredWidth(120);
        cm.getColumn(8).setPreferredWidth(100);
        cm.getColumn(9).setPreferredWidth(80);
        cm.getColumn(10).setPreferredWidth(200);
        cm.getColumn(11).setPreferredWidth(200);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        cm.getColumn(7).setCellRenderer(center);
        cm.getColumn(8).setCellRenderer(center);
        cm.getColumn(9).setCellRenderer(center);

        jTable4.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
    }
    
    // Load Appointments with Status for History
    public void loadAppointmentsWithStatusForHistory(JTable jTable4, String appointmentFile, 
                                                   String paymentFile, String chargeFile, 
                                                   String feedbackFile, String commentFile) {
        DefaultTableModel model = (DefaultTableModel) jTable4.getModel();
        model.setRowCount(0);

        Set<String> paidAppointments = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(paymentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && !parts[1].trim().isEmpty()) {
                    paidAppointments.add(parts[1].trim());
                } else if (parts.length >= 1 && !parts[0].trim().isEmpty()) {
                    paidAppointments.add(parts[0].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Payment.txt read error: " + e.getMessage());
        }

        Map<String, String> chargeMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(chargeFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String appointmentId = parts[0].trim();
                    String charge = parts[2].trim();
                    if (!appointmentId.isEmpty()) chargeMap.put(appointmentId, charge);
                }
            }
        } catch (IOException e) {
            System.err.println("Charge.txt read error: " + e.getMessage());
        }

        Map<String, String> feedbackMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(feedbackFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    String appointmentId = parts[1].trim(); // A0001
                    String feedback = parts[6].trim();      // Please comback next week
                    if (!appointmentId.isEmpty()) feedbackMap.put(appointmentId, feedback);
                    }
            }
        } catch (IOException e) {
            System.err.println("Feedback.txt read error: " + e.getMessage());
        }

        Map<String, String> commentMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(commentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    String appointmentId = parts[1].trim();
                    String comment = parts[6].trim();
                    if (!appointmentId.isEmpty()) commentMap.put(appointmentId, comment);
                }
            }
        } catch (IOException e) {
            System.err.println("Comment.txt read error: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(appointmentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 8) continue;

                String appointmentId = parts[0].trim();
                String staffId = parts[1].trim();
                String customerId = parts[2].trim();
                String details = parts[3].trim();
                String specialty = parts[4].trim();
                String doctorId = parts[5].trim();
                String doctorName = parts[6].trim();
                String date = parts[7].trim();

                if (!doctorId.equalsIgnoreCase(id)) continue;

                String status = paidAppointments.contains(appointmentId) ? "Paid" : "Unpaid";
                String charges = chargeMap.getOrDefault(appointmentId, "N/A");
                String feedback = feedbackMap.getOrDefault(appointmentId, "N/A");
                String comment = commentMap.getOrDefault(appointmentId, "N/A");

                model.addRow(new Object[]{
                    appointmentId, staffId, customerId, details, specialty,
                    doctorId, doctorName, date, status, charges, feedback, comment
                });
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading Appointment.txt: " + e.getMessage());
        }
    }
    
    // Populate History Filters
    public void populateHistoryFilters(JTable jTable4, javax.swing.JComboBox<String> combocid1, 
                                     javax.swing.JComboBox<String> combodate1, javax.swing.JComboBox<String> combostatus1) {
        DefaultTableModel model = (DefaultTableModel) jTable4.getModel();

        Set<String> customerIds = new LinkedHashSet<>();
        Set<String> dates = new LinkedHashSet<>();

        for (int i = 0; i < model.getRowCount(); i++) {
            customerIds.add(model.getValueAt(i, 2).toString());
            dates.add(model.getValueAt(i, 7).toString());
        }

        combocid1.removeAllItems();
        combocid1.addItem("All");
        for (String id : customerIds) {
            combocid1.addItem(id);
        }

        combodate1.removeAllItems();
        combodate1.addItem("All");
        for (String d : dates) {
            combodate1.addItem(d);
        }

        combostatus1.removeAllItems();
        combostatus1.addItem("All");
        combostatus1.addItem("Paid");
        combostatus1.addItem("Unpaid");
    }
    
    // Apply History Filters
    public void applyHistoryFilters(TableRowSorter<TableModel> sorterHistory, String selectedCustomer, 
                                  String selectedDate, String selectedStatus) {
        RowFilter<TableModel, Object> rf = new RowFilter<TableModel, Object>() {
            public boolean include(Entry<? extends TableModel, ? extends Object> entry) {
                boolean match = true;

                if (!"All".equals(selectedCustomer) && !entry.getStringValue(2).equals(selectedCustomer)) {
                    match = false;
                }

                if (!"All".equals(selectedDate) && !entry.getStringValue(7).equals(selectedDate)) {
                    match = false;
                }

                if (!"All".equals(selectedStatus) && !entry.getStringValue(8).equalsIgnoreCase(selectedStatus)) {
                    match = false;
                }

                return match;
            }
        };

        sorterHistory.setRowFilter(rf);
    }
    
    // Apply History Search Filter
    public void applyHistorySearchFilter(TableRowSorter<TableModel> sorterHistory, String keyword) {
        if (keyword.isEmpty()) {
            sorterHistory.setRowFilter(null);
            return;
        }

        sorterHistory.setRowFilter(new RowFilter<TableModel, Object>() {
            public boolean include(Entry<? extends TableModel, ? extends Object> entry) {
                for (int i = 0; i < entry.getValueCount(); i++) {
                    String cellValue = entry.getStringValue(i).toLowerCase();
                    if (cellValue.contains(keyword)) {
                        return true;
                    }
                }
                return false;
            }
        });
    }
    
    // Show Comment for Selected Appointment
    public String[] showCommentForSelectedAppointment(JTable jTable4, String commentFile) {
        int selectedRow = jTable4.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }

        int modelRow = jTable4.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) jTable4.getModel();

        String appointmentId = model.getValueAt(modelRow, 0).toString();
        String staffId = model.getValueAt(modelRow, 1).toString();
        String customerId = model.getValueAt(modelRow, 2).toString();
        String customerName = model.getValueAt(modelRow, 3).toString();
        String date = model.getValueAt(modelRow, 7).toString();
        String status = model.getValueAt(modelRow, 8).toString();

        String commentFound = "";
        try (BufferedReader br = new BufferedReader(new FileReader(commentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    String commentAppointmentId = parts[1].trim();
                    if (commentAppointmentId.equals(appointmentId)) {
                        commentFound = parts[6].trim();
                        break;
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading Comment.txt: " + e.getMessage());
        }

        return new String[]{
            appointmentId, staffId, customerId, customerName, 
            date, status, commentFound.isEmpty() ? "No comment available" : commentFound
        };
    }
    
    // Get Next Feedback ID
    public String getNextFeedbackId() {
        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("Feedback.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0 && parts[0].startsWith("F")) {
                    int num = Integer.parseInt(parts[0].substring(1));
                    if (num > maxId) maxId = num;
                }
            }
        } catch (IOException e) {
            // File not found → start with F0001
        }
        return String.format("F%04d", maxId + 1);
    }
    
    // Save Feedback to File
    public boolean saveFeedbackToFile(String feedbackFile, String feedbackId, String appointmentId, 
                                    String staffId, String customerId, String customerName, 
                                    String chargeText, String feedbackText, 
                                    String doctorId, String doctorName) {
        
        if (appointmentId.isEmpty() || customerId.isEmpty() || chargeText.isEmpty() || feedbackText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter charges and feedback!");
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(feedbackFile, true))) {
            String record = String.join(",",
                feedbackId, appointmentId, doctorId, doctorName, 
                customerId, customerName, chargeText, feedbackText
            );
            bw.write(record);
            bw.newLine();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving feedback: " + e.getMessage());
            return false;
        }
    }
    
    // Show Feedback Interface
    public String[] showFeedbackInterface(String appointmentId, String appointmentFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(appointmentFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 8 && parts[0].trim().equals(appointmentId)) {
                    return new String[]{
                        parts[0].trim(), parts[1].trim(), parts[2].trim(), 
                        parts[3].trim(), parts[5].trim(), parts[6].trim()
                    };
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading appointment: " + e.getMessage());
        }
        return null;
    }
    
    // Get Next Charge ID
    public String getNextChargeId() {
        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("Charge.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0 && parts[0].startsWith("CH")) {
                    int num = Integer.parseInt(parts[0].substring(2));
                    if (num > maxId) maxId = num;
                }
            }
        } catch (IOException e) {
            // File not found → start from CH0001
        }
        return String.format("CH%04d", maxId + 1);
    }
    
    // Save or Update Charge
    public boolean saveOrUpdateCharge(String chargeFile, String appointmentId, String amount, String doctorId) {
        File inputFile = new File(chargeFile);
        File tempFile = new File("Charge_temp.txt");
        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                boolean hasAppointmentId = false;
                for (String part : parts) {
                    if (part.trim().equals(appointmentId)) {
                        hasAppointmentId = true;
                        break;
                    }
                }
                
                if (hasAppointmentId) {
                    String newLine = String.join(",", appointmentId, doctorId, amount);
                    writer.write(newLine);
                    updated = true;
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }

            if (!updated) {
                String newLine = String.join(",", appointmentId, doctorId, amount);
                writer.write(newLine);
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving charges: " + e.getMessage());
            return false;
        }

        if (!inputFile.delete() || !tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(null, "Error replacing Charge.txt");
            return false;
        }

        return true;
    }
    
    // Save or Update Feedback
    public boolean saveOrUpdateFeedback(String feedbackFile, String appointmentId, String feedbackText, 
                                      String doctorId, String doctorName, String customerId, 
                                      String customerName, String chargeAmount) {
        File inputFile = new File(feedbackFile);
        File tempFile = new File("Feedback_temp.txt");
        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7 && parts[1].trim().equals(appointmentId)) {
                    String newLine = String.join(",",
                        parts[0].trim(), parts[1].trim(), parts[2].trim(), 
                        parts[3].trim(), parts[4].trim(), parts[5].trim(), 
                        feedbackText
                    );
                    writer.write(newLine);
                    updated = true;
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }

            if (!updated) {
                String feedbackId = getNextFeedbackId();
                String newLine = String.join(",",
                    feedbackId, appointmentId, doctorId, doctorName,
                    customerId, customerName,  feedbackText
                );
                writer.write(newLine);
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving feedback: " + e.getMessage());
            return false;
        }

        if (!inputFile.delete() || !tempFile.renameTo(inputFile)) {
            JOptionPane.showMessageDialog(null, "Error replacing Feedback.txt");
            return false;
        }

        return true;
    }
}