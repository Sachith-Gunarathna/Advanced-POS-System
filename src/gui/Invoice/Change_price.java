package gui.Invoice;

import hibernate.HibernateUtil;
import hibernate.Product;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import model.InvoiceItem;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class Change_price extends javax.swing.JFrame {

    private String typeNumbers = "";

    private static final String YES = "YES";
    private static final String NO = "NO";

    private Session session;

    private int product_id;
    private double sale_price;
    private String product_name;
    private String default_qty;

    private Object result;

    final Change_price QTC = this;

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public Change_price(int productId, String productName, double salePrice, String defaultQty) {
        this.product_id = productId;
        this.product_name = productName;
        this.sale_price = salePrice;
        this.default_qty = defaultQty;

        session = HibernateUtil.getSessionFactory().openSession();

        initComponents();
        setUpKeyboardInput();

        jFormattedTextField1.requestFocusInWindow();

        loadData();
    }

    private void loadData() {

        typeNumbers = String.valueOf(getSale_price());

        jLabel15.setText("PRODUCT " + getProduct_name() + "");
        jLabel16.setText("ORIGINAL PRICE : " + getSale_price());
        jFormattedTextField1.setText(typeNumbers);
        jFormattedTextField1.selectAll();
    }

    private void setUpKeyboardInput() {

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "focusProducts");
        getRootPane().getActionMap().put("focusProducts", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QTC.dispose();
            }
        });

        jFormattedTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                handleKeyTyped(evt);
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    SavePrice();
                    e.consume();
                }
            }

        });

        jFormattedTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                syncTextFieldWithVariable();
            }
        });
    }

    private void syncTextFieldWithVariable() {
        String text = jFormattedTextField1.getText();

        if (text.isEmpty() || text.equals("-") || text.equals(".") || text.equals("-.")) {
            jFormattedTextField1.setText(String.valueOf(sale_price));
            typeNumbers = String.valueOf(sale_price);
        } else {
            typeNumbers = text;
        }
    }

    private void numberButton(java.awt.event.ActionEvent evt, String number) {

        String currentText = jFormattedTextField1.getText();

        if (currentText.equals("0") && !number.equals(".")) {
            typeNumbers = "";
        }

        typeNumbers += number;
        jFormattedTextField1.setText(typeNumbers);
        jFormattedTextField1.requestFocusInWindow();
        jFormattedTextField1.setCaretPosition(typeNumbers.length());
    }

    private void handleKeyTyped(java.awt.event.KeyEvent evt) {
        char c = evt.getKeyChar();
        String currentText = jFormattedTextField1.getText();

        if (c == KeyEvent.VK_ENTER) {
            evt.consume();
            SavePrice();
            return;
        }

        if (c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE) {
            evt.consume();

            if (!currentText.isEmpty() && !currentText.equals("-")) {
                typeNumbers = currentText.substring(0, currentText.length() - 1);

                if (typeNumbers.isEmpty() || typeNumbers.equals("-")) {
                    typeNumbers = "0";
                }
                jFormattedTextField1.setText(typeNumbers);

            }

            return;
        }

        if (Character.isDigit(c) || c == '.' || c == '-') {
            evt.consume();

            if (c == '-') {
                if (currentText.isEmpty() || currentText.equals("0")) {
                    typeNumbers = "-";
                } else if (!currentText.contains("-")) {
                    typeNumbers = "-" + currentText;
                } else {
                    typeNumbers = currentText.replace("-", "");
                }
            } else if (c == '.') {
                if (!currentText.contains(".")) {
                    if (currentText.isEmpty() || currentText.equals("-")) {
                        typeNumbers += "0.";
                    } else {
                        typeNumbers += ".";
                    }
                }
            } else {
                if (currentText.equals("0") || currentText.equals("-0")) {
                    typeNumbers = (currentText.contains("-") ? "-" : "") + c;
                } else {
                    typeNumbers += c;
                }
            }

            jFormattedTextField1.setText(typeNumbers);
            jFormattedTextField1.setCaretPosition(typeNumbers.length());
        } else {
            evt.consume();
        }
    }

    private void SavePrice() {
        SavePrice(jFormattedTextField1.getText().trim());
    }

    private void SavePrice(String price) {
        try {

            if (price == null || price.trim().isEmpty()) {
                Notifications.getInstance().show(Notifications.Type.ERROR, Notifications.Location.TOP_RIGHT, "Please enter a valid price");
                jFormattedTextField1.requestFocus();
                return;
            }

            double priceValue;
            try {
                priceValue = Double.parseDouble(price.trim());
                if (priceValue <= 0) {
                    Notifications.getInstance().show(Notifications.Type.ERROR, Notifications.Location.TOP_RIGHT, "Price must be greater than 0");
                    jFormattedTextField1.selectAll();
                    jFormattedTextField1.requestFocus();
                    return;
                }
            } catch (NumberFormatException e) {
                Notifications.getInstance().show(Notifications.Type.ERROR, Notifications.Location.TOP_RIGHT, "Please enter a valid number for price");
                jFormattedTextField1.selectAll();
                jFormattedTextField1.requestFocus();
                return;
            }

            Product product = null;

            Criteria criteria = session.createCriteria(Product.class);
            criteria.add(Restrictions.eq("id", getProduct_id()));
            product = (Product) criteria.uniqueResult();

            if (product == null) {
                Notifications.getInstance().show(Notifications.Type.ERROR, Notifications.Location.TOP_RIGHT, "Product not found");
                return;
            }

            Object defaultQty = product.getDefault_qty();

            

                createInvoiceItemWithPrice(priceValue, product, defaultQty);
                System.out.println("OOK");


        } catch (Exception e) {
            e.printStackTrace();
            Notifications.getInstance().show(Notifications.Type.ERROR, Notifications.Location.TOP_RIGHT, "Error saving price: " + e.getMessage());

        }

    }
    private void createInvoiceItemWithPrice(double priceValue, Product product, Object defaultQtyObj) {

        InvoiceItem invoiceItem = new InvoiceItem();
        invoiceItem.setProduct_id(getProduct_id());
        invoiceItem.setProduct_name(getProduct_name());
        invoiceItem.setChange_price(priceValue);

        int quantity = 1;
        if (defaultQtyObj instanceof Number) {
            quantity = ((Number) defaultQtyObj).intValue();
        } else if (defaultQtyObj != null) {
            String defaultQtyStr = defaultQtyObj.toString();

            if (NO.equals(defaultQtyStr)) {
                try {
                    quantity = Integer.parseInt(defaultQtyStr);
                } catch (NumberFormatException e) {
                    quantity = 1;
                }
            }
        }

        invoiceItem.setQty(quantity);

        setResult(invoiceItem);
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        Num1 = new javax.swing.JButton();
        Num2 = new javax.swing.JButton();
        Num3 = new javax.swing.JButton();
        Num4 = new javax.swing.JButton();
        Num5 = new javax.swing.JButton();
        Num6 = new javax.swing.JButton();
        Num7 = new javax.swing.JButton();
        Num8 = new javax.swing.JButton();
        Num9 = new javax.swing.JButton();
        Minus = new javax.swing.JButton();
        Num0 = new javax.swing.JButton();
        Dot = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        ESC = new javax.swing.JButton();
        Clear = new javax.swing.JButton();
        Enter = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jFormattedTextField1 = new javax.swing.JFormattedTextField();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setAlwaysOnTop(true);
        setUndecorated(true);
        setResizable(false);
        addWindowFocusListener(new java.awt.event.WindowFocusListener() {
            public void windowGainedFocus(java.awt.event.WindowEvent evt) {
            }
            public void windowLostFocus(java.awt.event.WindowEvent evt) {
                formWindowLostFocus(evt);
            }
        });
        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                formKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                formKeyTyped(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setText("CHANGE PRICE");

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new java.awt.GridLayout(4, 4, 5, 5));

        Num1.setBackground(new java.awt.Color(0, 0, 0));
        Num1.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num1.setForeground(new java.awt.Color(255, 255, 255));
        Num1.setText("1");
        Num1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num1ActionPerformed(evt);
            }
        });
        jPanel2.add(Num1);

        Num2.setBackground(new java.awt.Color(0, 0, 0));
        Num2.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num2.setForeground(new java.awt.Color(255, 255, 255));
        Num2.setText("2");
        Num2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num2ActionPerformed(evt);
            }
        });
        jPanel2.add(Num2);

        Num3.setBackground(new java.awt.Color(0, 0, 0));
        Num3.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num3.setForeground(new java.awt.Color(255, 255, 255));
        Num3.setText("3");
        Num3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num3ActionPerformed(evt);
            }
        });
        jPanel2.add(Num3);

        Num4.setBackground(new java.awt.Color(0, 0, 0));
        Num4.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num4.setForeground(new java.awt.Color(255, 255, 255));
        Num4.setText("4");
        Num4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num4ActionPerformed(evt);
            }
        });
        jPanel2.add(Num4);

        Num5.setBackground(new java.awt.Color(0, 0, 0));
        Num5.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num5.setForeground(new java.awt.Color(255, 255, 255));
        Num5.setText("5");
        Num5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num5ActionPerformed(evt);
            }
        });
        jPanel2.add(Num5);

        Num6.setBackground(new java.awt.Color(0, 0, 0));
        Num6.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num6.setForeground(new java.awt.Color(255, 255, 255));
        Num6.setText("6");
        Num6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num6ActionPerformed(evt);
            }
        });
        jPanel2.add(Num6);

        Num7.setBackground(new java.awt.Color(0, 0, 0));
        Num7.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num7.setForeground(new java.awt.Color(255, 255, 255));
        Num7.setText("7");
        Num7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num7ActionPerformed(evt);
            }
        });
        jPanel2.add(Num7);

        Num8.setBackground(new java.awt.Color(0, 0, 0));
        Num8.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num8.setForeground(new java.awt.Color(255, 255, 255));
        Num8.setText("8");
        Num8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num8ActionPerformed(evt);
            }
        });
        jPanel2.add(Num8);

        Num9.setBackground(new java.awt.Color(0, 0, 0));
        Num9.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num9.setForeground(new java.awt.Color(255, 255, 255));
        Num9.setText("9");
        Num9.setPreferredSize(new java.awt.Dimension(75, 100));
        Num9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num9ActionPerformed(evt);
            }
        });
        jPanel2.add(Num9);

        Minus.setBackground(new java.awt.Color(0, 0, 0));
        Minus.setFont(new java.awt.Font("Perpetua", 1, 48)); // NOI18N
        Minus.setForeground(new java.awt.Color(255, 255, 255));
        Minus.setText("-");
        Minus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MinusActionPerformed(evt);
            }
        });
        jPanel2.add(Minus);

        Num0.setBackground(new java.awt.Color(0, 0, 0));
        Num0.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        Num0.setForeground(new java.awt.Color(255, 255, 255));
        Num0.setText("0");
        Num0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Num0ActionPerformed(evt);
            }
        });
        jPanel2.add(Num0);

        Dot.setBackground(new java.awt.Color(0, 0, 0));
        Dot.setFont(new java.awt.Font("Perpetua", 1, 48)); // NOI18N
        Dot.setForeground(new java.awt.Color(255, 255, 255));
        Dot.setText(".");
        Dot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DotActionPerformed(evt);
            }
        });
        jPanel2.add(Dot);

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));

        ESC.setBackground(new java.awt.Color(0, 0, 0));
        ESC.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        ESC.setForeground(new java.awt.Color(255, 255, 255));
        ESC.setText("esc");
        ESC.setPreferredSize(new java.awt.Dimension(75, 22));
        ESC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ESCActionPerformed(evt);
            }
        });

        Clear.setBackground(new java.awt.Color(0, 0, 0));
        Clear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-clear-symbol-40.png"))); // NOI18N
        Clear.setPreferredSize(new java.awt.Dimension(75, 22));
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });

        Enter.setBackground(new java.awt.Color(0, 0, 0));
        Enter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-enter-key-48.png"))); // NOI18N
        Enter.setPreferredSize(new java.awt.Dimension(75, 22));
        Enter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EnterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ESC, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE)
            .addComponent(Clear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Enter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(Clear, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ESC, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Enter, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE))
        );

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("PRODUCT : \"NAME\"");

        jFormattedTextField1.setBackground(new java.awt.Color(0, 0, 0));
        jFormattedTextField1.setForeground(new java.awt.Color(255, 255, 255));
        jFormattedTextField1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jFormattedTextField1.setText("0");
        jFormattedTextField1.setFont(new java.awt.Font("SansSerif", 1, 34)); // NOI18N
        jFormattedTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jFormattedTextField1KeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jFormattedTextField1KeyTyped(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("PRICE : 00.0");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jFormattedTextField1)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(jFormattedTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(343, 434));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowLostFocus(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowLostFocus
        this.dispose();
    }//GEN-LAST:event_formWindowLostFocus

    private void Num1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num1ActionPerformed
        numberButton(evt, "1");
    }//GEN-LAST:event_Num1ActionPerformed

    private void Num2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num2ActionPerformed
        numberButton(evt, "2");
    }//GEN-LAST:event_Num2ActionPerformed

    private void Num3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num3ActionPerformed
        numberButton(evt, "3");
    }//GEN-LAST:event_Num3ActionPerformed

    private void Num4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num4ActionPerformed
        numberButton(evt, "4");
    }//GEN-LAST:event_Num4ActionPerformed

    private void Num5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num5ActionPerformed
        numberButton(evt, "5");
    }//GEN-LAST:event_Num5ActionPerformed

    private void Num6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num6ActionPerformed
        numberButton(evt, "6");
    }//GEN-LAST:event_Num6ActionPerformed

    private void Num7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num7ActionPerformed
        numberButton(evt, "7");
    }//GEN-LAST:event_Num7ActionPerformed

    private void Num8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num8ActionPerformed
        numberButton(evt, "8");
    }//GEN-LAST:event_Num8ActionPerformed

    private void Num9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num9ActionPerformed
        numberButton(evt, "9");
    }//GEN-LAST:event_Num9ActionPerformed

    private void MinusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MinusActionPerformed
        String currentText = jFormattedTextField1.getText();

        if (currentText.equals("0") || currentText.isEmpty()) {
            typeNumbers = "-";
            jFormattedTextField1.setText(typeNumbers);
        } else if (!currentText.contains("-")) {
            typeNumbers = "-" + currentText;
            jFormattedTextField1.setText(typeNumbers);
        } else {
            typeNumbers = currentText.substring(1);
            jFormattedTextField1.setText(typeNumbers);
        }
        jFormattedTextField1.requestFocusInWindow();
    }//GEN-LAST:event_MinusActionPerformed

    private void Num0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num0ActionPerformed
        numberButton(evt, "0");
    }//GEN-LAST:event_Num0ActionPerformed

    private void DotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DotActionPerformed
        String currentText = jFormattedTextField1.getText();

        if (!currentText.contains(".")) {

            if (currentText.isEmpty() || currentText.equals("-")) {
                typeNumbers = currentText + "0.";
            } else {
                typeNumbers = currentText + ".";
            }
            jFormattedTextField1.setText(typeNumbers);
        }
        jFormattedTextField1.requestFocusInWindow();
    }//GEN-LAST:event_DotActionPerformed

    private void ESCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ESCActionPerformed
        this.dispose();
    }//GEN-LAST:event_ESCActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        String currentText = jFormattedTextField1.getText();

        if (!currentText.isEmpty() && !currentText.equals("0")) {
            typeNumbers = currentText.substring(0, currentText.length() - 1);
            jFormattedTextField1.setText(typeNumbers.isEmpty() ? "0" : typeNumbers);
        } else {
            jFormattedTextField1.setText("0");
            typeNumbers = "";
        }
        jFormattedTextField1.requestFocusInWindow();


    }//GEN-LAST:event_ClearActionPerformed

    private void formKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyTyped

    }//GEN-LAST:event_formKeyTyped

    private void jFormattedTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jFormattedTextField1KeyReleased

    }//GEN-LAST:event_jFormattedTextField1KeyReleased

    private void jFormattedTextField1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jFormattedTextField1KeyTyped

    }//GEN-LAST:event_jFormattedTextField1KeyTyped

    private void EnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EnterActionPerformed

        SavePrice(jFormattedTextField1.getText());

    }//GEN-LAST:event_EnterActionPerformed

    private void formKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyPressed

    }//GEN-LAST:event_formKeyPressed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton Dot;
    private javax.swing.JButton ESC;
    private javax.swing.JButton Enter;
    private javax.swing.JButton Minus;
    private javax.swing.JButton Num0;
    private javax.swing.JButton Num1;
    private javax.swing.JButton Num2;
    private javax.swing.JButton Num3;
    private javax.swing.JButton Num4;
    private javax.swing.JButton Num5;
    private javax.swing.JButton Num6;
    private javax.swing.JButton Num7;
    private javax.swing.JButton Num8;
    private javax.swing.JButton Num9;
    private javax.swing.JFormattedTextField jFormattedTextField1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public double getSale_price() {
        return sale_price;
    }

    public void setSale_price(double sale_price) {
        this.sale_price = sale_price;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getDefault_qty() {
        return default_qty;
    }

    public void setDefault_qty(String default_qty) {
        this.default_qty = default_qty;
    }
}
