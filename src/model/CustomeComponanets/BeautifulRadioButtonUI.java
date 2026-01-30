package model.CustomeComponanets;

import javax.swing.*;
import javax.swing.plaf.basic.BasicRadioButtonUI;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class BeautifulRadioButtonUI extends BasicRadioButtonUI {

    private boolean isHovering = false;
    private boolean isPressed = false;
    private boolean isFocused = false;

    private Color primaryColor = new Color(41, 128, 185);
    private Color secondaryColor = new Color(52, 152, 219);
    private Color hoverColor = new Color(220, 237, 249);
    private Color textColor = new Color(255, 255, 255);
    private Color borderColor = new Color(189, 195, 199);
    private Color checkColor = new Color(255, 255, 255);
    private Color disabledColor = new Color(236, 240, 241);
    private Color disabledTextColor = new Color(149, 165, 166);

    private Timer animationTimer;
    private float checkAnimationProgress = 0f;
    private float hoverAnimationProgress = 0f;
    private float pressAnimationProgress = 0f;
    private int animationSpeed = 20; 

    private boolean glowEffect = true;
    private int glowSize = 3;

    private int radioSize = 20;
    private int innerCircleSize = 10;
    private int padding = 5;

    private JRadioButton radioButton;

    public BeautifulRadioButtonUI() {
        setupAnimations();
    }

    private void setupAnimations() {
        animationTimer = new Timer(animationSpeed, e -> {
            boolean needsRepaint = false;

            if (radioButton == null) {
                return;
            }

            if (checkAnimationProgress < 1f && radioButton.isSelected()) {
                checkAnimationProgress = Math.min(1f, checkAnimationProgress + 0.1f);
                needsRepaint = true;
            } else if (checkAnimationProgress > 0f && !radioButton.isSelected()) {
                checkAnimationProgress = Math.max(0f, checkAnimationProgress - 0.1f);
                needsRepaint = true;
            }

            if (isHovering && hoverAnimationProgress < 1f) {
                hoverAnimationProgress = Math.min(1f, hoverAnimationProgress + 0.15f);
                needsRepaint = true;
            } else if (!isHovering && hoverAnimationProgress > 0f) {
                hoverAnimationProgress = Math.max(0f, hoverAnimationProgress - 0.15f);
                needsRepaint = true;
            }

            if (isPressed && pressAnimationProgress < 1f) {
                pressAnimationProgress = Math.min(1f, pressAnimationProgress + 0.2f);
                needsRepaint = true;
            } else if (!isPressed && pressAnimationProgress > 0f) {
                pressAnimationProgress = Math.max(0f, pressAnimationProgress - 0.2f);
                needsRepaint = true;
            }

            if (needsRepaint && radioButton != null) {
                radioButton.repaint();
            }
        });
        animationTimer.start();
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);

        radioButton = (JRadioButton) c;

        radioButton.setOpaque(false);
        radioButton.setFocusPainted(false);
        radioButton.setContentAreaFilled(false);
        radioButton.setBorderPainted(false);
        radioButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        radioButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovering = true;
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovering = false;
            }

            @Override
            public void mousePressed(MouseEvent e) {
                isPressed = true;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
            }
        });

        radioButton.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                radioButton.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                radioButton.repaint();
            }
        });
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        JRadioButton radio = (JRadioButton) c;
        Dimension size = c.getSize();

        int radioX = padding;
        int radioY = (size.height - radioSize) / 2;
        int textX = radioX + radioSize + 8;

        drawRadioButton(g2, radio, radioX, radioY);

        drawText(g2, radio, textX, size);

        g2.dispose();
    }

    private void drawRadioButton(Graphics2D g2, JRadioButton radio, int x, int y) {
        boolean enabled = radio.isEnabled();
        boolean selected = radio.isSelected();

        drawOuterCircle(g2, radio, x, y, enabled, selected);

        if (selected || checkAnimationProgress > 0) {
            drawInnerCircle(g2, x, y, selected);
        }

        if (isFocused && enabled) {
            drawFocusRing(g2, x, y);
        }
    }

    private void drawOuterCircle(Graphics2D g2, JRadioButton radio, int x, int y, boolean enabled, boolean selected) {

        float hoverScale = 1 + hoverAnimationProgress * 0.1f;
        float pressScale = 1 - pressAnimationProgress * 0.05f;
        float finalScale = hoverScale * pressScale;
        int scaledSize = (int) (radioSize * finalScale);
        int scaledX = x + (radioSize - scaledSize) / 2;
        int scaledY = y + (radioSize - scaledSize) / 2;

        Color outerColor;
        if (!enabled) {
            outerColor = disabledColor;
        } else if (selected) {
            outerColor = interpolateColor(borderColor, primaryColor, checkAnimationProgress);
        } else if (isHovering) {
            outerColor = interpolateColor(borderColor, secondaryColor, hoverAnimationProgress);
        } else {
            outerColor = borderColor;
        }

        GradientPaint gradient = new GradientPaint(
                scaledX, scaledY, outerColor.brighter(),
                scaledX + scaledSize, scaledY + scaledSize, outerColor.darker()
        );
        g2.setPaint(gradient);
        g2.setStroke(new BasicStroke(2f));
        g2.drawOval(scaledX, scaledY, scaledSize, scaledSize);

        if (isHovering && enabled && !selected) {
            float alpha = hoverAnimationProgress * 0.3f;
            g2.setColor(new Color(hoverColor.getRed(), hoverColor.getGreen(), hoverColor.getBlue(), (int) (alpha * 255)));
            g2.fillOval(scaledX + 2, scaledY + 2, scaledSize - 4, scaledSize - 4);
        }

        if (glowEffect && selected && enabled) {
            drawGlowEffect(g2, x, y, checkAnimationProgress);
        }
    }

    private void drawInnerCircle(Graphics2D g2, int x, int y, boolean selected) {
        float animatedProgress = checkAnimationProgress;

        int animatedSize = (int) (innerCircleSize * animatedProgress);
        int animatedX = x + (radioSize - animatedSize) / 2;
        int animatedY = y + (radioSize - animatedSize) / 2;

        Color innerColor = interpolateColor(new Color(primaryColor.getRed(), primaryColor.getGreen(),
                primaryColor.getBlue(), 0), checkColor, animatedProgress);

        RadialGradientPaint gradient = new RadialGradientPaint(
                animatedX + animatedSize / 2f, animatedY + animatedSize / 2f, animatedSize / 2f,
                new float[]{0f, 1f},
                new Color[]{innerColor.brighter(), innerColor.darker()}
        );

        g2.setPaint(gradient);
        g2.fillOval(animatedX, animatedY, animatedSize, animatedSize);

        if (animatedProgress > 0.5f) {
            g2.setColor(new Color(255, 255, 255, 100));
            g2.fillOval(animatedX + animatedSize / 4, animatedY + animatedSize / 4,
                    animatedSize / 4, animatedSize / 4);
        }
    }

    private void drawGlowEffect(Graphics2D g2, int x, int y, float progress) {
        int glowAlpha = (int) (progress * 80);

        for (int i = 1; i <= glowSize; i++) {
            int glowRadius = radioSize + i * 4;
            int glowX = x - (glowRadius - radioSize) / 2;
            int glowY = y - (glowRadius - radioSize) / 2;

            Color glowColor = new Color(primaryColor.getRed(), primaryColor.getGreen(),
                    primaryColor.getBlue(), glowAlpha / (i * 2));

            g2.setColor(glowColor);
            g2.setStroke(new BasicStroke(1f));
            g2.drawOval(glowX, glowY, glowRadius, glowRadius);
        }
    }

    private void drawFocusRing(Graphics2D g2, int x, int y) {
        g2.setColor(new Color(secondaryColor.getRed(), secondaryColor.getGreen(),
                secondaryColor.getBlue(), 100));
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                0, new float[]{3, 3}, 0));
        g2.drawOval(x - 2, y - 2, radioSize + 4, radioSize + 4);
    }

    private void drawText(Graphics2D g2, JRadioButton radio, int x, Dimension size) {
        String text = radio.getText();
        if (text == null || text.isEmpty()) {
            return;
        }

        FontMetrics fm = g2.getFontMetrics();
        int textY = (size.height - fm.getHeight()) / 2 + fm.getAscent();

        Color textPaintColor;
        if (!radio.isEnabled()) {
            textPaintColor = disabledTextColor;
        } else {
            textPaintColor = textColor;
        }

        if (isHovering && radio.isEnabled()) {
            textPaintColor = interpolateColor(textPaintColor, secondaryColor, hoverAnimationProgress);
        }

        g2.setColor(textPaintColor);
        g2.setFont(radio.getFont());

        if (radio.isEnabled()) {
            g2.setColor(new Color(0, 0, 0, 20));
            g2.drawString(text, x + 1, textY + 1);
        }

        g2.setColor(textPaintColor);
        g2.drawString(text, x, textY);
    }

    private Color interpolateColor(Color c1, Color c2, float progress) {
        if (progress <= 0) {
            return c1;
        }
        if (progress >= 1) {
            return c2;
        }

        int r = (int) (c1.getRed() + (c2.getRed() - c1.getRed()) * progress);
        int g = (int) (c1.getGreen() + (c2.getGreen() - c1.getGreen()) * progress);
        int b = (int) (c1.getBlue() + (c2.getBlue() - c1.getBlue()) * progress);
        int a = (int) (c1.getAlpha() + (c2.getAlpha() - c1.getAlpha()) * progress);

        return new Color(r, g, b, a);
    }

    @Override
    public Dimension getPreferredSize(JComponent c) {
        Dimension d = super.getPreferredSize(c);
        d.width += radioSize + padding * 2;
        d.height = Math.max(d.height, radioSize + padding * 2);
        return d;
    }

    @Override
    public Dimension getMinimumSize(JComponent c) {
        return getPreferredSize(c);
    }

    @Override
    public Dimension getMaximumSize(JComponent c) {
        return getPreferredSize(c);
    }

    public void setPrimaryColor(Color color) {
        this.primaryColor = color;
        this.secondaryColor = color.brighter();
    }

    public void setSecondaryColor(Color color) {
        this.secondaryColor = color;
    }

    public void setHoverColor(Color color) {
        this.hoverColor = color;
    }

    public void setTextColor(Color color) {
        this.textColor = color;
    }

    public void setCheckColor(Color color) {
        this.checkColor = color;
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
    }

    public void setGlowEffect(boolean enabled) {
        this.glowEffect = enabled;
    }

    public void setAnimationSpeed(int speed) {
        this.animationSpeed = speed;
        if (animationTimer != null) {
            animationTimer.setDelay(speed);
        }
    }

    public void setRadioSize(int size) {
        this.radioSize = size;
        this.innerCircleSize = size / 2;
    }
}
