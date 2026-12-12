/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package LogInAndRegisterSystem.gui;

/**
 *
 * @author rinx
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import LogInAndRegisterSystem.gui.LogIn;
import LogInAndRegisterSystem.gui.Registration;
import Effects.RoundedPanel;

public class LogInAndRegistration extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LogInAndRegistration.class.getName());

    /**
     * Creates new form LogInAndRegistration
     */
    private static final int HEADER_H = 105;

    private javax.swing.ImageIcon loadIconByHeight(String path, int h) {
        java.net.URL url = getClass().getResource(path);
        if (url == null) {
            System.err.println("Image not found: " + path);
            return null;
        }
        javax.swing.ImageIcon raw = new javax.swing.ImageIcon(url);
        int w = raw.getIconWidth() * h / raw.getIconHeight();
        return new javax.swing.ImageIcon(
                raw.getImage().getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH));
    }

    private javax.swing.JPanel buildHeader() {
        javax.swing.JPanel header = new javax.swing.JPanel(null);
        header.setOpaque(false);
        header.setPreferredSize(new java.awt.Dimension(W, HEADER_H));

        // logo: top-left, aligned with the card's left edge
        javax.swing.ImageIcon logoIcon = loadIconByHeight("/assets/logo.png", 80);
        javax.swing.JLabel lblLogo = new javax.swing.JLabel(logoIcon);
        if (logoIcon != null) {
            lblLogo.setBounds(0, (HEADER_H - 80) / 2, logoIcon.getIconWidth(), 80);
        }

        // title: centered over the card
        javax.swing.ImageIcon titleIcon = loadIconByHeight("/assets/title.png", 100);
        javax.swing.JLabel lblTitle = new javax.swing.JLabel(titleIcon);
        if (titleIcon != null) {
            lblTitle.setBounds((W - titleIcon.getIconWidth()) / 2,
                    (HEADER_H - 100) / 2, titleIcon.getIconWidth(), 100);
        }

        header.add(lblLogo);
        header.add(lblTitle);
        return header;
    }
    
    
    private LogIn logIn;
    private Registration registration;
    private Timer timer;
    private JPanel cover;
    
    //FOR TRANSITION
    private static int step=10;
    private static int delay = 20;
    
    //SIZES OF LOG IN AND REGISTRATION INSIDE OF THIS SYSTEM
    private static final int PANEL_W = 505;
    private static final int H = 519;
    private static final int W = PANEL_W * 2;
    
    
    public LogInAndRegistration() {
        initComponents();
        setSize(1107, 680);
        setLocationRelativeTo(null);
        setUpPanels();
    }
    
    private void setUpPanels(){
        getContentPane().removeAll();
        getContentPane().setBackground(java.awt.Color.WHITE);
        getContentPane().setLayout(new GridBagLayout());
        
        pnlContainer.removeAll();
        pnlContainer.setLayout(null);
        pnlContainer.setPreferredSize(new Dimension(W, H));
        getContentPane().add(pnlContainer);
        
        logIn = new LogIn(this);
        registration = new Registration(this);
        
        cover = new JPanel();
        cover.setBackground(new Color(52, 152, 219));
        
        logIn.setBounds(0, 0, PANEL_W, H);
        registration.setBounds(PANEL_W, 0, PANEL_W, H);
        cover.setBounds(0, 0, PANEL_W, H);
        
        getContentPane().removeAll();
        getContentPane().setLayout(new java.awt.GridBagLayout());
        
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        
        gbc.gridy = 0;
        getContentPane().add(buildHeader(), gbc);
        
        gbc.gridy = 1;
        getContentPane().add(pnlContainer, gbc);
        
        pnlContainer.add(cover);
        pnlContainer.add(logIn);
        pnlContainer.add(registration);
        pnlContainer.setComponentZOrder(cover, 0);
        
        getContentPane().revalidate();
        getContentPane().repaint();
        
        logIn.setVisible(false);
    }
    
    void slide(boolean toRegistration) {
        if(timer != null && timer.isRunning()) return;
        logIn.setVisible(true);
        registration.setVisible(true);
        
        final int target = toRegistration ? 0 : PANEL_W;
        final int dir = target < cover.getX() ? -1 : 1;
        
        timer = new Timer(10, e -> {
           int x = cover.getX();
           int step = Math.max(2, Math.abs(target - x) / 2);
           int nx = x + dir * step;
           
           if((dir < 0 && nx <= target ) || (dir > 0 && nx >= target)){
               nx = target;
               timer.stop();
               (toRegistration ? logIn : registration).setVisible(false);
           }
           cover.setLocation(nx, 0);
        });
        timer.start();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlContainer = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        title = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1107, 750));
        setResizable(false);

        pnlContainer.setBackground(new java.awt.Color(255, 255, 255));
        pnlContainer.setPreferredSize(new java.awt.Dimension(1107, 680));
        pnlContainer.setLayout(null);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/logo.png"))); // NOI18N
        logo.setText("logo");
        pnlContainer.add(logo);
        logo.setBounds(30, 40, 119, 118);

        title.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/title.png"))); // NOI18N
        title.setText("title");
        pnlContainer.add(title);
        title.setBounds(380, 20, 281, 179);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlContainer, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LogInAndRegistration().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel logo;
    private javax.swing.JPanel pnlContainer;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables

    
}
