package model.CustomeComponanets;

import javax.swing.*;
import java.awt.*;

public class BeautifulRadioButton extends JRadioButton {

    private BeautifulRadioButtonUI radioUI;

    public BeautifulRadioButton() {
        super();
        initializeRadioButton();
    }

    public BeautifulRadioButton(String text) {
        super(text);
        initializeRadioButton();
    }

    public BeautifulRadioButton(String text, boolean selected) {
        super(text, selected);
        initializeRadioButton();
    }

    private void initializeRadioButton() {

        setOpaque(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);

        try {

            radioUI = new BeautifulRadioButtonUI();
            setUI(radioUI);
        } catch (Exception e) {
            System.err.println("Error setting UI: " + e.getMessage());
            e.printStackTrace();
        }

        setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    public void setPrimaryColor(Color color) {
        if (radioUI != null) {
            radioUI.setPrimaryColor(color);
            repaint();
        }
    }

    public void setSecondaryColor(Color color) {
        if (radioUI != null) {
            radioUI.setSecondaryColor(color);
            repaint();
        }
    }

    public void setHoverColor(Color color) {
        if (radioUI != null) {
            radioUI.setHoverColor(color);
            repaint();
        }
    }

    public void setTextColor(Color color) {
        if (radioUI != null) {
            radioUI.setTextColor(color);
            repaint();
        }
    }

    public void setCheckColor(Color color) {
        if (radioUI != null) {
            radioUI.setCheckColor(color);
            repaint();
        }
    }

    public void setBorderColor(Color color) {
        if (radioUI != null) {
            radioUI.setBorderColor(color);
            repaint();
        }
    }

    public void setGlowEffect(boolean enabled) {
        if (radioUI != null) {
            radioUI.setGlowEffect(enabled);
            repaint();
        }
    }

    public void setAnimationSpeed(int speed) {
        if (radioUI != null) {
            radioUI.setAnimationSpeed(speed);
        }
    }

    public void setRadioSize(int size) {
        if (radioUI != null) {
            radioUI.setRadioSize(size);
            repaint();
        }
    }

    public void setBlueTheme() {
        setPrimaryColor(new Color(41, 128, 185));
        setSecondaryColor(new Color(52, 152, 219));
        setHoverColor(new Color(220, 237, 249));
        setCheckColor(Color.WHITE);
        setGlowEffect(true);
    }

    public void setGreenTheme() {
        setPrimaryColor(new Color(39, 174, 96));
        setSecondaryColor(new Color(46, 204, 113));
        setHoverColor(new Color(220, 249, 235));
        setCheckColor(Color.WHITE);
        setGlowEffect(true);
    }

    public void setPurpleTheme() {
        setPrimaryColor(new Color(142, 68, 173));
        setSecondaryColor(new Color(155, 89, 182));
        setHoverColor(new Color(240, 229, 244));
        setCheckColor(Color.WHITE);
        setGlowEffect(true);
    }

    public void setDarkTheme() {
        setPrimaryColor(new Color(52, 73, 94));
        setSecondaryColor(new Color(44, 62, 80));
        setHoverColor(new Color(236, 240, 241));
        setCheckColor(Color.WHITE);
        setGlowEffect(true);
    }

    public void setMaterialTheme() {
        setPrimaryColor(new Color(0, 150, 136));
        setSecondaryColor(new Color(0, 188, 212));
        setHoverColor(new Color(224, 247, 250));
        setCheckColor(Color.WHITE);
        setGlowEffect(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        try {

            super.paintComponent(g);
        } catch (Exception e) {

            System.err.println("Error in custom painting: " + e.getMessage());

            drawFallbackRadioButton(g);
        }
    }

    private void drawFallbackRadioButton(Graphics g) {
        g.setColor(getForeground());
        g.drawOval(2, getHeight() / 2 - 8, 16, 16);
        if (isSelected()) {
            g.fillOval(6, getHeight() / 2 - 4, 8, 8);
        }
        if (getText() != null) {
            g.drawString(getText(), 25, getHeight() / 2 + 4);
        }
    }
}
