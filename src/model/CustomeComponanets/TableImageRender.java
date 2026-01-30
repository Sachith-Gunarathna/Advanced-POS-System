package model.CustomeComponanets;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import raven.toast.Notifications;

public class TableImageRender extends DefaultTableCellRenderer {

    public TableImageRender() {
        setHorizontalAlignment(JLabel.CENTER);
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (value instanceof ImageIcon) {
            setIcon((ImageIcon) value);
            setText("");
        } else {
            setIcon(null);
        }

        return this;
    }

    public ImageIcon addImage(Object imagePath) {
        try {
            if (imagePath instanceof URL) {
                ImageIcon originalIcon = new ImageIcon((URL) imagePath);
                Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                return new ImageIcon(scaledImage);
            } else if (imagePath instanceof String) {
                ImageIcon originalIcon = new ImageIcon((String) imagePath);
                Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                return new ImageIcon(scaledImage);
            }
        } catch (Exception e) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Error loading image: " + e.getMessage());
        }
        return createDefaultImage();
    }

    public ImageIcon createDefaultImage() {
        BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, 20, 20);

        g2d.setColor(Color.DARK_GRAY);
        g2d.setFont(new Font("SansSerif", Font.PLAIN, 8));

        FontMetrics fm = g2d.getFontMetrics();
        String text = "NO IMG";
        int x = (20 - fm.stringWidth(text)) / 2;
        int y = (20 - fm.getHeight()) / 2 + fm.getAscent();

        g2d.drawString(text, x, y);
        g2d.dispose();

        return new ImageIcon(image);
    }
}
