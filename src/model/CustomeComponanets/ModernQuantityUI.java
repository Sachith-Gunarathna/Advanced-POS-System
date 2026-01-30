package model.CustomeComponanets;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicPanelUI;

public class ModernQuantityUI extends BasicPanelUI {

    // Modern color schemes
    private Color primaryColor = new Color(41, 128, 185);
    private Color accentColor = new Color(52, 152, 219);
    private Color backgroundColor = new Color(0, 0, 0);
    private Color borderColor = new Color(255, 255, 255);
    private Color focusBorderColor = new Color(52, 152, 219);
    private Color textColor = new Color(255, 255, 255);
    private Color disabledColor = new Color(149, 165, 166);
    private Color buttonHoverColor = new Color(245, 245, 245);
    private Color buttonPressColor = new Color(225, 225, 225);

    // Animation
    private Timer animationTimer;
    private float animationProgress = 0f;
    private boolean animating = false;
    private int pulseValue = 0;

    // Components
    private JButton minusButton;
    private JButton plusButton;
    private JLabel valueLabel;
    private int currentValue = 1;
    private int minValue = 1;
    private int maxValue = 99;
    private int step = 1;
    private JPanel component; // Store reference to the component

    public ModernQuantityUI() {
        setupAnimation();
    }

    private void setupAnimation() {
        animationTimer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (animating) {
                    animationProgress += 0.1f;
                    if (animationProgress >= 1f) {
                        animationProgress = 1f;
                        animating = false;
                        animationTimer.stop();
                    }
                }
                // Pulse animation for value changes
                pulseValue = (int) (10 * Math.sin(System.currentTimeMillis() / 100.0));

                // Repaint if we have a component
                if (component != null) {
                    component.repaint();
                }
            }
        });
        animationTimer.start();
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        this.component = (JPanel) c; // Store the component reference

        // Modern styling
        component.setOpaque(false);
        component.setLayout(new BorderLayout());
        component.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        createQuantityComponents(component);
        updateButtonStates();
    }

    private void createQuantityComponents(JPanel panel) {
        // Minus button
        minusButton = createButton("−", "Decrease quantity");
        minusButton.addActionListener(e -> decreaseValue());

        // Value display
        valueLabel = new JLabel(String.valueOf(currentValue), JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLabel.setForeground(textColor);
        valueLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Plus button
        plusButton = createButton("+", "Increase quantity");
        plusButton.addActionListener(e -> increaseValue());

        // Add components to panel
        panel.add(minusButton, BorderLayout.WEST);
        panel.add(valueLabel, BorderLayout.CENTER);
        panel.add(plusButton, BorderLayout.EAST);

        // Add mouse wheel support
        panel.addMouseWheelListener(new MouseWheelListener() {
            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                if (e.getWheelRotation() < 0) {
                    increaseValue();
                } else {
                    decreaseValue();
                }
            }
        });
    }

    private JButton createButton(String text, String tooltip) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();
                int size = Math.min(width, height) - 4;
                int x = (width - size) / 2;
                int y = (height - size) / 2;

                // Button background
                if (!isEnabled()) {
                    g2.setColor(disabledColor);
                } else if (getModel().isPressed()) {
                    g2.setColor(buttonPressColor);
                } else if (getModel().isRollover()) {
                    g2.setColor(buttonHoverColor);
                } else {
                    g2.setColor(backgroundColor);
                }
                g2.fillRoundRect(x, y, size, size, 10, 10);

                // Button border
                if (isEnabled()) {
                    g2.setColor(borderColor);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawRoundRect(x, y, size, size, 10, 10);
                }

                // Button text
                g2.setFont(new Font("Segoe UI", Font.BOLD, 18));
                FontMetrics fm = g2.getFontMetrics();
                int textX = (width - fm.stringWidth(text)) / 2;
                int textY = (height - fm.getHeight()) / 2 + fm.getAscent();

                if (!isEnabled()) {
                    g2.setColor(disabledColor);
                } else {
                    g2.setColor(primaryColor);
                }
                g2.drawString(text, textX, textY);

                g2.dispose();
            }
        };

        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(40, 40));
        button.setToolTipText(tooltip);

        return button;
    }

    private void increaseValue() {
        if (currentValue < maxValue) {
            int newValue = Math.min(maxValue, currentValue + step);
            setValueWithAnimation(newValue);
        }
    }

    private void decreaseValue() {
        if (currentValue > minValue) {
            int newValue = Math.max(minValue, currentValue - step);
            setValueWithAnimation(newValue);
        }
    }

    private void setValueWithAnimation(int newValue) {
        int oldValue = currentValue;
        currentValue = newValue;
        valueLabel.setText(String.valueOf(currentValue));
        startAnimation();
        updateButtonStates();
        fireValueChanged(oldValue, newValue);
    }

    private void startAnimation() {
        animating = true;
        animationProgress = 0f;
    }

    private void updateButtonStates() {
        if (minusButton != null) {
            minusButton.setEnabled(currentValue > minValue);
        }
        if (plusButton != null) {
            plusButton.setEnabled(currentValue < maxValue);
        }
    }

    private void fireValueChanged(int oldValue, int newValue) {
        // Notify any listeners - safely check if component exists
        if (component != null) {
            component.firePropertyChange("quantityValue", oldValue, newValue);
        }
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = c.getWidth();
        int height = c.getHeight();

        // Draw background with subtle shadow
        g2.setColor(new Color(0, 0, 0, 10));
        g2.fillRoundRect(2, 2, width - 4, height - 4, 15, 15);

        // Draw main background
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, width - 2, height - 2, 15, 15);

        // Draw border
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(1, 1, width - 3, height - 3, 15, 15);

        // Draw pulse effect when animating
        if (animating) {
            float pulseAlpha = (1 - animationProgress) * 0.3f;
            g2.setColor(new Color(primaryColor.getRed(), primaryColor.getGreen(),
                    primaryColor.getBlue(), (int) (255 * pulseAlpha)));
            g2.setStroke(new BasicStroke(2f + 2f * animationProgress));
            g2.drawRoundRect((int) (-5 * animationProgress), (int) (-5 * animationProgress),
                    (int) (width + 10 * animationProgress), (int) (height + 10 * animationProgress),
                    20, 20);
        }

        g2.dispose();

        // Paint children
        super.paint(g, c);
    }

    // Public methods
    public void setValue(int value) {
        value = Math.max(minValue, Math.min(maxValue, value));
        if (valueLabel != null) {
            int oldValue = currentValue;
            currentValue = value;
            valueLabel.setText(String.valueOf(currentValue));
            updateButtonStates();
            fireValueChanged(oldValue, currentValue);
        } else {
            currentValue = value;
        }
    }

    public int getValue() {
        return currentValue;
    }

    public void setMinValue(int min) {
        this.minValue = min;
        if (currentValue < min) {
            setValue(min);
        } else {
            updateButtonStates();
        }
    }

    public void setMaxValue(int max) {
        this.maxValue = max;
        if (currentValue > max) {
            setValue(max);
        } else {
            updateButtonStates();
        }
    }

    public void setStep(int step) {
        this.step = Math.max(1, step);
    }

    public void setPrimaryColor(Color color) {
        this.primaryColor = color;
        this.accentColor = color.brighter();
        if (component != null) {
            component.repaint();
        }
    }

    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        if (component != null) {
            component.repaint();
        }
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        if (component != null) {
            component.repaint();
        }
    }

    public void setTextColor(Color color) {
        this.textColor = color;
        if (valueLabel != null) {
            valueLabel.setForeground(color);
        }
        if (component != null) {
            component.repaint();
        }
    }
}
