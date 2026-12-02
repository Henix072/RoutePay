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
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class RoundedPanel extends JPanel{
    private int radius =30;
    
    public RoundedPanel(){
        setOpaque(false);
    }
    
    public RoundedPanel(int radius){
        this.radius = radius;
        setOpaque(false);
    }
    
    public int getRadius(){
        return radius;
    }
    
    public void setRadius(int radius){
        this.radius = Math.max(0, radius);
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        
        Graphics2D g2 = (Graphics2D) g.create();
        
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );
        
        g2.setColor(getBackground());

        g2.fillRoundRect(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        );

        g2.dispose();
    }
}
