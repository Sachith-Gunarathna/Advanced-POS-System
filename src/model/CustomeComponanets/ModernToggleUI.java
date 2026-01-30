package model.CustomeComponanets;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicToggleButtonUI;

public class ModernToggleUI extends BasicToggleButtonUI {

    // Modern color schemes
    private Color primaryOnColor = new Color(46, 204, 113);    // Green when ON
    private Color primaryOffColor = new Color(189, 195, 199);  // Gray when OFF
    private Color knobColor = Color.WHITE;
    private Color textColor = new Color(52, 73, 94);
    private Color disabledColor = new Color(236, 240, 241);
    
    // Animation
    private Timer animationTimer;
    private float animationProgress = 0f;
    private boolean animating = false;
    private int knobPosition = 0;
    
    // Sizes
    private int toggleWidth = 50;
    private int toggleHeight = 20;
    private int knobSize = 14;
    private int knobPadding = 3;

    public ModernToggleUI() {
        setupAnimation();
    }

    private void setupAnimation() {
        animationTimer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (animating) {
                    animationProgress += 0.2f;
                    if (animationProgress >= 1f) {
                        animationProgress = 1f;
                        animating = false;
                        animationTimer.stop();
                    }
                    updateKnobPosition();
                }
            }
        });
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        AbstractButton button = (AbstractButton) c;
        
        // Modern styling
        button.setOpaque(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Set initial knob position
        updateKnobPosition();
        
        // Add hover effect listener
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.repaint();
            }
        });
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        AbstractButton button = (AbstractButton) c;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Calculate position for centered toggle
        int x = (c.getWidth() - toggleWidth) / 2;
        int y = (c.getHeight() - toggleHeight) / 2;

        if (!button.isEnabled()) {
            paintDisabledToggle(g2, x, y, button);
        } else if (button.isSelected()) {
            paintOnToggle(g2, x, y, button);
        } else {
            paintOffToggle(g2, x, y, button);
        }

        g2.dispose();
    }

    private void paintOnToggle(Graphics2D g2, int x, int y, AbstractButton button) {
        // Background with gradient
        GradientPaint bgGradient = new GradientPaint(
            x, y, primaryOnColor.brighter(),
            x, y + toggleHeight, primaryOnColor.darker()
        );
        g2.setPaint(bgGradient);
        g2.fillRoundRect(x, y, toggleWidth, toggleHeight, toggleHeight, toggleHeight);

        // Inner glow effect
        g2.setColor(new Color(255, 255, 255, 50));
        g2.fillRoundRect(x + 2, y + 2, toggleWidth - 4, toggleHeight - 4, toggleHeight - 4, toggleHeight - 4);

        // Knob with shadow and gradient
        paintKnob(g2, x + toggleWidth - knobSize - knobPadding, y + knobPadding, true);
        
        // ON text
        if (button.getClientProperty("showLabels") != Boolean.FALSE) {
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
            g2.drawString("", x + 8, y + toggleHeight / 2 + 3);
        }
    }

    private void paintOffToggle(Graphics2D g2, int x, int y, AbstractButton button) {
        // Background with gradient
        GradientPaint bgGradient = new GradientPaint(
            x, y, primaryOffColor.brighter(),
            x, y + toggleHeight, primaryOffColor.darker()
        );
        g2.setPaint(bgGradient);
        g2.fillRoundRect(x, y, toggleWidth, toggleHeight, toggleHeight, toggleHeight);

        // Inner shadow
        g2.setColor(new Color(0, 0, 0, 30));
        g2.fillRoundRect(x + 2, y + 2, toggleWidth - 4, toggleHeight - 4, toggleHeight - 4, toggleHeight - 4);

        // Knob with shadow
        paintKnob(g2, x + knobPadding, y + knobPadding, false);
        
        // OFF text
        if (button.getClientProperty("showLabels") != Boolean.FALSE) {
            g2.setColor(new Color(255, 255, 255, 180));
            g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
            g2.drawString("", x + toggleWidth - 20, y + toggleHeight / 2 + 3);
        }
    }

    private void paintDisabledToggle(Graphics2D g2, int x, int y, AbstractButton button) {
        // Disabled background
        g2.setColor(disabledColor);
        g2.fillRoundRect(x, y, toggleWidth, toggleHeight, toggleHeight, toggleHeight);

        // Disabled knob
        g2.setColor(new Color(245, 245, 245));
        int knobX = button.isSelected() ? x + toggleWidth - knobSize - knobPadding : x + knobPadding;
        g2.fillOval(knobX, y + knobPadding, knobSize, knobSize);

        // Disabled border
        g2.setColor(new Color(200, 200, 200));
        g2.drawRoundRect(x, y, toggleWidth, toggleHeight, toggleHeight, toggleHeight);
    }

    private void paintKnob(Graphics2D g2, int x, int y, boolean isOn) {
        // Knob shadow
        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillOval(x + 1, y + 1, knobSize, knobSize);

        // Knob with gradient
        GradientPaint knobGradient = new GradientPaint(
            x, y, Color.WHITE,
            x, y + knobSize, new Color(248, 248, 248)
        );
        g2.setPaint(knobGradient);
        g2.fillOval(x, y, knobSize, knobSize);

        // Knob border
        g2.setColor(new Color(0, 0, 0, 20));
        g2.drawOval(x, y, knobSize, knobSize);

        // Add subtle reflection
        if (isOn) {
            g2.setColor(new Color(255, 255, 255, 80));
            g2.fillOval(x + 2, y + 2, knobSize / 2, knobSize / 4);
        }
    }

    private void updateKnobPosition() {
        knobPosition = (int) (knobPadding + (toggleWidth - knobSize - 2 * knobPadding) * animationProgress);
    }

    @Override
    protected void paintButtonPressed(Graphics g, AbstractButton button) {
        // Add press animation
        startAnimation(button.isSelected());
    }

    private void startAnimation(boolean toOnState) {
        animating = true;
        animationProgress = toOnState ? 0f : 1f;
        animationTimer.start();
    }

    @Override
    public Dimension getPreferredSize(JComponent c) {
        return new Dimension(toggleWidth + 20, toggleHeight + 20);
    }

    @Override
    public Dimension getMinimumSize(JComponent c) {
        return getPreferredSize(c);
    }

    @Override
    public Dimension getMaximumSize(JComponent c) {
        return getPreferredSize(c);
    }

    // Customization methods
    public void setOnColor(Color color) {
        this.primaryOnColor = color;
    }

    public void setOffColor(Color color) {
        this.primaryOffColor = color;
    }

    public void setKnobColor(Color color) {
        this.knobColor = color;
    }

    public void setToggleSize(int width, int height) {
        this.toggleWidth = width;
        this.toggleHeight = height;
        this.knobSize = height - 2 * knobPadding;
    }

    public void setShowLabels(boolean show) {
        // This will be used through client properties
    }
}