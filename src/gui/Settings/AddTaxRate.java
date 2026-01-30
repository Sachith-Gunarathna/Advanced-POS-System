package gui.Settings;

import hibernate.ActiveStatus;
import hibernate.HibernateUtil;
import hibernate.Tax;
import java.util.Date;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class AddTaxRate extends javax.swing.JFrame {

    Session session;
    private String taxCode;

    private static final String YES = "YES";

    public AddTaxRate() {
        initComponents();

        session = HibernateUtil.getSessionFactory().openSession();

        if (taxCode != null) {
            jTextField3.setEditable(false);
        } else {
            jTextField3.setEditable(true);
        }
    }

    public void filterTax(String TC) {
        taxCode = TC;
        Criteria criteria = session.createCriteria(Tax.class);
        criteria.add(Restrictions.eq("code", taxCode));
        Tax tax = (Tax) criteria.uniqueResult();

        if (tax != null) {

            jTextField2.setText(tax.getName());
            jTextField3.setText(tax.getCode());
            quantitySelector1.setValue(tax.getRate());

            toggleSwitch1.setSelected(YES.equals(String.valueOf(tax.getFixed())));
            toggleSwitch2.setSelected("1".equals(String.valueOf(tax.getActiveId().getId())));

        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Next1 = new model.CustomeComponanets.PictureBox();
        Next2 = new model.CustomeComponanets.PictureBox();
        jLabel37 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        toggleSwitch1 = new model.CustomeComponanets.ToggleSwitch();
        jLabel28 = new javax.swing.JLabel();
        toggleSwitch2 = new model.CustomeComponanets.ToggleSwitch();
        jSeparator1 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        quantitySelector1 = new model.CustomeComponanets.QuantitySelector();
        jLabel17 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setUndecorated(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Next1.setToolTipText("");
        Next1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Next1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-next-24.png"))); // NOI18N
        Next1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Next1MouseEntered(evt);
            }
        });
        jPanel1.add(Next1, new org.netbeans.lib.awtextra.AbsoluteConstraints(979, 6, 58, 26));

        Next2.setToolTipText("");
        Next2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Next2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-next-24 (1).png"))); // NOI18N
        Next2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Next2MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Next2MouseExited(evt);
            }
        });
        jPanel1.add(Next2, new org.netbeans.lib.awtextra.AbsoluteConstraints(979, 6, 58, 26));

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("NEW TAX RATE");
        jPanel1.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 130, -1));

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("RATE");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 400, 23));

        jTextField2.setBackground(new java.awt.Color(0, 0, 0));
        jTextField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(255, 255, 255));
        jTextField2.setBorder(null);
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 450, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 450, 20));

        jLabel9.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("------------------------------------------------------------------------------------------");
        jLabel9.setAlignmentY(0.0F);
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 120, 450, 20));

        jTextField3.setBackground(new java.awt.Color(0, 0, 0));
        jTextField3.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField3.setForeground(new java.awt.Color(255, 255, 255));
        jTextField3.setBorder(null);
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 90, 450, 40));

        jLabel16.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("CODE");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 60, 450, 23));

        jLabel27.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("FIXED");
        jPanel1.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 310, 87, -1));

        toggleSwitch1.setText("toggleSwitch1");
        jPanel1.add(toggleSwitch1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, -1, -1));

        jLabel28.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("ENABLED");
        jPanel1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 310, 87, -1));

        toggleSwitch2.setText("toggleSwitch1");
        jPanel1.add(toggleSwitch2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 300, -1, -1));

        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 660, 1020, 10));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jButton1.setText("SAVE");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 690, 125, 41));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-cancel-24.png"))); // NOI18N
        jButton2.setText("CANCEL");
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 690, 140, 41));
        jPanel1.add(quantitySelector1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, -1, -1));

        jLabel17.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("NAME");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 450, 23));

        jLabel24.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("%");
        jPanel1.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 30, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(1043, 750));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Next1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Next1MouseEntered
        Next1.setVisible(false);
        Next2.setVisible(true);
    }//GEN-LAST:event_Next1MouseEntered

    private void Next2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Next2MouseClicked
        this.dispose();
    }//GEN-LAST:event_Next2MouseClicked

    private void Next2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Next2MouseExited
        Next1.setVisible(true);
        Next2.setVisible(false);
    }//GEN-LAST:event_Next2MouseExited

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        Tax taxes;

        String taxName = jTextField2.getText().trim();
        String taxCode = jTextField3.getText().trim();
        int taxRate = quantitySelector1.getValue();

        if (taxName.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter tax name!");
            return;
        }

        if (taxCode.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter tax code!");
            return;
        }

        if (taxRate == 0) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please set tax rate!");
            return;
        }

        Tax.Fixed fixed_taxRate = toggleSwitch1.isOn() ? Tax.Fixed.YES : Tax.Fixed.NO;
        String active_status = toggleSwitch2.isOn() ? "1" : "2";

        Criteria criteria = session.createCriteria(Tax.class);
        criteria.add(Restrictions.eq("code", taxCode));
        Tax tax = (Tax) criteria.uniqueResult();

        if (tax.getCode().equals(taxCode)) {

            taxes = (Tax) session.get(Tax.class, tax.getId());
            taxes.setUpdated_at(new Date());

        } else {
            taxes = new Tax();
            taxes.setCreated_at(new Date());
            taxes.setUpdated_at(new Date());
        }

        taxes.setName(taxName);
        taxes.setCode(taxCode);
        taxes.setRate(taxRate);

        ActiveStatus ASID = (ActiveStatus) session.get(ActiveStatus.class, Integer.parseInt(active_status));
        taxes.setActiveId(ASID);

        taxes.setFixed(fixed_taxRate);

        if (tax.getCode().equals(taxCode)) {
            session.update(tax);
        } else {
            session.save(tax);
        }

        session.beginTransaction().commit();

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private model.CustomeComponanets.PictureBox Next1;
    private model.CustomeComponanets.PictureBox Next2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private model.CustomeComponanets.QuantitySelector quantitySelector1;
    private model.CustomeComponanets.ToggleSwitch toggleSwitch1;
    private model.CustomeComponanets.ToggleSwitch toggleSwitch2;
    // End of variables declaration//GEN-END:variables
}
