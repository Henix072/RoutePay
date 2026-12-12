/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Effects;

/**
 *
 * @author rinx
 */
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;

public class FlatButton extends javax.swing.JButton{
    private final Color normal;
    private final Color hover;
    private final Color pressed;

    // Uses the background color set in the NetBeans Properties window
    public FlatButton(String text) {
        this(text, null, null, null);
    }

    public FlatButton(String text, Color normal, Color hover, Color pressed) {
        super(text);
        this.normal = normal;
        this.hover = hover;
        this.pressed = pressed;
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setForeground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Color base = (normal != null) ? normal : getBackground();
        Color over = (hover != null) ? hover : base.darker();
        Color down = (pressed != null) ? pressed : base.darker().darker();

        if (getModel().isPressed()) {
            g2.setColor(down);
        } else if (getModel().isRollover()) {
            g2.setColor(over);
        } else {
            g2.setColor(base);
        }
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        g2.dispose();
        super.paintComponent(g);
    }
}
