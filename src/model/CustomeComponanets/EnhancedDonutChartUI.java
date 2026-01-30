package model.CustomeComponanets;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class EnhancedDonutChartUI extends BasicProgressBarUI {

    private float animate = 0f;
    private List<DonutChart.DonutData> data = new ArrayList<>();

    private Color[] segmentColors;
    private Color valueColor = new Color(40, 40, 40);
    private Color labelColor = new Color(100, 100, 100);
    private Color centerColor = Color.WHITE;
    private Color hoverColor = new Color(255, 255, 255, 100);
    private Font valueFont = new Font("Ms Reference Sans Serif", Font.BOLD, 12);
    private Font labelFont = new Font("Ms Reference Sans Serif", Font.PLAIN, 11);
    private Font centerFont = new Font("Ms Reference Sans Serif", Font.BOLD, 14);

    private boolean showValues = true;
    private boolean showLabels = true;
    private boolean showLegend = true;
    private boolean showTooltip = true;
    private boolean isInteractive = true;
    private double holeSize = 0.6;
    private boolean isAnimating = false;
    private int hoveredSegment = -1;
    private Point mousePosition = new Point(-1, -1);
    private Timer hoverTimer;
    private String tooltipText = "";
    private Point tooltipPoint = new Point();

    // Modern color palettes
    private final Color[][] COLOR_PALETTES = {
        { // Modern Blue
            new Color(74, 144, 226), new Color(100, 181, 246),
            new Color(41, 121, 255), new Color(25, 118, 210),
            new Color(13, 71, 161)
        },
        { // Vibrant
            new Color(255, 87, 34), new Color(76, 175, 80),
            new Color(156, 39, 176), new Color(33, 150, 243),
            new Color(255, 193, 7)
        },
        { // Pastel
            new Color(129, 199, 132), new Color(100, 181, 246),
            new Color(255, 183, 77), new Color(186, 104, 200),
            new Color(79, 195, 247)
        },
        { // Dark Theme
            new Color(66, 133, 244), new Color(52, 168, 83),
            new Color(251, 188, 5), new Color(234, 67, 53),
            new Color(171, 71, 188)
        }
    };

    public EnhancedDonutChartUI() {
        setColorPalette(0);
        setupInteractions();
    }

    public void setColorPalette(int paletteIndex) {
        if (paletteIndex >= 0 && paletteIndex < COLOR_PALETTES.length) {
            this.segmentColors = COLOR_PALETTES[paletteIndex];
        }
    }

    private void setupInteractions() {
        hoverTimer = new Timer(100, e -> {
            if (progressBar != null) {
                progressBar.repaint();
            }
        });
        hoverTimer.setRepeats(true);
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);

        if (isInteractive) {
            c.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseExited(MouseEvent e) {
                    hoveredSegment = -1;
                    mousePosition.setLocation(-1, -1);
                    c.repaint();
                }
            });

            c.addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    mousePosition = e.getPoint();
                    updateHoveredSegment(c, e.getPoint());
                    c.repaint();
                }
            });
        }
    }

    private void updateHoveredSegment(JComponent c, Point point) {
        if (data.isEmpty()) {
            hoveredSegment = -1;
            return;
        }

        int size = Math.min(c.getWidth(), c.getHeight() - 20);
        int x = (c.getWidth() - size) -10;
        int y = 10;

        double centerX = x + size / 2.0;
        double centerY = y + size / 2.0;
        double distance = point.distance(centerX, centerY);

        double outerRadius = size / 2.0;
        double innerRadius = outerRadius * holeSize / 2.0;

        if (distance >= innerRadius && distance <= outerRadius) {

            double angle = Math.toDegrees(Math.atan2(point.y - centerY, point.x - centerX));
            if (angle < 0) {
                angle += 360;
            }

            angle = (360 - angle + 90) % 360;

            double total = data.stream().mapToDouble(DonutChart.DonutData::getValue).sum();
            double currentAngle = 0;

            for (int i = 0; i < data.size(); i++) {
                double segmentAngle = (data.get(i).getValue() / total) * 360 * animate;
                if (angle >= currentAngle && angle <= currentAngle + segmentAngle) {
                    hoveredSegment = i;

                    DonutChart.DonutData segment = data.get(i);
                    double percentage = (segment.getValue() / total) * 100;
                    tooltipText
                            = String.format("<html><b>%s</b><br>Value: %.0f<br>Percentage: %.1f%%</html>",
                                    segment.getLabel(), segment.getValue(), percentage);
                    tooltipPoint = new Point(point.x + 10, point.y - 10);
                    return;
                }
                currentAngle += segmentAngle;
            }
        }

        hoveredSegment = -1;
    }

    public float getAnimate() {
        return animate;
    }

    public void setAnimate(float animate) {
        this.animate = animate;
    }

    public List<DonutChart.DonutData> getData() {
        return new ArrayList<>(data);
    }

    public void setData(List<DonutChart.DonutData> data) {
        this.data = new ArrayList<>(data);
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    public void addData(String label, double value) {
        this.data.add(new DonutChart.DonutData(label, value));
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    public void clearData() {
        this.data.clear();
        hoveredSegment = -1;
        if (progressBar != null) {
            progressBar.repaint();
        }
    }

    public void setSegmentColors(Color[] segmentColors) {
        this.segmentColors = segmentColors;
    }

    public void setHoleSize(double holeSize) {
        this.holeSize = Math.max(0.1, Math.min(0.9, holeSize));
    }

    public double getHoleSize() {
        return holeSize;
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
                long duration = 1200;

                while (isAnimating && animate < 1.0f) {
                    long currentTime = System.currentTimeMillis();
                    long elapsed = currentTime - startTime;

                   
                    float t = (float) elapsed / duration;
                    animate = easeOutCubic(t);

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
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    private float easeOutCubic(float t) {
        return (float) (1 - Math.pow(1 - t, 3));
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        setupBackground(g2, c);

        if (data.isEmpty()) {
            drawEmptyMessage(g2, c);
        } else {

            drawDonutChart(g2, c);
            if (showLegend) {
                drawLegend(g2, c);
            }
            if (showTooltip && hoveredSegment != -1) {
                drawTooltip(g2, c);
            }
        }

        g2.dispose();
    }

    private void setupBackground(Graphics2D g2, JComponent c) {

        Color bg1 = new Color(248, 250, 252);
        Color bg2 = new Color(255, 255, 255);
        GradientPaint gp = new GradientPaint(0, 0, bg1, c.getWidth(), c.getHeight(), bg2);
        g2.setPaint(gp);
        g2.fillRect(0, 0, c.getWidth(), c.getHeight());

        g2.setColor(new Color(225, 230, 239));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(1, 1, c.getWidth() - 3, c.getHeight() - 3, 15, 15);
    }

    private void drawEmptyMessage(Graphics2D g2, JComponent c) {
        g2.setColor(new Color(180, 180, 180));
        g2.setFont(new Font("Ms Reference Sans Serif", Font.ITALIC, 14));
        String message = "No data available";
        FontMetrics fm = g2.getFontMetrics();
        int x = (c.getWidth() - fm.stringWidth(message)) / 2;
        int y = c.getHeight() / 2;
        g2.drawString(message, x, y);
    }

    private void drawDonutChart(Graphics2D g2, JComponent c) {
        int chartSize = Math.min(c.getWidth(), c.getHeight() - 20);
        chartSize = Math.min(chartSize, 280);
        int x = (c.getWidth() - chartSize) - 10;
        int y = 10;

        double total = data.stream().mapToDouble(DonutChart.DonutData::getValue).sum();
        double startAngle = 90;

        for (int i = 0; i < data.size(); i++) {
            DonutChart.DonutData segment = data.get(i);
            double angle = (segment.getValue() / total) * 360 * animate;

            Color segmentColor = segmentColors[i % segmentColors.length];
            if (i == hoveredSegment) {
                segmentColor = brightenColor(segmentColor, 30);
            }

            drawSegment(g2, x, y, chartSize, startAngle, angle, segmentColor, i == hoveredSegment);

            if (showValues || showLabels) {
                drawSegmentInfo(g2, x, y, chartSize, startAngle, angle, segment, total);
            }

            startAngle += angle;
        }

        drawCenterHole(g2, x, y, chartSize);
        drawCenterText(g2, x, y, chartSize, total);
    }

    private void drawSegment(Graphics2D g2, int x, int y, int size, double startAngle, double angle,
            Color color, boolean isHovered) {
        Arc2D outerArc = new Arc2D.Double(x, y, size, size, startAngle, angle, Arc2D.PIE);
        double holeDiameter = size * holeSize;
        double holeX = x + (size - holeDiameter) / 2;
        double holeY = y + (size - holeDiameter) / 2;
        Ellipse2D hole = new Ellipse2D.Double(holeX, holeY, holeDiameter, holeDiameter);

        Area segment = new Area(outerArc);
        segment.subtract(new Area(hole));

        GradientPaint gp = new GradientPaint(
                x, y, brightenColor(color, 20),
                x + size, y + size, color
        );
        g2.setPaint(gp);
        g2.fill(segment);

        g2.setColor(isHovered ? brightenColor(color, 40) : color.darker());
        g2.setStroke(new BasicStroke(isHovered ? 2.5f : 1.5f));
        g2.draw(segment);

        if (isHovered) {

            g2.setStroke(new BasicStroke(3f));
            g2.draw(segment);
        }
    }

    private void drawSegmentInfo(Graphics2D g2, int x, int y, int size, double startAngle, double angle,
            DonutChart.DonutData segment, double total) {
        double midAngle = Math.toRadians(startAngle + angle / 2 - 90);
        double labelRadius = size * 0.65 / 2;

        int labelX = (int) (x + size / 2 + Math.cos(midAngle) * labelRadius);
        int labelY = (int) (y + size / 2 + Math.sin(midAngle) * labelRadius);

        double percentage = (segment.getValue() / total) * 100;
        String text = String.format("%.1f%%", percentage);

        g2.setFont(valueFont);
        g2.setColor(valueColor);
        FontMetrics fm = g2.getFontMetrics();

        // Text background for better readability
        if (hoveredSegment != -1) {
            g2.setColor(new Color(255, 255, 255, 200));
            g2.fillRoundRect(labelX - fm.stringWidth(text) / 2 - 3, labelY - fm.getHeight() / 2 - 1,
                    fm.stringWidth(text) + 6, fm.getHeight() + 2, 5, 5);
        }

        g2.setColor(valueColor);
        g2.drawString(text, labelX - fm.stringWidth(text) / 2, labelY + fm.getHeight() / 4);
    }

    private void drawCenterHole(Graphics2D g2, int x, int y, int size) {
        double holeDiameter = size * holeSize;
        double holeX = x + (size - holeDiameter) / 2;
        double holeY = y + (size - holeDiameter) / 2;

        // Gradient center
        GradientPaint gp = new GradientPaint(
                (float) holeX, (float) holeY, new Color(250, 250, 250),
                (float) (holeX + holeDiameter), (float) (holeY + holeDiameter), centerColor
        );
        g2.setPaint(gp);
        g2.fill(new Ellipse2D.Double(holeX, holeY, holeDiameter, holeDiameter));

        g2.setColor(new Color(200, 200, 200));
        g2.setStroke(new BasicStroke(1.2f));
        g2.draw(new Ellipse2D.Double(holeX, holeY, holeDiameter, holeDiameter));
    }

    private void drawCenterText(Graphics2D g2, int x, int y, int size, double total) {
        g2.setFont(centerFont);
        g2.setColor(new Color(80, 80, 80));

        String totalText = String.format("Total\n%.0f", total);
        FontMetrics fm = g2.getFontMetrics();
        String[] lines = totalText.split("\n");

        int textY = y + size / 2 - (fm.getHeight() * lines.length) / 2 + fm.getAscent();

        for (String line : lines) {
            int textX = x + size / 2 - fm.stringWidth(line) / 2;
            g2.drawString(line, textX, textY);
            textY += fm.getHeight();
        }
    }

    private void drawLegend(Graphics2D g2, JComponent c) {
        int legendX = 20;
        int legendY = c.getHeight() - data.size() * 25 - 15;

        g2.setFont(labelFont);
        FontMetrics fm = g2.getFontMetrics();

        for (int i = 0; i < data.size(); i++) {
            DonutChart.DonutData segment = data.get(i);
            double percentage = (segment.getValue() / data.stream().
                    mapToDouble(DonutChart.DonutData::getValue).sum()) * 100;

            g2.setColor(segmentColors[i % segmentColors.length]);
            g2.fillRoundRect(legendX, legendY + i * 25, 16, 16, 4, 4);
            g2.setColor(new Color(100, 100, 100));
            g2.drawRoundRect(legendX, legendY + i * 25, 16, 16, 4, 4);

            g2.setColor(labelColor);
            String legendText = String.format("%s (%.1f%%)", segment.getLabel(), percentage);
            g2.drawString(legendText, legendX + 22, legendY + i * 25 + 12);

            if (i == hoveredSegment) {
                g2.setColor(new Color(segmentColors[i % segmentColors.length].getRed(),
                        segmentColors[i % segmentColors.length].getGreen(),
                        segmentColors[i % segmentColors.length].getBlue(), 50));
                g2.fillRoundRect(legendX - 3, legendY + i * 25 - 3,
                        fm.stringWidth(legendText) + 28, 22, 6, 6);
            }
        }
    }

    private void drawTooltip(Graphics2D g2, JComponent c) {
        if (tooltipText.isEmpty()) {
            return;
        }

        g2.setColor(new Color(255, 255, 255, 230));
        g2.fillRoundRect(tooltipPoint.x, tooltipPoint.y - 40, 150, 50, 8, 8);

        g2.setColor(new Color(200, 200, 200, 200));
        g2.setStroke(new BasicStroke(1));
        g2.drawRoundRect(tooltipPoint.x, tooltipPoint.y - 40, 150, 50, 8, 8);

        g2.setColor(Color.BLACK);
        String[] lines = tooltipText.replace("<html>", "")
                .replace("</html>", "").replace("<b>", "").replace("</b>", "").split("<br>");
        g2.setFont(new Font("Ms Reference Sans Serif", Font.PLAIN, 11));

        for (int i = 0; i < lines.length; i++) {
            g2.drawString(lines[i].trim(), tooltipPoint.x + 5, tooltipPoint.y - 25 + i * 15);
        }
    }

    private Color brightenColor(Color color, int amount) {
        int r = Math.min(255, color.getRed() + amount);
        int g = Math.min(255, color.getGreen() + amount);
        int b = Math.min(255, color.getBlue() + amount);
        return new Color(r, g, b);
    }

    @Override
    public Dimension getPreferredSize(JComponent c) {
        return new Dimension(320, 320);
    }

    @Override
    public Dimension getMinimumSize(JComponent c) {
        return new Dimension(200, 200);
    }

    @Override
    public Dimension getMaximumSize(JComponent c) {
        return new Dimension(500, 500);
    }

    public void setValueColor(Color valueColor) {
        this.valueColor = valueColor;
    }

    public void setLabelColor(Color labelColor) {
        this.labelColor = labelColor;
    }

    public void setCenterColor(Color centerColor) {
        this.centerColor = centerColor;
    }

    public void setValueFont(Font valueFont) {
        this.valueFont = valueFont;
    }

    public void setLabelFont(Font labelFont) {
        this.labelFont = labelFont;
    }

    public void setCenterFont(Font centerFont) {
        this.centerFont = centerFont;
    }

    public void setShowValues(boolean showValues) {
        this.showValues = showValues;
    }

    public void setShowLabels(boolean showLabels) {
        this.showLabels = showLabels;
    }

    public void setShowLegend(boolean showLegend) {
        this.showLegend = showLegend;
    }

    public void setShowTooltip(boolean showTooltip) {
        this.showTooltip = showTooltip;
    }

    public void setInteractive(boolean interactive) {
        this.isInteractive = interactive;
    }
}
