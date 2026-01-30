package model.CustomeComponanets;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;

public class CustomDialog extends JDialog {

    private JPanel contentPanel;
    private JButton okButton;
    private JLabel titleLabel;
    private JLabel messageLabel;
    private JLabel iconLabel;
    private boolean drag = false;
    private Point dragPoint = new Point();

    public enum Theme {
        LIGHT(new Color(245, 245, 245), new Color(33, 33, 33), new Color(245, 245, 245)),
        DARK(new Color(45, 45, 48), new Color(241, 241, 241), new Color(86, 156, 214)),
        MODERN(new Color(250, 250, 252), new Color(51, 51, 51), new Color(0, 122, 204));

        public final Color background;
        public final Color foreground;
        public final Color accent;

        Theme(Color bg, Color fg, Color ac) {
            background = bg;
            foreground = fg;
            accent = ac;
        }
    }

    public CustomDialog(JFrame parent, String title, String message, ImageIcon icon, Theme theme) {
        super(parent, true);
        setUndecorated(true);
        initializeComponents(title, message, icon, theme);
        setupLayout(theme);
        setupListeners();
        setupAnimations();
        pack();
        setLocationRelativeTo(parent);
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

    private void initializeComponents(String title, String message, ImageIcon icon, Theme theme) {
        contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(theme.background);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                // Draw accent border
                g2.setColor(theme.accent);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 20, 20);

                g2.dispose();
            }
        };

        titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(theme.foreground);

        messageLabel = new JLabel("<html><div style='text-align: center; width: 280px;'>" + message + "</div></html>");
        messageLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        messageLabel.setForeground(theme.foreground);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        if (icon != null) {
            iconLabel = new JLabel(icon);
        } else {

            iconLabel = new JLabel(createDefaultIcon(theme.accent));
        }

        okButton = new CustomButton("OK", theme);
    }

    private ImageIcon createDefaultIcon(Color color) {
        int size = 48;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(color);
        g2.fillOval(4, 4, size - 8, size - 8);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 24));
        FontMetrics fm = g2.getFontMetrics();
        String text = "!";
        g2.drawString(text, (size - fm.stringWidth(text)) / 2, size - 16);

        g2.dispose();
        return new ImageIcon(img);
    }

    private void setupLayout(Theme theme) {
        contentPanel.setLayout(new BorderLayout(0, 15));
        contentPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        contentPanel.setBackground(theme.background);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JButton closeButton = new CustomCloseButton(theme);
        closeButton.addActionListener(e -> dispose());
        headerPanel.add(closeButton, BorderLayout.EAST);

        contentPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(new EmptyBorder(10, 0, 20, 0));

        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(iconLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(messageLabel);

        contentPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(okButton);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(contentPanel);
        setSize(400, 300);
    }

    private void setupListeners() {
        okButton.addActionListener(e -> dispose());

        contentPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                drag = true;
                dragPoint = e.getPoint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                drag = false;
            }
        });

        contentPanel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (drag) {
                    Point currentPoint = e.getLocationOnScreen();
                    setLocation(currentPoint.x - dragPoint.x, currentPoint.y - dragPoint.y);
                }
            }
        });
    }

    private void setupAnimations() {

        setOpacity(0f);
        Timer fadeIn = new Timer(10, new ActionListener() {
            float opacity = 0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (opacity < 0.95f) {
                    opacity += 0.05f;
                    setOpacity(opacity);
                } else {
                    ((Timer) e.getSource()).stop();
                    setOpacity(1f);
                }
            }
        });
        fadeIn.start();
    }

    private class CustomButton extends JButton {

        private Color normalColor, hoverColor, pressedColor;
        private boolean hovered = false;

        public CustomButton(String text, Theme theme) {
            super(text);
            normalColor = theme.accent;
            hoverColor = theme.accent.brighter();
            pressedColor = theme.accent.darker();

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setPreferredSize(new Dimension(80, 32));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    repaint();
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color bgColor = normalColor;
            if (getModel().isPressed()) {
                bgColor = pressedColor;
            } else if (hovered) {
                bgColor = hoverColor;
            }

            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(getText(), x, y);

            g2.dispose();
        }
    }

    private class CustomCloseButton extends JButton {

        private boolean hovered = false;

        public CustomCloseButton(Theme theme) {
            setPreferredSize(new Dimension(20, 20));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (hovered) {
                g2.setColor(Color.RED);
                g2.fillOval(0, 0, getWidth(), getHeight());
            }

            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2));
            int padding = 5;
            g2.drawLine(padding, padding, getWidth() - padding, getHeight() - padding);
            g2.drawLine(getWidth() - padding, padding, padding, getHeight() - padding);

            g2.dispose();
        }
    }

    // Static method to show dialog
    public static void showDialog(JFrame parent, String title, String message, ImageIcon icon, Theme theme) {
        CustomDialog dialog = new CustomDialog(parent, title, message, icon, theme);
        dialog.setVisible(true);
    }

    // Convenience methods
    public static void showInfoDialog(JFrame parent, String title, String message) {
        showDialog(parent, title, message, null, Theme.MODERN);
    }

    public static void showWarningDialog(JFrame parent, String title, String message) {
        showDialog(parent, title, message, null, Theme.LIGHT);
    }

    public static void showErrorDialog(JFrame parent, String title, String message) {
        showDialog(parent, title, message, null, Theme.DARK);
    }
}
