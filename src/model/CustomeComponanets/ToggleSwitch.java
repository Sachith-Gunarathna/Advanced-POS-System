package model.CustomeComponanets;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ToggleSwitch extends JToggleButton {

    private ModernToggleUI toggleUI;

    public ToggleSwitch() {
        initializeToggle();
    }

    public ToggleSwitch(boolean selected) {
        initializeToggle();
        setSelected(selected);
    }

    public ToggleSwitch(String text) {
        super(text);
        initializeToggle();
    }

    public ToggleSwitch(String text, boolean selected) {
        super(text, selected);
        initializeToggle();
    }

    private void initializeToggle() {
        toggleUI = new ModernToggleUI();
        setUI(toggleUI);
        setPreferredSize(new Dimension(80, 40));
    }

    public void setOnColor(Color color) {
        toggleUI.setOnColor(color);
        repaint();
    }

    public void setOffColor(Color color) {
        toggleUI.setOffColor(color);
        repaint();
    }

    public void setKnobColor(Color color) {
        toggleUI.setKnobColor(color);
        repaint();
    }

    public void setToggleSize(int width, int height) {
        toggleUI.setToggleSize(width, height);
        setPreferredSize(new Dimension(width + 20, height + 20));
        revalidate();
        repaint();
    }

    public void setShowLabels(boolean show) {
        putClientProperty("showLabels", show);
        repaint();
    }

    public void setGreenTheme() {
        setOnColor(new Color(46, 204, 113));
        setOffColor(new Color(189, 195, 199));
    }

    public void setBlueTheme() {
        setOnColor(new Color(52, 152, 219));
        setOffColor(new Color(149, 165, 166));
    }

    public void setPurpleTheme() {
        setOnColor(new Color(155, 89, 182));
        setOffColor(new Color(170, 170, 170));
    }

    public void setRedTheme() {
        setOnColor(new Color(231, 76, 60));
        setOffColor(new Color(189, 195, 199));
    }

    public void setOrangeTheme() {
        setOnColor(new Color(230, 126, 34));
        setOffColor(new Color(189, 195, 199));
    }

    public void setDarkTheme() {
        setOnColor(new Color(52, 73, 94));
        setOffColor(new Color(108, 122, 137));
    }

    public void setSmallSize() {
        setToggleSize(50, 24);
    }

    public void setMediumSize() {
        setToggleSize(60, 30);
    }

    public void setLargeSize() {
        setToggleSize(70, 36);
    }

    public void addToggleListener(ActionListener listener) {
        addActionListener(listener);
    }

    public boolean isOn() {
        return isSelected();
    }

    public void setOn(boolean on) {
        setSelected(on);
    }

    public void toggle() {
        setSelected(!isSelected());
    }

    @Override
    public void setSelected(boolean selected) {
        super.setSelected(selected);

        repaint();
    }
}
