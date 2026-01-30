package model.CustomeComponanets;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class BeautifulDateChooser extends JComboBox<Date> {

    private BeautifulDateChooserUI dateChooserUI;

    public BeautifulDateChooser() {
        initializeDateChooser();
    }

    public BeautifulDateChooser(Date initialDate) {
        initializeDateChooser();
        setSelectedDate(initialDate);
    }

    private void initializeDateChooser() {
        // Set model
        setModel(new DefaultComboBoxModel<Date>());
        
        // Add current date
        addItem(new Date());
        
        // Create and set UI
        dateChooserUI = new BeautifulDateChooserUI();
        setUI(dateChooserUI);
        
        // Set initial selection
        setSelectedIndex(0);
    }

    public void setSelectedDate(Date date) {
        removeAllItems();
        addItem(date);
        setSelectedItem(date);
        revalidate();
        repaint();
    }

    public Date getSelectedDate() {
        Object selected = getSelectedItem();
        return (selected instanceof Date) ? (Date) selected : new Date();
    }

    // Theme methods
    public void setPrimaryColor(Color color) {
        dateChooserUI.setPrimaryColor(color);
        repaint();
    }
    
    public void setAccentColor(Color color) {
        dateChooserUI.setAccentColor(color);
        repaint();
    }
    
    public void setTodayColor(Color color) {
        dateChooserUI.setTodayColor(color);
        repaint();
    }
    
    public void setDisplayFormat(String format) {
        dateChooserUI.setDisplayFormat(format);
        repaint();
    }

    // Predefined themes
    public void setBlueTheme() {
        setPrimaryColor(new Color(41, 128, 185));
        setAccentColor(new Color(52, 152, 219));
        setTodayColor(new Color(231, 76, 60));
    }
    
    public void setPurpleTheme() {
        setPrimaryColor(new Color(142, 68, 173));
        setAccentColor(new Color(155, 89, 182));
        setTodayColor(new Color(211, 84, 0));
    }
    
    public void setGreenTheme() {
        setPrimaryColor(new Color(39, 174, 96));
        setAccentColor(new Color(46, 204, 113));
        setTodayColor(new Color(231, 76, 60));
    }
    
    public void setDarkTheme() {
        setPrimaryColor(new Color(52, 73, 94));
        setAccentColor(new Color(44, 62, 80));
        setTodayColor(new Color(192, 57, 43));
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Let the UI handle all painting
        super.paintComponent(g);
    }
}