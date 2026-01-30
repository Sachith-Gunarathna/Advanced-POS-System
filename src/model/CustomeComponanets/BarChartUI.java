package model.CustomeComponanets;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class BarChartUI extends BasicProgressBarUI {

    private float animate = 0f;
    private List<BarChart.BarData> data = new ArrayList<>();
    private Color[] barColors = {
        new Color(70, 130, 180),   // Steel Blue
        new Color(60, 179, 113),   // Medium Sea Green
        new Color(255, 165, 0),    // Orange
        new Color(220, 20, 60),    // Crimson
        new Color(147, 112, 219),  // Medium Purple
        new Color(30, 144, 255),   // Dodger Blue
        new Color(255, 69, 0),     // Red Orange
        new Color(50, 205, 50)     // Lime Green
    };
    private Color axisColor = Color.GRAY;
    private Color valueColor = Color.BLACK;
    private Color labelColor = Color.DARK_GRAY;
    private Font valueFont = new Font("Ms Reference Sans Serif", Font.PLAIN, 12);
    private Font labelFont = new Font("Ms Reference Sans Serif", Font.BOLD, 12);
    private boolean showValues = true;
    private boolean showLabels = true;
    private boolean showGrid = true;
    private boolean isAnimating = false;

    public float getAnimate() {
        return animate;
    }

    public void setAnimate(float animate) {
        this.animate = animate;
    }

    public List<BarChart.BarData> getData() {
        return new ArrayList<>(data);
    }

    public void setData(List<BarChart.BarData> data) {
        this.data = new ArrayList<>(data);
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    public void addData(String label, double value) {
        this.data.add(new BarChart.BarData(label, value));
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    public void clearData() {
        this.data.clear();
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

 

    public Color[] getBarColors() {
        return barColors;
    }

    public void setBarColors(Color[] barColors) {
        this.barColors = barColors;
    }

    public void start() {
        if (!isAnimating) {
            isAnimating = true;
            animate = 0f;
            startAnimation();
        }
    }

    public void stop() {
        isAnimating = false;
        animate = 1f;
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    private void startAnimation() {
        new Thread(() -> {
            try {
                long startTime = System.currentTimeMillis();
                long duration = 800;
                
                while (isAnimating && animate < 1.0f) {
                    long currentTime = System.currentTimeMillis();
                    long elapsed = currentTime - startTime;
                    
                    animate = Math.min(1.0f, (float) elapsed / duration);
                    
                    if (progressBar != null) {
                        progressBar.repaint();
                    }
                    
                    Thread.sleep(16);
                }
                
                animate = 1.0f;
                isAnimating = false;
                if (progressBar != null) {
                    progressBar.repaint();
                }
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (data.isEmpty()) {
            drawEmptyMessage(g2, c);
        } else {
            drawChart(g2, c);
        }

        g2.dispose();
    }

    private void drawEmptyMessage(Graphics2D g2, JComponent c) {
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        String message = "No data available";
        FontMetrics fm = g2.getFontMetrics();
        int x = (c.getWidth() - fm.stringWidth(message)) / 2;
        int y = c.getHeight() / 2;
        g2.drawString(message, x, y);
    }


    private void drawChart(Graphics2D g2, JComponent c) {
        int padding = 50;
        int chartWidth = c.getWidth() - 1 * padding;
        int chartHeight = c.getHeight() - padding - 40;

        drawGrid(g2, c, padding, chartWidth, chartHeight);
        drawBars(g2, c, padding, chartWidth, chartHeight);
        drawAxes(g2, c, padding, chartWidth, chartHeight);
    }

    private void drawGrid(Graphics2D g2, JComponent c, int padding, int chartWidth, int chartHeight) {
        if (!showGrid) return;

        g2.setColor(new Color(240, 240, 240));
        double maxValue = getMaxValue();
        int gridLines = 5;

        for (int i = 0; i <= gridLines; i++) {
            double value = (maxValue / gridLines) * i;
            int y = padding + chartHeight - (int) ((value / maxValue) * chartHeight);
            g2.drawLine(padding, y, padding + chartWidth, y);
        }
    }

    private void drawBars(Graphics2D g2, JComponent c, int padding, int chartWidth, int chartHeight) {
        if (data.isEmpty()) return;

        double maxValue = getMaxValue();
        int barCount = data.size();
        int barWidth = Math.max(20, (chartWidth - (barCount - 1) * 10) / barCount);
        int spacing = (chartWidth - (barCount * barWidth)) / (barCount + 1);

        for (int i = 0; i < barCount; i++) {
            BarChart.BarData barData = data.get(i);
            double value = barData.getValue();
            
 
            int barHeight = (int) ((value / maxValue) * chartHeight * animate);
            int x = padding + spacing + i * (barWidth + spacing);
            int y = padding + chartHeight - barHeight;

         
            Color barColor = barColors[i % barColors.length];
            g2.setColor(barColor);
            g2.setComposite(AlphaComposite.SrcOver);
            g2.fill(new Rectangle2D.Double(x, y, barWidth, barHeight));


            g2.setColor(barColor.darker());
            g2.draw(new Rectangle2D.Double(x, y, barWidth, barHeight));

 
            if (showValues) {
                drawValue(g2, value, x, y, barWidth);
            }

 
            if (showLabels) {
                drawLabel(g2, barData.getLabel(), x, y, barWidth, chartHeight, padding);
            }
        }
    }

    private void drawValue(Graphics2D g2, double value, int x, int y, int barWidth) {
        g2.setFont(valueFont);
        g2.setColor(valueColor);
        String valueStr = String.format("%.0f", value);
        FontMetrics fm = g2.getFontMetrics();
        int valueWidth = fm.stringWidth(valueStr);
        g2.drawString(valueStr, x + (barWidth - valueWidth) / 2, y - 5);
    }

    private void drawLabel(Graphics2D g2, String label, int x, int y, int barWidth, int chartHeight, int padding) {
        g2.setFont(labelFont);
        g2.setColor(labelColor);
        FontMetrics fm = g2.getFontMetrics();
        int labelWidth = fm.stringWidth(label);
        

        if (labelWidth > barWidth) {
            Graphics2D g2d = (Graphics2D) g2.create();
            g2d.rotate(-Math.PI / 4, x + barWidth / 2, padding + chartHeight + 20);
            g2d.drawString(label, x + (barWidth - labelWidth) / 2, padding + chartHeight + 20);
            g2d.dispose();
        } else {
            g2.drawString(label, x + (barWidth - labelWidth) / 2, padding + chartHeight + 20);
        }
    }

    private void drawAxes(Graphics2D g2, JComponent c, int padding, int chartWidth, int chartHeight) {
        g2.setColor(axisColor);
        g2.setStroke(new java.awt.BasicStroke(2));


        g2.drawLine(padding, padding, padding, padding + chartHeight);
        

        g2.drawLine(padding, padding + chartHeight, padding + chartWidth, padding + chartHeight);


        double maxValue = getMaxValue();
        g2.setFont(valueFont);
        g2.setColor(labelColor);
        
        int gridLines = 5;
        for (int i = 0; i <= gridLines; i++) {
            double value = (maxValue / gridLines) * i;
            int y = padding + chartHeight - (int) ((value / maxValue) * chartHeight);
            String label = String.format("%.0f", value);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(label, padding - fm.stringWidth(label) - 5, y + fm.getHeight() / 2);
        }
    }

    private double getMaxValue() {
        if (data.isEmpty()) return 100;
        return data.stream().mapToDouble(BarChart.BarData::getValue).max().orElse(100) * 1.1;
    }

    @Override
    public Dimension getPreferredSize(JComponent c) {
        return new Dimension(400, 300);
    }

   
    public void setAxisColor(Color axisColor) { this.axisColor = axisColor; }
    public void setValueColor(Color valueColor) { this.valueColor = valueColor; }
    public void setLabelColor(Color labelColor) { this.labelColor = labelColor; }
    public void setValueFont(Font valueFont) { this.valueFont = valueFont; }
    public void setLabelFont(Font labelFont) { this.labelFont = labelFont; }
    public void setShowValues(boolean showValues) { this.showValues = showValues; }
    public void setShowLabels(boolean showLabels) { this.showLabels = showLabels; }
    public void setShowGrid(boolean showGrid) { this.showGrid = showGrid; }
}