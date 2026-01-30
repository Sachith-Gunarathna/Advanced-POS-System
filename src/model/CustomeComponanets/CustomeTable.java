package model.CustomeComponanets;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;

public class CustomeTable extends JTable {

    public CustomeTable() {
        getTableHeader().setDefaultRenderer(new TableDarkHeader());
        getTableHeader().setPreferredSize(new Dimension(0, 40));
        setDefaultRenderer(Object.class, new TableDarkCell());

        setShowVerticalLines(false);
        setGridColor(new Color(60, 60, 60));
        setSelectionBackground(new Color(52, 152, 219));
        setSelectionForeground(Color.WHITE);
        setFillsViewportHeight(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (getRowCount() == 0) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            String mainText = "No items";
            String subText = "Add products to receipt using barcode, code or search by pressing F3 button";

            g2.setColor(new Color(200, 200, 200));
            g2.setFont(new Font("Segoe UI", Font.BOLD, 24));
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(mainText)) / 2;
            int y = (getHeight() / 2) - 10;
            g2.drawString(mainText, x, y);

            g2.setColor(new Color(150, 150, 150));
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            fm = g2.getFontMetrics();
            int subX = (getWidth() - fm.stringWidth(subText)) / 2;
            g2.drawString(subText, subX, y + 30);
        }
    }

    private class TableDarkHeader extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            setBackground(Color.BLACK);
            setForeground(Color.WHITE);
            setFont(getFont().deriveFont(Font.BOLD, 14));
            setBorder(new MatteBorder(0, 0, 2, 0, new Color(52, 152, 219)));
            setHorizontalAlignment(LEFT);

            return this;
        }
    }

    private class TableDarkCell extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            boolean rowSelected = table.getSelectionModel().isSelectedIndex(row);

            if (rowSelected) {
                setBackground(new Color(15, 42, 61));
                setForeground(Color.WHITE);
            } else {

                if (row % 2 == 0) {
                    setBackground(new Color(50, 50, 50));
                } else {
                    setBackground(new Color(30, 30, 30));
                }
                setForeground(Color.WHITE);
            }

            setBorder(new EmptyBorder(0, 5, 0, 5));

            if (column > 0) {
                setHorizontalAlignment(LEFT);
            } else {
                setHorizontalAlignment(LEFT);
            }

            return this;
        }
    }
}
