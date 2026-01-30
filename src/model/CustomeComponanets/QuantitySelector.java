package model.CustomeComponanets;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeListener;

public class QuantitySelector extends JPanel {

    private ModernQuantityUI quantityUI;

    public QuantitySelector() {
        initializeQuantitySelector();
    }

    public QuantitySelector(int initialValue) {
        initializeQuantitySelector();
        setValue(initialValue);
    }

    public QuantitySelector(int min, int max, int initialValue) {
        initializeQuantitySelector();
        setMinValue(min);
        setMaxValue(max);
        setValue(initialValue);
    }

    private void initializeQuantitySelector() {
        quantityUI = new ModernQuantityUI();
        setUI(quantityUI);
        setPreferredSize(new Dimension(150, 50));
    }

    // Value methods
    public void setValue(int value) {
        quantityUI.setValue(value);
        revalidate();
        repaint();
    }
    
    public int getValue() {
        return quantityUI.getValue();
    }
    
    public void setMinValue(int min) {
        quantityUI.setMinValue(min);
        revalidate();
        repaint();
    }
    
    public void setMaxValue(int max) {
        quantityUI.setMaxValue(max);
        revalidate();
        repaint();
    }
    
    public void setStep(int step) {
        quantityUI.setStep(step);
    }
    
    public void increment() {
        quantityUI.setValue(getValue() + 1);
    }
    
    public void decrement() {
        quantityUI.setValue(getValue() - 1);
    }

    // Theme methods
    public void setPrimaryColor(Color color) {
        quantityUI.setPrimaryColor(color);
        repaint();
    }
    
    public void setBackgroundColor(Color color) {
        quantityUI.setBackgroundColor(color);
        repaint();
    }
    
    public void setBorderColor(Color color) {
        quantityUI.setBorderColor(color);
        repaint();
    }
    
    public void setTextColor(Color color) {
        quantityUI.setTextColor(color);
        repaint();
    }

    // Predefined themes
    public void setBlueTheme() {
        setPrimaryColor(new Color(41, 128, 185));
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(236, 240, 241));
        setTextColor(new Color(52, 73, 94));
    }
    
    public void setGreenTheme() {
        setPrimaryColor(new Color(39, 174, 96));
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(236, 240, 241));
        setTextColor(new Color(52, 73, 94));
    }
    
    public void setPurpleTheme() {
        setPrimaryColor(new Color(142, 68, 173));
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(236, 240, 241));
        setTextColor(new Color(52, 73, 94));
    }
    
    public void setDarkTheme() {
        setPrimaryColor(new Color(52, 152, 219));
        setBackgroundColor(new Color(44, 62, 80));
        setBorderColor(new Color(108, 122, 137));
        setTextColor(Color.WHITE);
    }
    
    public void setMaterialTheme() {
        setPrimaryColor(new Color(3, 169, 244));
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(224, 224, 224));
        setTextColor(new Color(33, 33, 33));
    }

    // Size presets
    public void setSmallSize() {
        setPreferredSize(new Dimension(120, 40));
    }
    
    public void setMediumSize() {
        setPreferredSize(new Dimension(150, 50));
    }
    
    public void setLargeSize() {
        setPreferredSize(new Dimension(180, 60));
    }

    // Event listener
    public void addValueChangeListener(PropertyChangeListener listener) {
        addPropertyChangeListener("quantityValue", listener);
    }
    
    public void removeValueChangeListener(PropertyChangeListener listener) {
        removePropertyChangeListener("quantityValue", listener);
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Let the UI handle all painting
        super.paintComponent(g);
    }
}