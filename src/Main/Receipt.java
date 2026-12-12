/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author rinx
 */
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Main.RoutePay;
import Effects.FlatButton;

public class Receipt extends JFrame {
    
    private static final Font FONT = new Font("Verdana", Font.PLAIN, 15);
    private static final Font FONT_BOLD = new Font("Verdana", Font.BOLD, 15);
    private static final Font FONT_TOTAL = new Font("Verdana", Font.BOLD, 20);

    
    public Receipt(RoutePay parent, String location, String destination,
            double distance, String discount, double discountRate,
            double baseFare, double finalFare) {
        setTitle("Route Pay - Receipt");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Show the booking screen again when the receipt closes (Done or X)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                parent.setVisible(true);
            }
        });

        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MMM dd, yyyy  hh:mm a"));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(25, 30, 20, 30));

        // Logo and title images (same as the RoutePay GUI)
        content.add(imageLabel(parent.getLogoIcon(), 110, 110));
        content.add(Box.createVerticalStrut(8));
        content.add(imageLabel(parent.getTitleIcon(), 300, 80));
        content.add(Box.createVerticalStrut(5));

        content.add(dashedLine());

        content.add(row("Location", location, FONT));
        content.add(Box.createVerticalStrut(10));
        content.add(row("Destination", destination, FONT));
        content.add(Box.createVerticalStrut(10));
        content.add(row("Distance", String.format("%.1f km", distance), FONT));
        content.add(Box.createVerticalStrut(10));
        content.add(row("Date", date, FONT));
        content.add(Box.createVerticalStrut(10));
        content.add(row("Discount", String.format("%s (%.0f%%)", discount, discountRate * 100), FONT));

        content.add(dashedLine());

        content.add(row("Base Fare", String.format("PHP %.2f", baseFare), FONT));
        content.add(Box.createVerticalStrut(10));
        content.add(row("Discount Amount", String.format("- PHP %.2f", baseFare * discountRate), FONT));

        content.add(dashedLine());

        content.add(row("FARE PRICE", String.format("PHP %.2f", finalFare), FONT_TOTAL));

        content.add(dashedLine());

        JLabel thanks = new JLabel("Thank you for riding with us!");
        thanks.setFont(FONT_BOLD);
        thanks.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(thanks);

        JButton btnDone = new FlatButton("Done",
                new Color(0, 153, 204),     // normal (matches your blue)
                new Color(0, 130, 175),     // hover
                new Color(0, 105, 145));
        btnDone.setFont(FONT_BOLD);
        btnDone.setAlignmentX(Component.CENTER_ALIGNMENT);
        Dimension btnSize = new Dimension(160, 42);
        btnDone.setPreferredSize(btnSize);
        btnDone.setMaximumSize(btnSize);
        btnDone.addActionListener(e -> dispose());
        content.add(Box.createVerticalStrut(20));
        content.add(btnDone);

        add(content);
        setSize(480, 780);
        setLocationRelativeTo(null);
    }

    // Label on the left, value on the right
    private JPanel row(String label, String value, Font font) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel left = new JLabel(label);
        JLabel right = new JLabel(value);
        left.setFont(font);
        right.setFont(font);
        panel.add(left, BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        return panel;
    }

    // Centered image scaled down to fit inside maxW x maxH, keeping its shape
    private JLabel imageLabel(Icon icon, int maxW, int maxH) {
        JLabel label = new JLabel();
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (icon instanceof ImageIcon) {
            Image img = ((ImageIcon) icon).getImage();
            int w = icon.getIconWidth();
            int h = icon.getIconHeight();
            double scale = Math.min((double) maxW / w, (double) maxH / h);
            scale = Math.min(scale, 1.0);   // never enlarge
            label.setIcon(new ImageIcon(img.getScaledInstance(
                    (int) (w * scale), (int) (h * scale), Image.SCALE_SMOOTH)));
        } else if (icon != null) {
            label.setIcon(icon);
        }
        return label;
    }

    // Dashed divider line like a real receipt
    private JComponent dashedLine() {
        JComponent line = new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT,
                        BasicStroke.JOIN_MITER, 10f, new float[]{6f}, 0f));
                g2.drawLine(0, getHeight() / 2, getWidth(), getHeight() / 2);
                g2.dispose();
            }
        };
        line.setPreferredSize(new Dimension(10, 30));
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        return line;
    }
}
