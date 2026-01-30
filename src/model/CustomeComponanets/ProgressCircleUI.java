package model.CustomeComponanets;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.Timer;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class ProgressCircleUI extends BasicProgressBarUI {

    private Timer animator;
    private float animate = 0f;
    private boolean animating = false;
    private int borderThickness = 15;
    private Color textColor = Color.WHITE;
    private Font textFont = new Font("SansSerif", Font.BOLD, 36);
    private boolean showTextShadow = true;

    public float getAnimate() {
        return animate;
    }

    public void setAnimate(float animate) {
        this.animate = animate;
    }

    public int getBorderThickness() {
        return borderThickness;
    }

    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
    }

    public Color getTextColor() {
        return textColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }

    public Font getTextFont() {
        return textFont;
    }

    public void setTextFont(Font textFont) {
        this.textFont = textFont;
    }

    public boolean isShowTextShadow() {
        return showTextShadow;
    }

    public void setShowTextShadow(boolean showTextShadow) {
        this.showTextShadow = showTextShadow;
    }

    public void start() {
        if (!animating) {
            animating = true;
            animate = 0f;
            if (animator != null && animator.isRunning()) {
                animator.stop();
            }
            animator.start();
        }
    }

    public void stop() {
        if (animator != null && animator.isRunning()) {
            animator.stop();
        }
        animating = false;
    }

    @Override
    public void installUI(JComponent jc) {
        super.installUI(jc);
        
        animator = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (animate < 1f) {
                    animate += 0.03f; // Slower animation for smoother effect
                    if (animate > 1f) {
                        animate = 1f;
                    }
                    progressBar.repaint();
                } else {
                    animator.stop();
                    animating = false;
                }
            }
        });
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw background circle (track)
        Area backgroundArea = new Area(createCircle(c, 0, 0, 360));
        backgroundArea.subtract(new Area(createCircle(c, borderThickness, 0, 360)));
        g2.setColor(new Color(220, 220, 220, 100));
        g2.fill(backgroundArea);
        
        // Draw progress arc (fill)
        g2.setComposite(AlphaComposite.SrcOver);
        int progressAngle = (int) (progressBar.getPercentComplete() * 360);
        
        // Create gradient paint for progress
        GradientProgressPaint gradientPaint = createGradientPaint(c, progressBar.getForeground());
        g2.setPaint(gradientPaint.getPaint());
        
        Area progressArea = new Area(createCircle(c, 0, 90, -progressAngle * animate));
        progressArea.subtract(new Area(createCircle(c, borderThickness, 0, 360)));
        g2.fill(progressArea);
        
        // Draw text
        if (progressBar.isStringPainted()) {
            paintString(g2, c);
        }
        
        g2.dispose();
    }

    private Shape createCircle(Component c, int border, int start, double angle) {
        int width = c.getWidth();
        int height = c.getHeight();
        int size = Math.min(width, height) - border;
        int x = (width - size) / 2;
        int y = (height - size) / 2;
        return new Arc2D.Double(x, y, size, size, start, angle, Arc2D.PIE);
    }

    private void paintString(Graphics2D g2, JComponent c) {
        String progressString = progressBar.getString();
        if (progressString == null || progressString.isEmpty()) {
            return;
        }
        
        g2.setFont(textFont);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        FontMetrics fm = g2.getFontMetrics();
        int stringWidth = fm.stringWidth(progressString);
        int stringHeight = fm.getHeight();
        
        int x = (c.getWidth() - stringWidth) / 2;
        int y = (c.getHeight() - stringHeight) / 2 + fm.getAscent();
        
        // Draw text shadow for better visibility
        if (showTextShadow) {
            g2.setColor(new Color(0, 0, 0, 120));
            g2.drawString(progressString, x + 1, y + 1);
        }
        
        // Draw main text
        g2.setColor(textColor);
        g2.drawString(progressString, x, y);
    }
    
    private GradientProgressPaint createGradientPaint(JComponent c, Color baseColor) {
        Color darker = baseColor.darker();
        Color brighter = baseColor.brighter();
        return new GradientProgressPaint(
            new GradientPaint(0, 0, darker, 0, c.getHeight(), brighter)
        );
    }
    
    @Override
    public Dimension getPreferredSize(JComponent c) {
        return new Dimension(120, 120);
    }
    
    @Override
    public Dimension getMinimumSize(JComponent c) {
        return new Dimension(80, 80);
    }
    
    @Override
    public Dimension getMaximumSize(JComponent c) {
        return new Dimension(300, 300);
    }

    // Helper class for gradient paint
    private static class GradientProgressPaint {
        private final GradientPaint paint;
        
        public GradientProgressPaint(GradientPaint paint) {
            this.paint = paint;
        }
        
        public GradientPaint getPaint() {
            return paint;
        }
    }
}