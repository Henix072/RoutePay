/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package LogInAndRegisterSystem.gui;

/**
 *
 * @author rinx
 */
import Effects.RoundedPanel;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import LogInAndRegisterSystem.gui.LogInAndRegistration;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Registration extends RoundedPanel {

    public static ArrayList<String[]> accounts = new ArrayList<>();

    /**
     * Creates new form Registration
     */
    private LogInAndRegistration main;

    public Registration() {
        initComponents();

        //PADDING FOR TEXT FIELDS
        Border fieldBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(0, 12, 0, 12));

        txtFName.setBorder(fieldBorder);
        txtLName.setBorder(fieldBorder);
        txtUser.setBorder(fieldBorder);
        pwd.setBorder(fieldBorder);
        pwdReEnter.setBorder(fieldBorder);

        //PLACEHOLDER FOR FULL NAME TEXT FIELD
        txtFName.setText("First Name");
        txtFName.setForeground(Color.gray);

        txtFName.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtFName.getText().equals("First Name")) {
                    txtFName.setText("");
                    txtFName.setForeground(Color.black);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtFName.getText().isEmpty()) {
                    txtFName.setText("First Name");
                    txtFName.setForeground(Color.gray);
                }
            }
        });

        //PLACEHOLDER FOR EMAIL TEXT FIELD
        txtLName.setText("Last Name");
        txtLName.setForeground(Color.gray);

        txtLName.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtLName.getText().equals("Last Name")) {
                    txtLName.setText("");
                    txtLName.setForeground(Color.gray);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtLName.getText().isEmpty()) {
                    txtLName.setText("Last Name");
                    txtLName.setForeground(Color.gray);
                }
            }
        });

        //PLACEHOLDER FOR USERNAME TEXT FIELD
        txtUser.setText("Username");
        txtUser.setForeground(Color.gray);

        txtUser.addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtUser.getText().equals("Username")) {
                    txtUser.setText("");
                    txtUser.setForeground(Color.black);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtUser.getText().isEmpty()) {
                    txtUser.setText("Username");
                    txtUser.setForeground(Color.gray);
                }
            }
        });

        //PLACEHOLDER FOR PASSWORD TEXT FIELD
        pwd.setText("Password");
        pwd.setEchoChar((char) 0);
        pwd.setForeground(Color.gray);

        pwd.addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                String password = new String(pwd.getPassword());

                if (password.equals("Password")) {
                    pwd.setText("");
                    pwd.setEchoChar('•');
                    pwd.setForeground(Color.black);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (pwd.getPassword().length == 0) {
                    pwd.setText("Password");
                    pwd.setEchoChar((char) 0);
                    pwd.setForeground(Color.gray);
                }
            }
        });

        //PLACEHOLDER FOR RE-ENTER PASSWORD TXT FIELD
        pwdReEnter.setText("Re-Enter Password");
        pwdReEnter.setEchoChar((char) 0);
        pwdReEnter.setForeground(Color.gray);

        pwdReEnter.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                String reEnter = new String(pwdReEnter.getPassword());

                if (reEnter.equals("Re-Enter Password")) {
                    pwdReEnter.setText("");
                    pwdReEnter.setEchoChar('•');
                    pwdReEnter.setForeground(Color.black);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (pwdReEnter.getPassword().length == 0) {
                    pwdReEnter.setText("Re-Enter Password");
                    pwdReEnter.setEchoChar((char) 0);
                    pwdReEnter.setForeground(Color.gray);
                }
            }
        });
    }

    Registration(LogInAndRegistration main) {
        this();
        this.main = main;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblRegistration = new javax.swing.JLabel();
        lblDescLogIn = new javax.swing.JLabel();
        lblLogIn = new javax.swing.JLabel();
        txtFName = new javax.swing.JTextField();
        txtLName = new javax.swing.JTextField();
        txtUser = new javax.swing.JTextField();
        pwd = new javax.swing.JPasswordField();
        pwdReEnter = new javax.swing.JPasswordField();
        btnRegister = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        lblRegistration.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblRegistration.setForeground(new java.awt.Color(0, 153, 255));
        lblRegistration.setText("Registration");

        lblDescLogIn.setFont(new java.awt.Font("Liberation Sans", 0, 17)); // NOI18N
        lblDescLogIn.setText("Already have an account?");

        lblLogIn.setFont(new java.awt.Font("Liberation Sans", 0, 17)); // NOI18N
        lblLogIn.setForeground(new java.awt.Color(0, 153, 204));
        lblLogIn.setText("Log In Here");
        lblLogIn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLogInMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblLogInMouseEntered(evt);
            }
        });

        txtFName.setFont(new java.awt.Font("URW Gothic", 0, 15)); // NOI18N
        txtFName.setText("First Name");
        txtFName.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLName.setFont(new java.awt.Font("URW Gothic", 0, 15)); // NOI18N
        txtLName.setText("Last Name");
        txtLName.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtUser.setFont(new java.awt.Font("URW Gothic", 0, 15)); // NOI18N
        txtUser.setText("Username");
        txtUser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        pwd.setFont(new java.awt.Font("URW Gothic", 0, 15)); // NOI18N
        pwd.setText("Password");
        pwd.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        pwdReEnter.setFont(new java.awt.Font("URW Gothic", 0, 15)); // NOI18N
        pwdReEnter.setText("Re-Enter Password");
        pwdReEnter.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnRegister.setBackground(new java.awt.Color(0, 153, 255));
        btnRegister.setFont(new java.awt.Font("URW Gothic", 1, 18)); // NOI18N
        btnRegister.setForeground(new java.awt.Color(255, 255, 255));
        btnRegister.setText("Register");
        btnRegister.setBorder(null);
        btnRegister.addActionListener(this::btnRegisterActionPerformed);

        btnClear.setBackground(new java.awt.Color(0, 153, 255));
        btnClear.setFont(new java.awt.Font("URW Gothic", 1, 18)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear");
        btnClear.setBorder(null);
        btnClear.addActionListener(this::btnClearActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblRegistration)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblDescLogIn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblLogIn))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pwd)
                        .addComponent(txtUser, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(txtFName, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(38, 38, 38)
                            .addComponent(txtLName, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(pwdReEnter)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblRegistration)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDescLogIn)
                    .addComponent(lblLogIn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFName, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLName, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(txtUser, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pwd, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pwdReEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(41, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void lblLogInMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLogInMouseClicked
        // TODO add your handling code here:
        main.slide(false);
    }//GEN-LAST:event_lblLogInMouseClicked

    private void lblLogInMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLogInMouseEntered
        // TODO add your handling code here:
        lblLogIn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }//GEN-LAST:event_lblLogInMouseEntered

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        String fName = txtFName.getText();
        String lName = txtLName.getText();
        String username = txtUser.getText();
        String pass = new String(pwd.getPassword());
        String re_pass = new String(pwdReEnter.getPassword());

        //incomplete
        if (fName.trim().isEmpty() || lName.trim().isEmpty() || username.trim().isEmpty()
                || pass.isEmpty() || re_pass.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please complete all fields!");
            return;
        } else{
            // Save account
            accounts.add(new String[]{username, pass, fName, lName});
            JOptionPane.showMessageDialog(this, "Registration Successful! Welcome, " + fName + " " + lName);
        }
        
        //duplicate
        for (String[] account : accounts) {
            if (account[0].equalsIgnoreCase(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists");
                return;
            }
        }

        //pass
        if (!pass.equals(re_pass)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtFName.setText("");
        txtLName.setText("");
        txtUser.setText("");
        pwd.setText("");
        pwdReEnter.setText("");        // TODO add your handling code here:
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel lblDescLogIn;
    private javax.swing.JLabel lblLogIn;
    private javax.swing.JLabel lblRegistration;
    private javax.swing.JPasswordField pwd;
    private javax.swing.JPasswordField pwdReEnter;
    private javax.swing.JTextField txtFName;
    private javax.swing.JTextField txtLName;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
