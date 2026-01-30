package model.CustomeComponanets;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class DonutChart extends JProgressBar {

    private final EnhancedDonutChartUI ui;

    public DonutChart() {
        setOpaque(false);
        ui = new EnhancedDonutChartUI();
        setUI(ui);
        setPreferredSize(new Dimension(320, 320));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       
    }

    public void setChartData(List<DonutChart.DonutData> data) {
        ui.setData(new ArrayList<>(data));
    }

    public void addData(String label, double value) {
        ui.addData(label, value);
    }

    public void clearData() {
        ui.clearData();
    }

    public List<DonutChart.DonutData> getData() {
        return new ArrayList<>(ui.getData());
    }

    public void startAnimation() {
        ui.start();
    }

    public void stopAnimation() {
        ui.stop();
    }

    public void setSegmentColors(Color[] colors) {
        ui.setSegmentColors(colors);
    }

    public void setColorPalette(int paletteIndex) {
        ui.setColorPalette(paletteIndex);
    }

    public void setHoleSize(double holeSize) {
        ui.setHoleSize(holeSize);
    }

    public double getHoleSize() {
        return ui.getHoleSize();
    }

    public void setValueColor(Color color) {
        ui.setValueColor(color);
    }

    public void setLabelColor(Color color) {
        ui.setLabelColor(color);
    }

    public void setCenterColor(Color color) {
        ui.setCenterColor(color);
    }

    public void setValueFont(Font font) {
        ui.setValueFont(font);
    }

    public void setLabelFont(Font font) {
        ui.setLabelFont(font);
    }

    public void setCenterFont(Font font) {
        ui.setCenterFont(font);
    }

    public void setShowValues(boolean show) {
        ui.setShowValues(show);
    }

    public void setShowLabels(boolean show) {
        ui.setShowLabels(show);
    }

    public void setShowLegend(boolean show) {
        ui.setShowLegend(show);
    }

    public void setShowTooltip(boolean show) {
        ui.setShowTooltip(show);
    }

    public void setInteractive(boolean interactive) {
        ui.setInteractive(interactive);
    }


    public void setChartStyle(String title, int colorPalette, Color backgroundColor, double holeSize) {

        setColorPalette(colorPalette);
        setBackground(backgroundColor);
        setHoleSize(holeSize);
    }

    public void setModernStyle() {
        setColorPalette(0);
        setBackground(new Color(248, 250, 252));
        setHoleSize(0.55);
        ;

    }

    public void setDarkStyle() {
        setColorPalette(3);
        setBackground(new Color(40, 44, 52));
        setValueColor(Color.WHITE);
        setLabelColor(new Color(200, 200, 200));
        setCenterColor(new Color(50, 54, 62));
    }

  
    public static class DonutData {

        private String label;
        private double value;

        public DonutData(String label, double value) {
            this.label = label;
            this.value = value;
        }

        public String getLabel() {
            return label;
        }

        public double getValue() {
            return value;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public void setValue(double value) {
            this.value = value;
        }
    }


    @Override
    public Dimension getPreferredSize() {
        return new Dimension(320, 320);
    }

    @Override
    public Dimension getMinimumSize() {
        return new Dimension(200, 200);
    }

    @Override
    public Dimension getMaximumSize() {
        return new Dimension(500, 500);
    }
}
