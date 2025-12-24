package apumedical1.pkg0;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;

public class DoctorForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DoctorForm.class.getName());
    private String id;
    private String name;
    private DoctorMethods doctorMethods;
    private TableRowSorter<TableModel> sorter;
    private TableRowSorter<TableModel> sorterHistory;
    private int colorIndex = 0;

    public DoctorForm(String nam, String i) {
    initComponents();
    this.id = i;
    this.name = nam;
    
    doctorMethods = new DoctorMethods(id, name);

    // Non-editable text fields
    appointment_id3.setEditable(false);
    staff_id3.setEditable(false);
    customer_id3.setEditable(false);
    customer_name3.setEditable(false);
    appointment_id2.setEditable(false);
    staff_id2.setEditable(false);
    customer_id2.setEditable(false);
    customer_name2.setEditable(false);
    date3.setEditable(false);
    comment_text.setEditable(false);

    // Hook button actions
    //view3.addActionListener(e -> {
        //showCommentForSelectedAppointment();
        //Welcome.setSelectedIndex(4); // switch to tab 4
    //});

    view3.addActionListener(e -> {
        int selectedRow = jTable4.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first!");
            return;
        }
        String appointmentId = jTable4.getValueAt(selectedRow, 0).toString();
        showFeedbackInterface(appointmentId);
        Welcome.setSelectedIndex(5); // switch to tab 5
    });

    // Table + Filters setup
    doctorMethods.hideWelcomeTabBar(Welcome);
    setupAppointmentTable();
    setupAppointmentHistoryTable();
    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

// set time immediately when frame is built
        jtime.setText(sdf.format(new java.util.Date()));  

// then start timer for continuous updates
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {
        jtime.setText(sdf.format(new java.util.Date()));
        });
        timer.start();

    }

    private void setupAppointmentTable() {
        sorter = doctorMethods.setupAppointmentTable(jTable2);
        doctorMethods.loadAppointmentsWithStatus(jTable2, "Appointment.txt", "Payment.txt");
        doctorMethods.tweakAppointmentColumns(jTable2);
        doctorMethods.populateFilters(jTable2, combocid, combodate, combostatus);
    }

    private void setupAppointmentHistoryTable() {
        sorterHistory = doctorMethods.setupAppointmentHistoryTable(jTable4);
        doctorMethods.loadAppointmentsWithStatusForHistory(jTable4,
                "Appointment.txt", "Payment.txt", "Charge.txt", "Feedback.txt", "Comment.txt");
        doctorMethods.tweakAppointmentHistoryColumns(jTable4);
        doctorMethods.populateHistoryFilters(jTable4, combocid1, combodate1, combostatus1);
    }

    private void applySearchFilter() {
        String keyword = jTextField2.getText().trim().toLowerCase();
        doctorMethods.applySearchFilter(sorter, keyword);
    }

    private void applyHistorySearchFilter() {
        String keyword = jTextField4.getText().trim().toLowerCase();
        doctorMethods.applyHistorySearchFilter(sorterHistory, keyword);
    }

    private void applyHistoryFilters() {
        String selectedCustomer = (String) combocid1.getSelectedItem();
        String selectedDate = (String) combodate1.getSelectedItem();
        String selectedStatus = (String) combostatus1.getSelectedItem();
        doctorMethods.applyHistoryFilters(sorterHistory, selectedCustomer, selectedDate, selectedStatus);
    }
    
    private void applyFilters() {
        String selectedCustomer = (String) combocid.getSelectedItem();
        String selectedDate = (String) combodate.getSelectedItem();
        String selectedStatus = (String) combostatus.getSelectedItem();
        doctorMethods.applyFilters(sorter, selectedCustomer, selectedDate, selectedStatus);
    }

    private void updateAppointmentInFile(String appointmentFile) {
        boolean success = doctorMethods.updateAppointmentInFile(
                appointmentFile,
                appointment_id1.getText().trim(),
                staff_id1.getText().trim(),
                customer_id1.getText().trim(),
                customer_name1.getText().trim(),
                specialism1.getText().trim(),
                doctor_id1.getText().trim(),
                doctor_name1.getText().trim(),
                date1.getText().trim()
        );

        if (success) {
            doctorMethods.loadAppointmentsWithStatus(jTable2, appointmentFile, "Payment.txt");
            doctorMethods.loadAppointmentsWithStatusForHistory(jTable4,
                    appointmentFile, "Payment.txt", "Charge.txt", "Feedback.txt", "Comment.txt");
            JOptionPane.showMessageDialog(this, "Appointment updated successfully!");
        }
    }

    private void showCommentForSelectedAppointment() {
        String[] details = doctorMethods.showCommentForSelectedAppointment(jTable4, "Comment.txt");
        if (details == null) {
            JOptionPane.showMessageDialog(this, "Please select a row first!");
            return;
        }
        appointment_id2.setText(details[0]);
        staff_id2.setText(details[1]);
        customer_id2.setText(details[2]);
        customer_name2.setText(details[3]);
        date3.setText(details[4]);
        Status.setText(details[5]);
        comment_text.setText(details[6]);
    }

    private void loadSelectedAppointmentToForm() {
        int selectedRow = jTable2.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row first!");
            return;
        }

        int modelRow = jTable2.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();

        appointment_id1.setText(model.getValueAt(modelRow, 0).toString());
        staff_id1.setText(model.getValueAt(modelRow, 1).toString());
        customer_id1.setText(model.getValueAt(modelRow, 2).toString());
        customer_name1.setText(model.getValueAt(modelRow, 3).toString());
        specialism1.setText(model.getValueAt(modelRow, 4).toString());
        doctor_id1.setText(model.getValueAt(modelRow, 5).toString());
        doctor_name1.setText(model.getValueAt(modelRow, 6).toString());
        date1.setText(model.getValueAt(modelRow, 7).toString());
        Status1.setText(model.getValueAt(modelRow, 8).toString());
    }
    
    private void showFeedbackInterface(String appointmentId) {
        // This method should populate the feedback interface with appointment details
        String[] details = doctorMethods.showFeedbackInterface(appointmentId, "Appointment.txt");
        if (details != null) {
            appointment_id3.setText(details[0]);
            staff_id3.setText(details[1]);
            customer_id3.setText(details[2]);
            customer_name3.setText(details[3]);
            // doctor_id and doctor_name are already set in the constructor
        }
    }







    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Welcome = new javax.swing.JTabbedPane();
        WelcomePage = new javax.swing.JPanel();
        lbl1 = new java.awt.Label();
        lbwelcome = new java.awt.Label();
        jLabel4 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Appointment = new javax.swing.JPanel();
        checkbox2 = new java.awt.Checkbox();
        jTextField2 = new javax.swing.JTextField();
        search1 = new javax.swing.JButton();
        combocid = new javax.swing.JComboBox<>();
        combostatus = new javax.swing.JComboBox<>();
        combodate = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        view1 = new javax.swing.JButton();
        AppointmentView = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        appointment_id1 = new javax.swing.JTextField();
        staff_id1 = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        customer_id1 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        customer_name1 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        doctor_name1 = new javax.swing.JTextField();
        back3 = new javax.swing.JButton();
        enter2 = new javax.swing.JButton();
        Status1 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        date1 = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        specialism1 = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        doctor_id1 = new javax.swing.JTextField();
        AppointmentHistory = new javax.swing.JPanel();
        checkbox4 = new java.awt.Checkbox();
        jTextField4 = new javax.swing.JTextField();
        search3 = new javax.swing.JButton();
        combocid1 = new javax.swing.JComboBox<>();
        combostatus1 = new javax.swing.JComboBox<>();
        combodate1 = new javax.swing.JComboBox<>();
        jLabel36 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        view3 = new javax.swing.JButton();
        HistoryViewDetail = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        customer_name2 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        customer_id2 = new javax.swing.JTextField();
        comment_text = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        appointment_id2 = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        enter1 = new javax.swing.JButton();
        staff_id2 = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        back2 = new javax.swing.JButton();
        Status = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        date3 = new javax.swing.JTextField();
        ChargesFeedback = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        customer_name3 = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        customer_id3 = new javax.swing.JTextField();
        feedback = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        appointment_id3 = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        staff_id3 = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        charges = new javax.swing.JTextField();
        back4 = new javax.swing.JButton();
        enter3 = new javax.swing.JButton();
        Update = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        save = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        cbeditgender = new javax.swing.JComboBox<>();
        lbid = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        cbeditspecial = new javax.swing.JComboBox<>();
        tbeditpassword = new javax.swing.JTextField();
        tbeditname = new javax.swing.JTextField();
        tbeditemail = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        yourappointment = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        updateprofile = new javax.swing.JButton();
        appointmenthistory = new javax.swing.JButton();
        bnlogout = new javax.swing.JButton();
        jtime = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(221, 230, 237));
        setForeground(java.awt.Color.gray);
        setIconImages(null);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(221, 230, 237));
        jPanel1.setPreferredSize(new java.awt.Dimension(1010, 640));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Welcome.setBackground(new java.awt.Color(204, 204, 204));
        Welcome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(27, 50, 128), 2));

        WelcomePage.setBackground(new java.awt.Color(255, 255, 255));
        WelcomePage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        lbl1.setText("Please click on the buttons on the left to get started on your work.");
        WelcomePage.add(lbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, -1, -1));

        lbwelcome.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbwelcome.setName(""); // NOI18N
        lbwelcome.setText("Welcome Doctor");
        WelcomePage.add(lbwelcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 30, 190, -1));
        WelcomePage.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, -1, -1));
        WelcomePage.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 160, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/apumedical1/pkg0/Screenshot 2025-08-20 212742.png"))); // NOI18N
        WelcomePage.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 170, 340, 270));

        Welcome.addTab("Welcome", WelcomePage);

        Appointment.setBackground(new java.awt.Color(157, 178, 191));
        Appointment.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        checkbox2.setLabel("checkbox1");
        Appointment.add(checkbox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(382, 206, 0, 0));

        jTextField2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(27, 50, 128)));
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        Appointment.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 500, -1));

        search1.setBackground(new java.awt.Color(217, 217, 217));
        search1.setText("Search");
        search1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        search1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                search1ActionPerformed(evt);
            }
        });
        Appointment.add(search1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 69, -1));

        combocid.setBackground(new java.awt.Color(245, 245, 245));
        combocid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Customer ID", "C001", "C002" }));
        combocid.setToolTipText("Customer ID");
        combocid.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combocid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combocidActionPerformed(evt);
            }
        });
        Appointment.add(combocid, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, 177, -1));

        combostatus.setBackground(new java.awt.Color(245, 245, 245));
        combostatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", " " }));
        combostatus.setToolTipText("Customer ID");
        combostatus.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combostatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combostatusActionPerformed(evt);
            }
        });
        Appointment.add(combostatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, 177, -1));

        combodate.setBackground(new java.awt.Color(245, 245, 245));
        combodate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date", "23-12-2025" }));
        combodate.setToolTipText("Customer ID");
        combodate.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combodate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combodateActionPerformed(evt);
            }
        });
        Appointment.add(combodate, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, 177, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Your Appointments");
        Appointment.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(241, 13, -1, -1));

        jTable2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(27, 50, 128), 3));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable2.setGridColor(new java.awt.Color(27, 50, 128));
        jTable2.setSelectionBackground(new java.awt.Color(204, 204, 204));
        jScrollPane2.setViewportView(jTable2);

        Appointment.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 700, 310));

        view1.setBackground(new java.awt.Color(204, 204, 204));
        view1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        view1.setText("View");
        view1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        view1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                view1ActionPerformed(evt);
            }
        });
        Appointment.add(view1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 430, 140, -1));

        Welcome.addTab("Appointment", Appointment);

        AppointmentView.setBackground(new java.awt.Color(157, 178, 191));
        AppointmentView.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel12.setText("Appointment");
        AppointmentView.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel13.setText("Status:");
        AppointmentView.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 360, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel14.setText("Appointment ID:");
        AppointmentView.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, -1, -1));

        appointment_id1.setBackground(new java.awt.Color(204, 204, 204));
        appointment_id1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        appointment_id1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        appointment_id1.setCaretColor(new java.awt.Color(204, 204, 204));
        AppointmentView.add(appointment_id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, 310, -1));

        staff_id1.setBackground(new java.awt.Color(204, 204, 204));
        staff_id1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        staff_id1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(staff_id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 90, 310, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel15.setText("Staff ID:");
        AppointmentView.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, -1, -1));

        customer_id1.setBackground(new java.awt.Color(204, 204, 204));
        customer_id1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_id1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(customer_id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 130, 310, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel16.setText("Customer ID:");
        AppointmentView.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, -1, -1));

        customer_name1.setBackground(new java.awt.Color(204, 204, 204));
        customer_name1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_name1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(customer_name1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 170, 310, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel17.setText("Customer Name:");
        AppointmentView.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, -1, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel18.setText("Doctor Name:");
        AppointmentView.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, -1, -1));

        doctor_name1.setBackground(new java.awt.Color(204, 204, 204));
        doctor_name1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        doctor_name1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(doctor_name1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 290, 310, -1));

        back3.setBackground(new java.awt.Color(221, 230, 237));
        back3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        back3.setText("Back");
        back3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        back3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back3ActionPerformed(evt);
            }
        });
        AppointmentView.add(back3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 400, 170, 40));

        enter2.setBackground(new java.awt.Color(221, 230, 237));
        enter2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        enter2.setText("Enter");
        enter2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        enter2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enter2ActionPerformed(evt);
            }
        });
        AppointmentView.add(enter2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 400, 170, 40));

        Status1.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        Status1.setText("--");
        AppointmentView.add(Status1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 360, -1, -1));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel35.setText("Date:");
        AppointmentView.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 330, -1, -1));

        date1.setBackground(new java.awt.Color(204, 204, 204));
        date1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        date1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(date1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 310, -1));

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel37.setText("Specialism:");
        AppointmentView.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, -1, -1));

        specialism1.setBackground(new java.awt.Color(204, 204, 204));
        specialism1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        specialism1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(specialism1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 210, 310, -1));

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel38.setText("Doctor ID:");
        AppointmentView.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, -1, -1));

        doctor_id1.setBackground(new java.awt.Color(204, 204, 204));
        doctor_id1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        doctor_id1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        AppointmentView.add(doctor_id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 250, 310, -1));

        Welcome.addTab("AppointmentView/edit", AppointmentView);

        AppointmentHistory.setBackground(new java.awt.Color(157, 178, 191));
        AppointmentHistory.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        checkbox4.setLabel("checkbox1");
        AppointmentHistory.add(checkbox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(382, 206, 0, 0));

        jTextField4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(27, 50, 128)));
        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 500, -1));

        search3.setBackground(new java.awt.Color(217, 217, 217));
        search3.setText("Search");
        search3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        search3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                search3ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(search3, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 69, -1));

        combocid1.setBackground(new java.awt.Color(245, 245, 245));
        combocid1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Customer ID", "C001", "C002" }));
        combocid1.setToolTipText("Customer ID");
        combocid1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combocid1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combocid1ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(combocid1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, 177, -1));

        combostatus1.setBackground(new java.awt.Color(245, 245, 245));
        combostatus1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Status", " " }));
        combostatus1.setToolTipText("Customer ID");
        combostatus1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combostatus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combostatus1ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(combostatus1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 80, 177, -1));

        combodate1.setBackground(new java.awt.Color(245, 245, 245));
        combodate1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Date", "23-12-2025" }));
        combodate1.setToolTipText("Customer ID");
        combodate1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        combodate1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combodate1ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(combodate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, 177, -1));

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel36.setText("Appointments History");
        AppointmentHistory.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(241, 13, -1, -1));

        jTable4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(27, 50, 128), 3));
        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable4.setGridColor(new java.awt.Color(27, 50, 128));
        jTable4.setSelectionBackground(new java.awt.Color(204, 204, 204));
        jScrollPane4.setViewportView(jTable4);

        AppointmentHistory.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 700, 310));

        view3.setBackground(new java.awt.Color(204, 204, 204));
        view3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        view3.setText("View");
        view3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        view3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                view3ActionPerformed(evt);
            }
        });
        AppointmentHistory.add(view3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 430, 140, -1));

        Welcome.addTab("AppointmentHist", AppointmentHistory);

        HistoryViewDetail.setBackground(new java.awt.Color(157, 178, 191));
        HistoryViewDetail.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel19.setText("Date:");
        HistoryViewDetail.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 220, -1, -1));

        customer_name2.setBackground(new java.awt.Color(204, 204, 204));
        customer_name2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_name2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        HistoryViewDetail.add(customer_name2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 310, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel20.setText("Staff ID:");
        HistoryViewDetail.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, -1, -1));

        customer_id2.setBackground(new java.awt.Color(204, 204, 204));
        customer_id2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_id2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        HistoryViewDetail.add(customer_id2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 310, -1));

        comment_text.setBackground(new java.awt.Color(204, 204, 204));
        comment_text.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comment_text.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        HistoryViewDetail.add(comment_text, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 300, 310, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel21.setText("Customer Name:");
        HistoryViewDetail.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, -1, -1));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel22.setText("Customer ID:");
        HistoryViewDetail.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, -1, -1));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel23.setText("Appointment ID:");
        HistoryViewDetail.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, -1, -1));

        appointment_id2.setBackground(new java.awt.Color(204, 204, 204));
        appointment_id2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        appointment_id2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        appointment_id2.setCaretColor(new java.awt.Color(204, 204, 204));
        HistoryViewDetail.add(appointment_id2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 310, -1));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel24.setText("Customer Comment:");
        HistoryViewDetail.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 300, -1, -1));

        enter1.setBackground(new java.awt.Color(221, 230, 237));
        enter1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        enter1.setText("Enter Charges / Feedback");
        enter1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        enter1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enter1ActionPerformed(evt);
            }
        });
        HistoryViewDetail.add(enter1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 360, 260, 40));

        staff_id2.setBackground(new java.awt.Color(204, 204, 204));
        staff_id2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        staff_id2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        HistoryViewDetail.add(staff_id2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 310, -1));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel25.setText("Appointments");
        HistoryViewDetail.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, -1, -1));

        back2.setBackground(new java.awt.Color(221, 230, 237));
        back2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        back2.setText("Back");
        back2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        back2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back2ActionPerformed(evt);
            }
        });
        HistoryViewDetail.add(back2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 170, 40));

        Status.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        HistoryViewDetail.add(Status, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 260, -1, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel27.setText("Status:");
        HistoryViewDetail.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, -1, -1));

        date3.setBackground(new java.awt.Color(204, 204, 204));
        date3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        date3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        HistoryViewDetail.add(date3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 220, 310, -1));

        Welcome.addTab("ViewDetail", HistoryViewDetail);

        ChargesFeedback.setBackground(new java.awt.Color(157, 178, 191));
        ChargesFeedback.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel26.setText("Enter Charges (RM):");
        ChargesFeedback.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, -1, -1));

        customer_name3.setBackground(new java.awt.Color(204, 204, 204));
        customer_name3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_name3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        ChargesFeedback.add(customer_name3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 310, -1));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel28.setText("Staff ID:");
        ChargesFeedback.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, -1, -1));

        customer_id3.setBackground(new java.awt.Color(204, 204, 204));
        customer_id3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        customer_id3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        ChargesFeedback.add(customer_id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 310, -1));

        feedback.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        ChargesFeedback.add(feedback, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 260, 340, 70));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel29.setText("Customer Name:");
        ChargesFeedback.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, -1, -1));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel30.setText("Customer ID:");
        ChargesFeedback.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, -1, -1));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel31.setText("Appointment ID:");
        ChargesFeedback.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, -1, -1));

        appointment_id3.setBackground(new java.awt.Color(204, 204, 204));
        appointment_id3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        appointment_id3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        appointment_id3.setCaretColor(new java.awt.Color(204, 204, 204));
        ChargesFeedback.add(appointment_id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 310, -1));

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        jLabel32.setText("Enter Feedback:");
        ChargesFeedback.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 260, -1, -1));

        staff_id3.setBackground(new java.awt.Color(204, 204, 204));
        staff_id3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        staff_id3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        ChargesFeedback.add(staff_id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 310, -1));

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel33.setText("Appointments");
        ChargesFeedback.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, -1, -1));

        charges.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        charges.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        charges.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                chargesFocusLost(evt);
            }
        });
        ChargesFeedback.add(charges, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 220, 310, -1));

        back4.setBackground(new java.awt.Color(221, 230, 237));
        back4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        back4.setText("Back");
        back4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        back4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back4ActionPerformed(evt);
            }
        });
        ChargesFeedback.add(back4, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 170, 40));

        enter3.setBackground(new java.awt.Color(221, 230, 237));
        enter3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        enter3.setText("Enter");
        enter3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 4));
        enter3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enter3ActionPerformed(evt);
            }
        });
        ChargesFeedback.add(enter3, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 360, 170, 40));

        Welcome.addTab("ChargesNfeedback", ChargesFeedback);

        Update.setBackground(new java.awt.Color(157, 178, 191));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Password:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Doctor ID:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setText("Update Profile");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Gender:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Email:");

        save.setBackground(new java.awt.Color(204, 204, 204));
        save.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        save.setText("Save Changes");
        save.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Name:");

        cbeditgender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        cbeditgender.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));

        lbid.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel39.setText("Specialism:");

        cbeditspecial.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cardiology", "Neurology", "Pediatrics", "Orthopedics" }));
        cbeditspecial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));

        tbeditpassword.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        tbeditname.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        tbeditemail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        javax.swing.GroupLayout UpdateLayout = new javax.swing.GroupLayout(Update);
        Update.setLayout(UpdateLayout);
        UpdateLayout.setHorizontalGroup(
            UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, UpdateLayout.createSequentialGroup()
                .addGap(0, 305, Short.MAX_VALUE)
                .addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(254, 254, 254))
            .addGroup(UpdateLayout.createSequentialGroup()
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(UpdateLayout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel39))
                        .addGap(18, 18, 18)
                        .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbid)
                            .addComponent(cbeditgender, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbeditspecial, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tbeditname, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE)
                            .addComponent(tbeditemail)
                            .addComponent(tbeditpassword)))
                    .addGroup(UpdateLayout.createSequentialGroup()
                        .addGap(251, 251, 251)
                        .addComponent(jLabel8)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        UpdateLayout.setVerticalGroup(
            UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(UpdateLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel8)
                .addGap(20, 20, 20)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lbid))
                .addGap(18, 18, 18)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(tbeditname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbeditgender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(24, 24, 24)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel39)
                    .addComponent(cbeditspecial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(tbeditemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(UpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(tbeditpassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(59, Short.MAX_VALUE))
        );

        Welcome.addTab("Update", Update);

        jPanel1.add(Welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 110, 740, 520));
        Welcome.getAccessibleContext().setAccessibleName("Welcome");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("APU Medical Center");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(365, 41, -1, 37));

        yourappointment.setBackground(new java.awt.Color(157, 178, 191));
        yourappointment.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        yourappointment.setText("Your Appointment");
        yourappointment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        yourappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                yourappointmentActionPerformed(evt);
            }
        });
        jPanel1.add(yourappointment, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 308, 190, 45));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/apumedical1/pkg0/medicalife (165 x 169 px).png"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, 174));

        updateprofile.setBackground(new java.awt.Color(157, 178, 191));
        updateprofile.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        updateprofile.setText("Update Profile");
        updateprofile.setToolTipText("");
        updateprofile.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        updateprofile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateprofileActionPerformed(evt);
            }
        });
        jPanel1.add(updateprofile, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 438, 190, 45));

        appointmenthistory.setBackground(new java.awt.Color(157, 178, 191));
        appointmenthistory.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        appointmenthistory.setText("Appointment History");
        appointmenthistory.setToolTipText("");
        appointmenthistory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 3));
        appointmenthistory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                appointmenthistoryActionPerformed(evt);
            }
        });
        jPanel1.add(appointmenthistory, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 368, -1, 45));

        bnlogout.setBackground(new java.awt.Color(157, 178, 191));
        bnlogout.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bnlogout.setText("Log Out");
        bnlogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bnlogoutActionPerformed(evt);
            }
        });
        jPanel1.add(bnlogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 20, 180, 50));

        jtime.setBackground(new java.awt.Color(221, 230, 237));
        jtime.setBorder(null);
        jtime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtimeActionPerformed(evt);
            }
        });
        jPanel1.add(jtime, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 130, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1010, 640));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void yourappointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_yourappointmentActionPerformed
        // TODO add your handling code here:
        Welcome.setSelectedIndex(1);
    }//GEN-LAST:event_yourappointmentActionPerformed

    private void updateprofileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateprofileActionPerformed
        // TODO add your handling code here:
        Welcome.setSelectedIndex(6);
        DoctorLoader loader = new DoctorLoader();
        ArrayList<String[]> list = loader.loadData();
        String[][] data = new String[list.size()][];
        for (String [] row : list) {
            if(row[0].equals(id))
            {
                
                lbid.setText(id);
                tbeditname.setText(row[1]);
                tbeditemail.setText(row[4]);
                tbeditpassword.setText(row[5]);
                String Gender = row[2];
                if (Gender.equals("Male"))
                {
                    cbeditgender.setSelectedIndex(0);
                }
                else if (Gender.equals("Female"))
                {
                    cbeditgender.setSelectedIndex(1);
                }
                String Special = row[3];
                switch (Special)
                {
                    case "Cardiology" -> cbeditspecial.setSelectedIndex(0);
                    case "Neurology" -> cbeditspecial.setSelectedIndex(1);
                    case "Pediatrics" -> cbeditspecial.setSelectedIndex(2);
                    case "Orthopedics" -> cbeditspecial.setSelectedIndex(3);
                }
            }
            
        }
    }//GEN-LAST:event_updateprofileActionPerformed

    private void appointmenthistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_appointmenthistoryActionPerformed
        // TODO add your handling code here:
       Welcome.setSelectedIndex(3);
    }//GEN-LAST:event_appointmenthistoryActionPerformed

    private void back4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back4ActionPerformed
        // TODO add your handling code here:
        Welcome.setSelectedIndex(4);
    }//GEN-LAST:event_back4ActionPerformed

    private void back2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back2ActionPerformed
        // TODO add your handling code here:
        Welcome.setSelectedIndex(3);
    }//GEN-LAST:event_back2ActionPerformed

    private void enter1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enter1ActionPerformed
        // TODO add your handling code here:
        String status = Status.getText();
        if (status.equals("Paid"))
        {
             JOptionPane.showMessageDialog(this, "Appointment already paid!");
        }
        else if (status.equals("Unpaid"))
        {
            String appointmentId = appointment_id2.getText();
            showFeedbackInterface(appointmentId);
            Welcome.setSelectedIndex(5);
        }
        
    }//GEN-LAST:event_enter1ActionPerformed

    private void enter2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enter2ActionPerformed
        // TODO add your handling code here:
    // directly call your method
        updateAppointmentInFile("Appointment.txt");

    // go back to tab 1
        Welcome.setSelectedIndex(1);
    }//GEN-LAST:event_enter2ActionPerformed

    private void back3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back3ActionPerformed
        // TODO add your handling code here:
        Welcome.setSelectedIndex(1);
    }//GEN-LAST:event_back3ActionPerformed

    private void view1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_view1ActionPerformed
        // TODO add your handling code here:
    int selectedRow = jTable2.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row first!");
        return;
    }

    int modelRow = jTable2.convertRowIndexToModel(selectedRow);
    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();

    appointment_id1.setText(model.getValueAt(modelRow, 0).toString());
    staff_id1.setText(model.getValueAt(modelRow, 1).toString());
    customer_id1.setText(model.getValueAt(modelRow, 2).toString());
    customer_name1.setText(model.getValueAt(modelRow, 3).toString());
    specialism1.setText(model.getValueAt(modelRow, 4).toString());
    doctor_id1.setText(model.getValueAt(modelRow, 5).toString());
    doctor_name1.setText(model.getValueAt(modelRow, 6).toString());
    date1.setText(model.getValueAt(modelRow, 7).toString());
    Status1.setText(model.getValueAt(modelRow, 8).toString()); // read-only

    // switch to the details tab/panel
    Welcome.setSelectedIndex(2);
    }//GEN-LAST:event_view1ActionPerformed

    private void combodateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combodateActionPerformed
        // TODO add your handling code here:
        applyFilters();
    }//GEN-LAST:event_combodateActionPerformed

    private void combostatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combostatusActionPerformed
        // TODO add your handling code here:
        applyFilters();
    }//GEN-LAST:event_combostatusActionPerformed

    private void combocidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combocidActionPerformed
        // TODO add your handling code here:
        applyFilters();
    }//GEN-LAST:event_combocidActionPerformed

    private void search1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_search1ActionPerformed
        // TODO add your handling code here:
        applySearchFilter();
    }//GEN-LAST:event_search1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void search3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_search3ActionPerformed
        applyHistorySearchFilter();
    }//GEN-LAST:event_search3ActionPerformed

    private void combocid1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combocid1ActionPerformed
        // TODO add your handling code here:
        applyHistoryFilters();
    }//GEN-LAST:event_combocid1ActionPerformed

    private void combostatus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combostatus1ActionPerformed
        // TODO add your handling code here:
        applyHistoryFilters();
    }//GEN-LAST:event_combostatus1ActionPerformed

    private void combodate1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combodate1ActionPerformed
        // TODO add your handling code here:
        applyHistoryFilters();
    }//GEN-LAST:event_combodate1ActionPerformed

    private void view3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_view3ActionPerformed
        // TODO add your handling code here:
        int selectedRow = jTable4.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row!");
            return;
        }
        String appointmentId = jTable4.getValueAt(selectedRow, 0).toString();
        showCommentForSelectedAppointment();
        Welcome.setSelectedIndex(4);
        //showFeedbackInterface(appointmentId);
        //Welcome.setSelectedIndex(4);
    }//GEN-LAST:event_view3ActionPerformed

    private void enter3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enter3ActionPerformed
        // TODO add your handling code here:
        String appointmentId = appointment_id3.getText().trim();
        String chargeText = charges.getText().trim();
        String feedbackText = feedback.getText().trim();

        if (appointmentId.isEmpty() || chargeText.isEmpty() || feedbackText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter charges and feedback!");
            return;
        }

        doctorMethods.saveOrUpdateCharge("Charge.txt", appointmentId, chargeText, id);
        doctorMethods.saveOrUpdateFeedback("Feedback.txt", appointmentId, feedbackText,
                id, name, customer_id3.getText().trim(), customer_name3.getText().trim(), chargeText);

        doctorMethods.loadAppointmentsWithStatusForHistory(jTable4,
                "Appointment.txt", "Payment.txt", "Charge.txt", "Feedback.txt", "Comment.txt");

        JOptionPane.showMessageDialog(this, "Charges & Feedback saved successfully!");
        charges.setText("");
        feedback.setText("");
        Welcome.setSelectedIndex(3);
    }//GEN-LAST:event_enter3ActionPerformed

    private void bnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bnlogoutActionPerformed
           // TODO add your handling code here:
        LoginForm objl = new LoginForm();
        objl.setVisible(true);
        this.setVisible(false);
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new DoctorForm("Default Doctor", "D001").setVisible(true));
    }//GEN-LAST:event_bnlogoutActionPerformed

    private void chargesFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_chargesFocusLost
        // TODO add your handling code here:
        try {
        String input = charges.getText().trim();
        int number = Integer.parseInt(input); // try convert
        JOptionPane.showMessageDialog(this, "Valid integer: " + number);
        } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "❌ Please enter a valid integer!");
        charges.setText(""); // clear wrong input
        charges.requestFocus(); // put cursor back
    }
    }//GEN-LAST:event_chargesFocusLost

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        // TODO add your handling code here:
        String id = lbid.getText();
        String name = tbeditname.getText();
        String email = tbeditemail.getText();
        String gender = cbeditgender.getSelectedItem().toString();
        String special = cbeditspecial.getSelectedItem().toString();
        String password = tbeditpassword.getText();
        DoctorRegister objl = new DoctorRegister(id,name,gender,special,email,password);
        String status = objl.doctorupdate();
        JOptionPane.showMessageDialog(this, status , "Message", JOptionPane.INFORMATION_MESSAGE);
        Welcome.setSelectedIndex(0);
    }//GEN-LAST:event_saveActionPerformed

    private void jtimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtimeActionPerformed
        // TODO add your handling code here:
        java.awt.Color[] colors = {
            java.awt.Color.RED,
            java.awt.Color.BLUE,
            java.awt.Color.YELLOW,
            java.awt.Color.GREEN,
            java.awt.Color.BLACK
        };
        jtime.setForeground(colors[colorIndex]);
        colorIndex = (colorIndex + 1) % colors.length;
    }//GEN-LAST:event_jtimeActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Appointment;
    private javax.swing.JPanel AppointmentHistory;
    private javax.swing.JPanel AppointmentView;
    private javax.swing.JPanel ChargesFeedback;
    private javax.swing.JPanel HistoryViewDetail;
    private javax.swing.JLabel Status;
    private javax.swing.JLabel Status1;
    private javax.swing.JPanel Update;
    private javax.swing.JTabbedPane Welcome;
    private javax.swing.JPanel WelcomePage;
    private javax.swing.JTextField appointment_id1;
    private javax.swing.JTextField appointment_id2;
    private javax.swing.JTextField appointment_id3;
    private javax.swing.JButton appointmenthistory;
    private javax.swing.JButton back2;
    private javax.swing.JButton back3;
    private javax.swing.JButton back4;
    private javax.swing.JButton bnlogout;
    private javax.swing.JComboBox<String> cbeditgender;
    private javax.swing.JComboBox<String> cbeditspecial;
    private javax.swing.JTextField charges;
    private java.awt.Checkbox checkbox2;
    private java.awt.Checkbox checkbox4;
    private javax.swing.JComboBox<String> combocid;
    private javax.swing.JComboBox<String> combocid1;
    private javax.swing.JComboBox<String> combodate;
    private javax.swing.JComboBox<String> combodate1;
    private javax.swing.JComboBox<String> combostatus;
    private javax.swing.JComboBox<String> combostatus1;
    private javax.swing.JTextField comment_text;
    private javax.swing.JTextField customer_id1;
    private javax.swing.JTextField customer_id2;
    private javax.swing.JTextField customer_id3;
    private javax.swing.JTextField customer_name1;
    private javax.swing.JTextField customer_name2;
    private javax.swing.JTextField customer_name3;
    private javax.swing.JTextField date1;
    private javax.swing.JTextField date3;
    private javax.swing.JTextField doctor_id1;
    private javax.swing.JTextField doctor_name1;
    private javax.swing.JButton enter1;
    private javax.swing.JButton enter2;
    private javax.swing.JButton enter3;
    private javax.swing.JTextField feedback;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable4;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JButton jtime;
    private javax.swing.JLabel lbid;
    private java.awt.Label lbl1;
    private java.awt.Label lbwelcome;
    private javax.swing.JButton save;
    private javax.swing.JButton search1;
    private javax.swing.JButton search3;
    private javax.swing.JTextField specialism1;
    private javax.swing.JTextField staff_id1;
    private javax.swing.JTextField staff_id2;
    private javax.swing.JTextField staff_id3;
    private javax.swing.JTextField tbeditemail;
    private javax.swing.JTextField tbeditname;
    private javax.swing.JTextField tbeditpassword;
    private javax.swing.JButton updateprofile;
    private javax.swing.JButton view1;
    private javax.swing.JButton view3;
    private javax.swing.JButton yourappointment;
    // End of variables declaration//GEN-END:variables
}
