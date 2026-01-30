package model.CustomeComponanets;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class BeautifulDateChooserUI extends BasicComboBoxUI {

    private boolean isRollover = false;
    private boolean isPressed = false;
    private Calendar calendar;
    private Date selectedDate;
    private SimpleDateFormat displayFormat = new SimpleDateFormat("EEEE, dd MMMM yyyy");
    private SimpleDateFormat monthYearFormat = new SimpleDateFormat("MMMM yyyy");
    private SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
    private SimpleDateFormat monthFormat = new SimpleDateFormat("MMM");
    
    // Modern color scheme
    private Color primaryColor = new Color(41, 128, 185);
    private Color secondaryColor = new Color(52, 152, 219);
    private Color accentColor = new Color(46, 204, 113);
    private Color backgroundColor = new Color(255, 255, 255);
    private Color surfaceColor = new Color(248, 250, 252);
    private Color textPrimary = new Color(52, 73, 94);
    private Color textSecondary = new Color(149, 165, 166);
    private Color borderColor = new Color(236, 240, 241);
    private Color todayColor = new Color(231, 76, 60);
    private Color hoverColor = new Color(245, 245, 245);
    private Color selectedColor = new Color(41, 128, 185, 30);
    
    private JWindow calendarPopup;
    private int hoveredDay = -1;
    private int selectedDay = -1;
    private CalendarPanel calendarPanel;
    
    // Animation
    private Timer animationTimer;
    private float animationProgress = 0f;
    private boolean animating = false;

    public BeautifulDateChooserUI() {
        this.calendar = Calendar.getInstance();
        this.selectedDate = new Date();
        this.selectedDay = calendar.get(Calendar.DAY_OF_MONTH);
        this.calendar.setTime(selectedDate);
    }

    @Override
    protected JButton createArrowButton() {
        return new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw modern button background
                GradientPaint gp = new GradientPaint(0, 0, primaryColor, 0, getHeight(), secondaryColor);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);

                // Draw calendar icon
                drawModernCalendarIcon(g2, getWidth() / 2, getHeight() / 2, Math.min(getWidth(), getHeight()) / 3);

                // Draw ripple effect on press
                if (getModel().isPressed()) {
                    g2.setColor(new Color(255, 255, 255, 80));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                }

                g2.dispose();
            }

            @Override
            public Dimension getPreferredSize() {
                return new Dimension(45, 45);
            }
        };
    }

    private void drawModernCalendarIcon(Graphics2D g2, int centerX, int centerY, int size) {
        // Draw calendar body with shadow
        g2.setColor(new Color(255, 255, 255, 200));
        g2.fillRoundRect(centerX - size + 1, centerY - size + 1, size * 2, size * 2, 8, 8);
        
        // Main calendar
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(centerX - size, centerY - size, size * 2, size * 2, 8, 8);
        
        // Header (current month)
        g2.setColor(primaryColor);
        g2.fillRoundRect(centerX - size, centerY - size, size * 2, size / 2, 8, 8);
        
        // Date number (today's date)
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, size / 2));
        String day = dayFormat.format(new Date());
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(day, centerX - fm.stringWidth(day) / 2, centerY + fm.getHeight() / 4);
        
        // Month abbreviation
        g2.setFont(new Font("SansSerif", Font.PLAIN, size / 4));
        String month = monthFormat.format(new Date());
        fm = g2.getFontMetrics();
        g2.drawString(month, centerX - fm.stringWidth(month) / 2, centerY - size / 4);
    }

    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        
        // Modern styling
        comboBox.setBackground(surfaceColor);
        comboBox.setForeground(textPrimary);
        comboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderColor, 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        
        // Set custom renderer
        comboBox.setRenderer(new ModernDateRenderer());
        
        // Add click listener
        comboBox.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showCalendarPopup();
            }
        });
        
        // Initialize with current date
        comboBox.addItem(selectedDate);
    }

    private void showCalendarPopup() {
        if (calendarPopup != null && calendarPopup.isVisible()) {
            hideCalendarPopup();
            return;
        }
        
        startAnimation();
        calendarPopup = createCalendarPopup();
        Point location = comboBox.getLocationOnScreen();
        calendarPopup.setLocation(location.x, location.y + comboBox.getHeight() + 5);
        calendarPopup.setVisible(true);
    }
    
    private void hideCalendarPopup() {
        if (calendarPopup != null) {
            calendarPopup.dispose();
            calendarPopup = null;
        }
    }

    private JWindow createCalendarPopup() {
        JWindow popup = new JWindow((Frame) SwingUtilities.getWindowAncestor(comboBox));
        popup.setSize(350, 420);
        popup.setBackground(new Color(0, 0, 0, 0));

        calendarPanel = new CalendarPanel();
        popup.add(calendarPanel);
        popup.pack();
        
        // Add shadow effect
        popup.setOpacity(0f);
        new Timer(10, new ActionListener() {
            float opacity = 0f;
            @Override
            public void actionPerformed(ActionEvent e) {
                opacity += 0.1f;
                popup.setOpacity(Math.min(opacity, 1f));
                if (opacity >= 1f) {
                    ((Timer)e.getSource()).stop();
                }
            }
        }).start();
        
        popup.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowLostFocus(WindowEvent e) {
                hideCalendarPopup();
            }
        });
        
        return popup;
    }
    
    private void startAnimation() {
        animationProgress = 0f;
        animating = true;
        
        if (animationTimer != null) {
            animationTimer.stop();
        }
        
        animationTimer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                animationProgress += 0.05f;
                if (animationProgress >= 1f) {
                    animationProgress = 1f;
                    animating = false;
                    animationTimer.stop();
                }
                if (calendarPanel != null) {
                    calendarPanel.repaint();
                }
            }
        });
        animationTimer.start();
    }

    private class CalendarPanel extends JPanel {
        private JButton prevYearBtn, prevMonthBtn, nextMonthBtn, nextYearBtn;
        private JLabel monthYearLabel;
        private String[] weekDays = {"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"};
        
        public CalendarPanel() {
            setLayout(new BorderLayout());
            setBackground(backgroundColor);
            setBorder(createModernBorder());
            
            createHeader();
            createCalendarGrid();
        }
        
        private Border createModernBorder() {
            return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 30), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            );
        }
        
        private void createHeader() {
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(backgroundColor);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

            // Navigation panel
            JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            navPanel.setBackground(backgroundColor);
            
            prevYearBtn = createNavButton("⟪", "Previous Year");
            prevMonthBtn = createNavButton("⟨", "Previous Month");
            nextMonthBtn = createNavButton("⟩", "Next Month");
            nextYearBtn = createNavButton("⟫", "Next Year");
            
            prevYearBtn.addActionListener(e -> navigateYears(-1));
            prevMonthBtn.addActionListener(e -> navigateMonths(-1));
            nextMonthBtn.addActionListener(e -> navigateMonths(1));
            nextYearBtn.addActionListener(e -> navigateYears(1));
            
            // Month-Year display
            monthYearLabel = new JLabel("", JLabel.CENTER);
            monthYearLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            monthYearLabel.setForeground(textPrimary);
            updateMonthYearLabel();
            
            navPanel.add(prevYearBtn);
            navPanel.add(prevMonthBtn);
            navPanel.add(monthYearLabel);
            navPanel.add(nextMonthBtn);
            navPanel.add(nextYearBtn);
            
            headerPanel.add(navPanel, BorderLayout.CENTER);
            add(headerPanel, BorderLayout.NORTH);
        }
        
        private JButton createNavButton(String text, String tooltip) {
            JButton button = new JButton(text);
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setForeground(textSecondary);
            button.setBackground(backgroundColor);
            button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
            button.setFocusPainted(false);
            button.setContentAreaFilled(false);
            button.setToolTipText(tooltip);
            
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setForeground(primaryColor);
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    button.setForeground(textSecondary);
                }
            });
            
            return button;
        }
        
        private void createCalendarGrid() {
            JPanel calendarPanel = new JPanel(new BorderLayout());
            calendarPanel.setBackground(backgroundColor);
            
            // Week days header
            JPanel daysHeader = new JPanel(new GridLayout(1, 7));
            daysHeader.setBackground(surfaceColor);
            daysHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            
            for (String day : weekDays) {
                JLabel dayLabel = new JLabel(day, JLabel.CENTER);
                dayLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
                dayLabel.setForeground(textSecondary);
                daysHeader.add(dayLabel);
            }
            
            // Calendar grid
            JPanel gridPanel = new JPanel(new GridLayout(0, 7, 3, 3));
            gridPanel.setBackground(backgroundColor);
            gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
            updateCalendarGrid(gridPanel);
            
            calendarPanel.add(daysHeader, BorderLayout.NORTH);
            calendarPanel.add(gridPanel, BorderLayout.CENTER);
            
            add(calendarPanel, BorderLayout.CENTER);
        }
        
        private void updateCalendarGrid(JPanel gridPanel) {
            gridPanel.removeAll();
            
            Calendar tempCal = (Calendar) calendar.clone();
            tempCal.set(Calendar.DAY_OF_MONTH, 1);
            int firstDayOfWeek = tempCal.get(Calendar.DAY_OF_WEEK);
            int daysInMonth = tempCal.getActualMaximum(Calendar.DAY_OF_MONTH);
            
            // Fill empty cells before first day
            for (int i = 1; i < firstDayOfWeek; i++) {
                gridPanel.add(createEmptyDayCell());
            }
            
            // Create day cells
            Calendar today = Calendar.getInstance();
            
            for (int day = 1; day <= daysInMonth; day++) {
                DayPanel dayPanel = new DayPanel(day);
                boolean isToday = isToday(day);
                boolean isSelected = (day == selectedDay);
                
                dayPanel.setDayState(isToday, isSelected, day == hoveredDay);
                gridPanel.add(dayPanel);
            }
            
            gridPanel.revalidate();
            gridPanel.repaint();
        }
        
        private JComponent createEmptyDayCell() {
            JPanel emptyPanel = new JPanel();
            emptyPanel.setBackground(backgroundColor);
            emptyPanel.setPreferredSize(new Dimension(40, 40));
            return emptyPanel;
        }
        
        private boolean isToday(int day) {
            Calendar today = Calendar.getInstance();
            return calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                   calendar.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
                   day == today.get(Calendar.DAY_OF_MONTH);
        }
        
        private void updateMonthYearLabel() {
            monthYearLabel.setText(monthYearFormat.format(calendar.getTime()));
        }
        
        private void navigateMonths(int months) {
            calendar.add(Calendar.MONTH, months);
            updateMonthYearLabel();
            updateCalendar();
        }
        
        private void navigateYears(int years) {
            calendar.add(Calendar.YEAR, years);
            updateMonthYearLabel();
            updateCalendar();
        }
        
        private void updateCalendar() {
            Component center = ((BorderLayout) getLayout()).getLayoutComponent(BorderLayout.CENTER);
            if (center instanceof JPanel) {
                JPanel centerPanel = (JPanel) center;
                Component calendarComp = ((BorderLayout) centerPanel.getLayout()).getLayoutComponent(BorderLayout.CENTER);
                if (calendarComp instanceof JPanel) {
                    updateCalendarGrid((JPanel) calendarComp);
                }
            }
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw modern background with subtle shadow
            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            
            // Animated entrance effect
            if (animating) {
                float scale = 0.9f + 0.1f * animationProgress;
                float alpha = animationProgress;
                
                AffineTransform originalTransform = g2.getTransform();
                g2.translate(getWidth() * (1 - scale) / 2, getHeight() * (1 - scale) / 2);
                g2.scale(scale, scale);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
                
                super.paintComponent(g2);
                
                g2.setTransform(originalTransform);
                g2.setComposite(AlphaComposite.SrcOver);
            } else {
                super.paintComponent(g2);
            }
            
            g2.dispose();
        }
    }

    private class DayPanel extends JPanel {
        private int day;
        private boolean isToday = false;
        private boolean isSelected = false;
        private boolean isHovered = false;
        
        public DayPanel(int day) {
            this.day = day;
            setOpaque(false);
            setPreferredSize(new Dimension(40, 40));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    selectDay();
                }
                
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
            });
        }
        
        public void setDayState(boolean today, boolean selected, boolean hovered) {
            this.isToday = today;
            this.isSelected = selected;
            this.isHovered = hovered;
            repaint();
        }
        
        private void selectDay() {
            selectedDay = day;
            calendar.set(Calendar.DAY_OF_MONTH, day);
            selectedDate = calendar.getTime();
            
            // Update combo box
            comboBox.removeAllItems();
            comboBox.addItem(selectedDate);
            comboBox.setSelectedItem(selectedDate);
            
            // Close popup
            hideCalendarPopup();
            
            System.out.println("Selected date: " + displayFormat.format(selectedDate));
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int size = Math.min(getWidth(), getHeight()) - 8;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            
            // Draw day background
            if (isSelected) {
                // Selected day with gradient
                GradientPaint gp = new GradientPaint(0, y, primaryColor, 0, y + size, secondaryColor);
                g2.setPaint(gp);
                g2.fillRoundRect(x, y, size, size, 10, 10);
            } else if (isHovered) {
                // Hover effect
                g2.setColor(hoverColor);
                g2.fillRoundRect(x, y, size, size, 10, 10);
            } else if (isToday) {
                // Today indicator
                g2.setColor(todayColor);
                g2.fillRoundRect(x, y, size, size, 10, 10);
            }
            
            // Draw day number
            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            if (isSelected) {
                g2.setColor(Color.WHITE);
            } else if (isToday) {
                g2.setColor(Color.WHITE);
            } else {
                g2.setColor(textPrimary);
            }
            
            String dayStr = String.valueOf(day);
            FontMetrics fm = g2.getFontMetrics();
            int textX = (getWidth() - fm.stringWidth(dayStr)) / 2;
            int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(dayStr, textX, textY);
            
            g2.dispose();
        }
    }

    private class ModernDateRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList list, Object value, 
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            if (value instanceof Date) {
                setText(displayFormat.format((Date) value));
            } else {
                setText("Select a date...");
            }
            
            setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
            setFont(new Font("SansSerif", Font.PLAIN, 14));
            setOpaque(true);
            
            if (isSelected) {
                setBackground(primaryColor);
                setForeground(Color.WHITE);
            } else {
                setBackground(surfaceColor);
                setForeground(textPrimary);
            }
            
            return this;
        }
    }

    // Public customization methods
    public void setPrimaryColor(Color color) {
        this.primaryColor = color;
        this.secondaryColor = color.brighter();
    }
    
    public void setAccentColor(Color color) {
        this.accentColor = color;
    }
    
    public void setTodayColor(Color color) {
        this.todayColor = color;
    }
    
    public void setDisplayFormat(String format) {
        this.displayFormat = new SimpleDateFormat(format);
    }
}