package model.CustomeComponanets;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JProgressBar;

public class BarChart extends JProgressBar {

    private final BarChartUI ui;

    public BarChart() {
        setOpaque(false);
        ui = new BarChartUI();
        setUI(ui);
        setPreferredSize(new java.awt.Dimension(958, 164));
    }


    public void setChartData(List<BarChart.BarData> data) {
        ui.setData(new ArrayList<>(data));
    }

    public void addData(String label, double value) {
        ui.addData(label, value);
    }

    public void clearData() {
        ui.clearData();
    }


    public List<BarChart.BarData> getData() {
        return new ArrayList<>(ui.getData());
    }

    public void startAnimation() {
        ui.start();
    }

    public void stopAnimation() {
        ui.stop();
    }


    public void setBarColors(Color[] colors) {
        ui.setBarColors(colors);
    }



    public void setAxisColor(Color color) {
        ui.setAxisColor(color);
    }

    public void setValueColor(Color color) {
        ui.setValueColor(color);
    }

    public void setLabelColor(Color color) {
        ui.setLabelColor(color);
    }


    public void setValueFont(Font font) {
        ui.setValueFont(font);
    }

    public void setLabelFont(Font font) {
        ui.setLabelFont(font);
    }

    public void setShowValues(boolean show) {
        ui.setShowValues(show);
    }

    public void setShowLabels(boolean show) {
        ui.setShowLabels(show);
    }

    public void setShowGrid(boolean show) {
        ui.setShowGrid(show);
    }


    public void setChartStyle(String title, Color[] barColors, Color backgroundColor) {
      
        setBarColors(barColors);
        setBackground(backgroundColor);
    }


    public static class BarData {
        private String label;
        private double value;

        public BarData(String label, double value) {
            this.label = label;
            this.value = value;
        }

        public String getLabel() { return label; }
        public double getValue() { return value; }
        
        public void setLabel(String label) { this.label = label; }
        public void setValue(double value) { this.value = value; }
    }
}