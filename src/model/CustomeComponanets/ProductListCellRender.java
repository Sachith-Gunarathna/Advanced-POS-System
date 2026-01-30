package model.CustomeComponanets;

import hibernate.Product;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListCellRenderer;
import javax.swing.border.EmptyBorder;

public class ProductListCellRender extends JPanel implements ListCellRenderer<Product> {

    private JLabel nameLabel = new JLabel();
    private JLabel priceLabel = new JLabel();

    public ProductListCellRender() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(5, 10, 5, 10));

        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        priceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        add(nameLabel, BorderLayout.WEST);
        add(priceLabel, BorderLayout.EAST);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Product> list, Product product, int index, boolean isSelected, boolean cellHasFocus) {

        nameLabel.setText(product.getName());
        priceLabel.setText(String.format("%,.2f", product.getSale_price()));

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            nameLabel.setForeground(list.getSelectionForeground());
            priceLabel.setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
            nameLabel.setForeground(Color.WHITE);
            priceLabel.setForeground(Color.WHITE);
        }

        setEnabled(list.isEnabled());
        setFont(list.getFont());

        return this;

    }

}
