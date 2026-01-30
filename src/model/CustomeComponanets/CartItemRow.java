package model.CustomeComponanets;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class CartItemRow extends JPanel {

    // Declare components as class fields
    private JComboBox<String> discountBox;
    private JTextField amountField;
    private JCheckBox conditionCheck;
    private JLabel nameLabel;
    private String productName = "bb"; // Default product name

    public CartItemRow() {
        initComponents();
    }

    // Constructor with parameters
    public CartItemRow(String productName) {
        this();
        if (productName != null) {
            this.productName = productName;
            if (nameLabel != null) {
                nameLabel.setText(productName);
            }
        }
    }

    private void initComponents() {
        // 1. Setup the Main Row Panel styling
        setLayout(new BorderLayout());
        setBackground(new Color(33, 33, 33)); // Dark background
        setBorder(new MatteBorder(0, 0, 1, 0, new Color(60, 60, 60))); // Bottom line separator
        setPreferredSize(new Dimension(500, 70)); // Default height
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 70)); // Prevent vertical stretching

        // --- TOP SECTION (Name + Controls) ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false); // Make transparent to show dark background
        topPanel.setBorder(new EmptyBorder(5, 10, 0, 10)); // Padding

        // Left Side: Product Name - Initialize with the stored productName
        nameLabel = new JLabel(productName);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Right Side: Discount, Amount, Close Button
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        controlsPanel.setOpaque(false);

        // Combo Box "Discount"
        String[] options = {"Discount", "Tax"};
        discountBox = new JComboBox<>(options);
        discountBox.setPreferredSize(new Dimension(100, 25));
        
        // Apply dark theme to ComboBox
        discountBox.setBackground(new Color(50, 50, 50));
        discountBox.setForeground(Color.WHITE);
        discountBox.setFocusable(false);

        // Amount Field "0 %"
        JPanel amountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        amountPanel.setOpaque(false);
        amountField = new JTextField("0");
        amountField.setPreferredSize(new Dimension(40, 25));
        amountField.setBackground(new Color(50, 50, 50));
        amountField.setForeground(Color.WHITE);
        amountField.setCaretColor(Color.WHITE);
        amountField.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        
        JLabel percentLabel = new JLabel("%");
        percentLabel.setForeground(Color.GRAY);
        
        amountPanel.add(amountField);
        amountPanel.add(percentLabel);

        // Close "X" Button
        JButton closeBtn = createCloseButton();

        // Add standard controls to the right panel
        controlsPanel.add(discountBox);
        controlsPanel.add(amountPanel);
        controlsPanel.add(closeBtn);

        topPanel.add(nameLabel, BorderLayout.WEST);
        topPanel.add(controlsPanel, BorderLayout.EAST);

        // --- BOTTOM SECTION (Quantity Condition) ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        bottomPanel.setOpaque(false);
        
        conditionCheck = new JCheckBox("Quantity condition");
        conditionCheck.setForeground(Color.WHITE);
        conditionCheck.setOpaque(false);
        conditionCheck.setFocusPainted(false);
        
        bottomPanel.add(conditionCheck);

        // Add Top and Bottom to the Main Panel
        add(topPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createCloseButton() {
        JButton closeBtn = new JButton("X");
        closeBtn.setForeground(new Color(200, 200, 200));
        closeBtn.setBackground(new Color(70, 70, 70));
        closeBtn.setContentAreaFilled(true);
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.setPreferredSize(new Dimension(25, 25));
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> removeSelf());
        return closeBtn;
    }

    // Helper method to remove this row
    private void removeSelf() {
        Container parent = getParent();
        if (parent != null) {
            parent.remove(this);
            parent.revalidate();
            parent.repaint();
        }
    }

    // Getters and Setters
    public String getProductName() {
        return nameLabel != null ? nameLabel.getText() : productName;
    }

    public void setProductName(String name) {
        if (name != null) {
            this.productName = name;
            if (nameLabel != null) {
                nameLabel.setText(name);
            }
        }
    }

    public String getAmount() {
        return amountField != null ? amountField.getText() : "0";
    }

    public void setAmount(String amount) {
        if (amountField != null && amount != null) {
            amountField.setText(amount);
        }
    }

    public String getDiscountType() {
        return discountBox != null ? (String) discountBox.getSelectedItem() : "Discount";
    }

    public void setDiscountType(String type) {
        if (discountBox != null && type != null) {
            discountBox.setSelectedItem(type);
        }
    }

    public boolean isConditionEnabled() {
        return conditionCheck != null && conditionCheck.isSelected();
    }

    public void setConditionEnabled(boolean enabled) {
        if (conditionCheck != null) {
            conditionCheck.setSelected(enabled);
        }
    }
}