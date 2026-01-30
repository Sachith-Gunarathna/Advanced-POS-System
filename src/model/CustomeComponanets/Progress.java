package model.CustomeComponanets;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JProgressBar;

public class Progress extends JProgressBar {

    private final ProgressCircleUI ui;

    public Progress() {
        setOpaque(false);
        setStringPainted(true);
        ui = new ProgressCircleUI();
        setUI(ui);
        setPreferredSize(new java.awt.Dimension(120, 120));
        
       
        setForeground(new Color(0, 102, 204)); // Nice blue
        setBackground(new Color(240, 240, 240)); // Light gray
        setTextColor(Color.WHITE);
    }

    @Override
    public String getString() {
        double animatedValue = (double) (getValue() * ui.getAnimate());
        return "Rs. "+ String.valueOf(animatedValue);
    }

    public void start() {
        ui.start();
    }
    
    public void stop() {
        ui.stop();
    }
    
    public void setBorderThickness(int thickness) {
        ui.setBorderThickness(thickness);
    }
    
    public int getBorderThickness() {
        return ui.getBorderThickness();
    }
    
    public void setProgressSize(int size, int borderThickness) {
        setPreferredSize(new java.awt.Dimension(size, size));
        setBorderThickness(borderThickness);
        revalidate();
        repaint();
    }
    
    public void setProgressSize(int size) {
        int border = Math.max(10, size / 8);
        setProgressSize(size, border);
        
        // Auto-adjust font size based on progress bar size
        int fontSize = Math.max(12, size / 8);
        setTextFont(new Font("SansSerif", Font.BOLD, fontSize));
    }
    
    // Text color methods
    public void setTextColor(Color color) {
        ui.setTextColor(color);
        repaint();
    }
    
    public Color getTextColor() {
        return ui.getTextColor();
    }
    
    // Text font methods
    public void setTextFont(Font font) {
        ui.setTextFont(font);
        repaint();
    }
    
    public Font getTextFont() {
        return ui.getTextFont();
    }
    
    // Text shadow methods
    public void setShowTextShadow(boolean show) {
        ui.setShowTextShadow(show);
        repaint();
    }
    
    public boolean isShowTextShadow() {
        return ui.isShowTextShadow();
    }
    
    // Convenience method to set complete style
    public void setProgressStyle(int size, int borderThickness, Color progressColor, 
                               Color backgroundColor, Color textColor, Font textFont) {
        setProgressSize(size, borderThickness);
        setForeground(progressColor);
        setBackground(backgroundColor);
        setTextColor(textColor);
        setTextFont(textFont);
    }
    
    // Auto-contrast text color based on background
    public void setAutoTextColor() {
        Color bgColor = getBackground();
        double luminance = (0.299 * bgColor.getRed() + 
                          0.587 * bgColor.getGreen() + 
                          0.114 * bgColor.getBlue()) / 255;
        
        if (luminance > 0.5) {
            setTextColor(Color.BLACK);
        } else {
            setTextColor(Color.WHITE);
        }
    }
    
    // Quick style presets
    public void setDarkStyle() {
        setBackground(new Color(50, 50, 50));
        setForeground(new Color(0, 150, 136)); // Teal
        setTextColor(Color.WHITE);
        setShowTextShadow(true);
    }
    
    public void setLightStyle() {
        setBackground(new Color(240, 240, 240));
        setForeground(new Color(33, 150, 243)); // Blue
        setTextColor(Color.BLACK);
        setShowTextShadow(false);
    }
    
    public void setModernStyle() {
        setBackground(new Color(30, 30, 30));
        setForeground(new Color(103, 58, 183)); // Purple
        setTextColor(new Color(255, 255, 255));
        setShowTextShadow(true);
    }
}