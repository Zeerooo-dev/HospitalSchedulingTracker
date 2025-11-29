package ui;

import models.*;
import system.HospitalSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HospitalGUI extends JFrame {

    private HospitalSystem system = new HospitalSystem();
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    public HospitalGUI() {
        setTitle("Hospital Management System");
        setSize(950, 600); // Made slightly wider for the new column
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // -- Initialize Screens --
        JPanel loginPanel = createLoginPanel();
        JPanel doctorPanel = createDoctorPanel();
        JPanel nursePanel = createNursePanel();

        // -- Add to Card Layout --
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(doctorPanel, "DOCTOR");
        mainPanel.add(nursePanel, "NURSE");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }

    // ================= HELPER: VALIDATION =================
    private boolean isNumeric(String str) {
        return str != null && str.matches("\\d+"); 
    }

    private JTextField createSmallField() {
        JTextField field = new JTextField(15);
        field.setPreferredSize(new Dimension(200, 30));
        return field;
    }
    // ======================================================

    // --- SCREEN 1: LOGIN ---
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel title = new JLabel("Hospital System Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JTextField idField = createSmallField();
        JTextField nameField = createSmallField();
        
        String[] roles = {"Doctor", "Nurse"};
        JComboBox<String> roleBox = new JComboBox<>(roles);
        roleBox.setPreferredSize(new Dimension(200, 30));

        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(100, 35));
        loginBtn.setBackground(new Color(70, 130, 180));
        loginBtn.setForeground(Color.BLACK);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; panel.add(title, gbc);
        
        gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 1; gbc.gridx = 0; panel.add(new JLabel("User ID (Numbers):"), gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1; panel.add(idField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 2; gbc.gridx = 0; panel.add(new JLabel("Full Name:"), gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1; panel.add(nameField, gbc);

        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridy = 3; gbc.gridx = 0; panel.add(new JLabel("Role:"), gbc);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 1; panel.add(roleBox, gbc);

        gbc.anchor = GridBagConstraints.CENTER;
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2; panel.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> {
            if(idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Error: Please fill all fields.");
                return;
            }
            if (!isNumeric(idField.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Error: User ID must be a number.");
                return;
            }
            String role = (String) roleBox.getSelectedItem();
            if (role.equals("Doctor")) cardLayout.show(mainPanel, "DOCTOR");
            else cardLayout.show(mainPanel, "NURSE");
            idField.setText(""); nameField.setText("");
        });
        return panel;
    }

    // --- SCREEN 2: DOCTOR ---
    private JPanel createDoctorPanel() {
        JPanel container = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(new Color(240, 240, 240));
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logout.setPreferredSize(new Dimension(100, 30));
        logout.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));
        topBar.add(logout);
        container.add(topBar, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Add Patient
        JPanel pPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JTextField pid = createSmallField();
        JTextField pName = createSmallField();
        JTextField pRoom = createSmallField();
        JButton addPBtn = new JButton("Add Patient");
        addPBtn.setPreferredSize(new Dimension(150, 30));
        
        gbc.gridx = 0; gbc.gridy = 0; pPanel.add(new JLabel("Patient ID (Numbers):"), gbc);
        gbc.gridx = 1; pPanel.add(pid, gbc);
        gbc.gridx = 0; gbc.gridy = 1; pPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; pPanel.add(pName, gbc);
        gbc.gridx = 0; gbc.gridy = 2; pPanel.add(new JLabel("Room Number:"), gbc);
        gbc.gridx = 1; pPanel.add(pRoom, gbc);
        gbc.gridx = 1; gbc.gridy = 3; pPanel.add(addPBtn, gbc);

        addPBtn.addActionListener(e -> {
            if(pid.getText().trim().isEmpty() || pName.getText().trim().isEmpty() || pRoom.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required."); return;
            }
            if(!isNumeric(pid.getText().trim())) {
                JOptionPane.showMessageDialog(this, "ID must be a number."); return;
            }
            if(system.addPatient(pid.getText().trim(), pName.getText(), pRoom.getText())) {
                JOptionPane.showMessageDialog(this, "Patient Added!");
                pid.setText(""); pName.setText(""); pRoom.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error: ID exists.");
            }
        });

        // Prescribe
        JPanel mPanel = new JPanel(new GridBagLayout());
        JTextField mPid = createSmallField();
        JTextField mName = createSmallField();
        JTextField mDose = createSmallField();
        JTextField mTime = createSmallField();
        JButton addMBtn = new JButton("Prescribe");
        addMBtn.setPreferredSize(new Dimension(150, 30));

        gbc.gridx = 0; gbc.gridy = 0; mPanel.add(new JLabel("Patient ID (Numbers):"), gbc);
        gbc.gridx = 1; mPanel.add(mPid, gbc);
        gbc.gridx = 0; gbc.gridy = 1; mPanel.add(new JLabel("Medicine Name:"), gbc);
        gbc.gridx = 1; mPanel.add(mName, gbc);
        gbc.gridx = 0; gbc.gridy = 2; mPanel.add(new JLabel("Dosage:"), gbc);
        gbc.gridx = 1; mPanel.add(mDose, gbc);
        gbc.gridx = 0; gbc.gridy = 3; mPanel.add(new JLabel("Time:"), gbc);
        gbc.gridx = 1; mPanel.add(mTime, gbc);
        gbc.gridx = 1; gbc.gridy = 4; mPanel.add(addMBtn, gbc);

        addMBtn.addActionListener(e -> {
            if(mPid.getText().trim().isEmpty() || mName.getText().trim().isEmpty() || 
               mDose.getText().trim().isEmpty() || mTime.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields (ID, Medicine, Dosage, Time) are required."); 
                return;
            }
            if(!isNumeric(mPid.getText().trim())) {
                JOptionPane.showMessageDialog(this, "ID must be a number."); return;
            }
            
            if(system.addMedication(mPid.getText().trim(), mName.getText(), mDose.getText(), mTime.getText())) {
                JOptionPane.showMessageDialog(this, "Prescription Added!");
                mPid.setText(""); mName.setText(""); mDose.setText(""); mTime.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error: Patient not found. Register patient first.");
            }
        });

        tabbedPane.add("Register Patient", pPanel);
        tabbedPane.add("Prescribe Medicine", mPanel);
        container.add(tabbedPane, BorderLayout.CENTER);
        return container;
    }

    // --- SCREEN 3: NURSE ---
    private JPanel createNursePanel() {
        JPanel container = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(new Color(240, 240, 240));
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logout.setPreferredSize(new Dimension(100, 30));
        logout.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));
        topBar.add(logout);
        container.add(topBar, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();

        // 2. View Schedule Tab (NOW WITH ID COLUMN)
        String[] cols = {"ID", "Patient Name", "Medicine", "Dosage", "Time", "Status"};
        
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        
        JTable table = new JTable(model);
        table.setRowHeight(25);
        // Set column width for ID to be small
        table.getColumnModel().getColumn(0).setPreferredWidth(50); 
        
        JButton refreshBtn = new JButton("Refresh List");
        
        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            for (Patient p : system.getAllPatients()) {
                List<Medication> meds = p.getMedications();
                if (meds.isEmpty()) {
                    // Show patient even if no meds yet
                     model.addRow(new Object[]{p.getId(), p.getName(), "No Prescriptions", "-", "-", "-"});
                } else {
                    for (Medication m : meds) {
                        model.addRow(new Object[]{p.getId(), p.getName(), m.getMedicine(), m.getDosage(), m.getTime(), m.getStatus()});
                    }
                }
            }
        });
        JPanel viewPanel = new JPanel(new BorderLayout());
        viewPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        viewPanel.add(refreshBtn, BorderLayout.SOUTH);

        // 3. Update Status Tab
        JPanel updatePanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JTextField uPid = createSmallField();
        JTextField uMed = createSmallField();
        String[] statuses = {MedicationStatus.ADMINISTERED, MedicationStatus.ONGOING, MedicationStatus.DELAYED, MedicationStatus.MISSED};
        JComboBox<String> statusBox = new JComboBox<>(statuses);
        statusBox.setPreferredSize(new Dimension(200, 30));
        JButton updateBtn = new JButton("Update Status");
        updateBtn.setPreferredSize(new Dimension(150, 30));

        gbc.gridx = 0; gbc.gridy = 0; updatePanel.add(new JLabel("Patient ID (Numbers):"), gbc);
        gbc.gridx = 1; updatePanel.add(uPid, gbc);
        gbc.gridx = 0; gbc.gridy = 1; updatePanel.add(new JLabel("Medicine Name:"), gbc);
        gbc.gridx = 1; updatePanel.add(uMed, gbc);
        gbc.gridx = 0; gbc.gridy = 2; updatePanel.add(new JLabel("New Status:"), gbc);
        gbc.gridx = 1; updatePanel.add(statusBox, gbc);
        gbc.gridx = 1; gbc.gridy = 3; updatePanel.add(updateBtn, gbc);

        updateBtn.addActionListener(e -> {
            String pidInput = uPid.getText().trim();
            String medInput = uMed.getText().trim();

            if(!isNumeric(pidInput)) {
                JOptionPane.showMessageDialog(this, "ID must be a number."); return;
            }
            if(medInput.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the Medicine Name."); return;
            }

            // --- BETTER ERROR HANDLING ---
            // 1. Check if patient exists first
            Patient p = system.findPatient(pidInput);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Error: Patient ID " + pidInput + " does not exist.");
                return;
            }

            // 2. Try to update status
            boolean success = system.updateStatus(pidInput, medInput, (String)statusBox.getSelectedItem());
            
            if(success) {
                JOptionPane.showMessageDialog(this, "Status Updated Successfully!");
                uPid.setText(""); uMed.setText("");
            } else {
                // If patient exists but update failed, it must be the medicine name
                JOptionPane.showMessageDialog(this, "Error: Medicine '" + medInput + "' not found for this patient.\nCheck the spelling in the Schedule tab.");
            }
        });

        tabbedPane.add("View Schedule", viewPanel);
        tabbedPane.add("Update Status", updatePanel);
        container.add(tabbedPane, BorderLayout.CENTER);
        return container;
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } 
        catch (Exception e) { e.printStackTrace(); }
        SwingUtilities.invokeLater(() -> new HospitalGUI().setVisible(true));
    }
}