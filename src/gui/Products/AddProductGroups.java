package gui.Products;

import hibernate.GroupProduct;
import hibernate.HibernateUtil;
import hibernate.Product;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class AddProductGroups extends javax.swing.JFrame {

    private Session session;
    private int UPGID;

    public AddProductGroups() {
        initComponents();

        session = HibernateUtil.getSessionFactory().openSession();
        ResetComponantes();
    }

    private void ResetComponantes() {

        jTextField2.setText("");
        Next2.setVisible(false);
        Refresh2.setVisible(false);
        Edit2.setVisible(false);
        Delete2.setVisible(false);
        jButton1.setVisible(true);
        jButton3.setVisible(false);

        loadGroupData();

    }

    public void loadPassingGPD(int Id) {

        Criteria ctr1 = session.createCriteria(GroupProduct.class);
        ctr1.add(Restrictions.eq("id", Id));
        UPGID = Id;

        if (ctr1.list().isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Group not found!");
            return;
        } else {

            GroupProduct group = (GroupProduct) ctr1.uniqueResult();
            jTextField2.setText(group.getName());
            jButton1.setVisible(false);
            jButton3.setVisible(true);

        }

    }

    private void loadGroupData() {

        Criteria ctr1 = session.createCriteria(GroupProduct.class);
        ctr1.addOrder(Order.desc("id"));

        List<GroupProduct> groupList = ctr1.list();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        for (GroupProduct gp : groupList) {

            Vector v = new Vector();
            v.add(gp.getId());
            v.add(gp.getName());

            model.addRow(v);
        }

        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(JLabel.CENTER);

        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(JLabel.LEFT);

        jTable1.getColumnModel().getColumn(0).setCellRenderer(centerRender);
        jTable1.getColumnModel().getColumn(1).setCellRenderer(centerRender);

        jTable1.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        Next1 = new model.CustomeComponanets.PictureBox();
        Next2 = new model.CustomeComponanets.PictureBox();
        jPanel2 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        Refresh1 = new model.CustomeComponanets.PictureBox();
        Refresh2 = new model.CustomeComponanets.PictureBox();
        jLabel25 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        Edit1 = new model.CustomeComponanets.PictureBox();
        Edit2 = new model.CustomeComponanets.PictureBox();
        jLabel27 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        Delete1 = new model.CustomeComponanets.PictureBox();
        Delete2 = new model.CustomeComponanets.PictureBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("ADD PRODUCT GROUPS");
        jPanel1.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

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

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));

        jPanel9.setBackground(new java.awt.Color(51, 51, 51));
        jPanel9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel9.setEnabled(false);
        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel9MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel9jPanel4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel9jPanel4MouseExited(evt);
            }
        });

        Refresh1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-refresh-100.png"))); // NOI18N
        Refresh1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Refresh1Refresh1MouseEntered(evt);
            }
        });

        Refresh2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Refresh2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-refresh-100 (1).png"))); // NOI18N

        jLabel25.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("REFRESH");
        jLabel25.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Refresh2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Refresh1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Refresh2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Refresh1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jLabel25)
                .addContainerGap())
        );

        jPanel11.setBackground(new java.awt.Color(51, 51, 51));
        jPanel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel11.setEnabled(false);
        jPanel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel11MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel11MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel11MouseExited(evt);
            }
        });

        Edit1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-pencil-100.png"))); // NOI18N

        Edit2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Edit2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-pencil-100 (1).png"))); // NOI18N
        Edit2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Edit2MouseEntered(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("EDIT");
        jLabel27.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(Edit1, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                        .addComponent(Edit2, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE))
                    .addGap(0, 0, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                    .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Edit1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Edit2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addComponent(jLabel27)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel12.setBackground(new java.awt.Color(51, 51, 51));
        jPanel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel12.setEnabled(false);
        jPanel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel12MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel12MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel12MouseExited(evt);
            }
        });
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel28.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("DELETE PRODUCT");
        jLabel28.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel12.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 56, 150, -1));

        Delete1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-delete-100.png"))); // NOI18N
        jPanel12.add(Delete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(59, 5, 38, 45));

        Delete2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Delete2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-delete-100 (1).png"))); // NOI18N
        jPanel12.add(Delete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(59, 6, 38, 45));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 51, -1, -1));

        jTable1.setBackground(new java.awt.Color(0, 0, 0));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NAME"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 262, 683, 278));

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("NAME");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 450, 23));

        jTextField2.setBackground(new java.awt.Color(0, 0, 0));
        jTextField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(255, 255, 255));
        jTextField2.setBorder(null);
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 450, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("--------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 470, 20));

        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 240, 683, 10));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jButton1.setText("SAVE");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(385, 550, 150, 41));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-cancel-24.png"))); // NOI18N
        jButton2.setText("CANCEL");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 550, -1, 41));

        jButton3.setBackground(new java.awt.Color(0, 0, 0));
        jButton3.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jButton3.setText("UPDATE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(385, 550, 150, 41));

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

        setSize(new java.awt.Dimension(697, 606));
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

    private void Refresh1Refresh1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Refresh1Refresh1MouseEntered

    }//GEN-LAST:event_Refresh1Refresh1MouseEntered

    private void jPanel9jPanel4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9jPanel4MouseEntered
        Refresh1.setVisible(false);
        Refresh2.setVisible(true);
        jLabel25.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel9jPanel4MouseEntered

    private void jPanel9jPanel4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9jPanel4MouseExited
        Refresh1.setVisible(true);
        Refresh2.setVisible(false);
        jLabel25.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel9jPanel4MouseExited

    private void Edit2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Edit2MouseEntered

    }//GEN-LAST:event_Edit2MouseEntered

    private void jPanel11MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseEntered
        Edit1.setVisible(false);
        Edit2.setVisible(true);
        jLabel27.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel11MouseEntered

    private void jPanel11MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseExited
        Edit1.setVisible(true);
        Edit2.setVisible(false);
        jLabel27.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel11MouseExited

    private void jPanel12MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseEntered
        Delete1.setVisible(false);
        Delete2.setVisible(true);
        jLabel28.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel12MouseEntered

    private void jPanel12MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseExited
        Delete1.setVisible(true);
        Delete2.setVisible(false);
        jLabel28.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel12MouseExited

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String name = jTextField2.getText().trim();

        if (name == null || name.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter group name!");
            return;
        }

        Criteria ctr1 = session.createCriteria(GroupProduct.class);
        ctr1.add(Restrictions.eq("name", name));
        ctr1.setProjection(Projections.rowCount());

        Long count = (Long) ctr1.uniqueResult();

        if (count != null && count > 0) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Group name already exists!");
            return;
        }

        GroupProduct group = new GroupProduct();
        group.setName(name);

        session.save(group);
        session.beginTransaction().commit();
        ResetComponantes();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        ResetComponantes();
    }//GEN-LAST:event_jPanel9MouseClicked

    private void jPanel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseClicked

        if (evt.getClickCount() == 1) {
            int getSelectedRow = jTable1.getSelectedRow();
            if (getSelectedRow >= 0) {

                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this group?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    int groupId = (int) jTable1.getValueAt(getSelectedRow, 0);

                    Criteria ctr1 = session.createCriteria(Product.class);
                    ctr1.add(Restrictions.eq("group_product.id", groupId));
                    Product product = (Product) ctr1.uniqueResult();

                    if (product != null) {
                        Notifications.getInstance().show(Notifications.Type.INFO, "Please delete products first assign this group!");
                        return;
                    } else {
                        GroupProduct group = (GroupProduct) session.get(GroupProduct.class, groupId);
                        if (group != null) {
                            session.delete(group);
                            session.beginTransaction().commit();
                            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Group deleted successfully!");

                        } else {
                            Notifications.getInstance().show(Notifications.Type.INFO, "Group not found!");
                            return;
                        }

                    }
                }

            } else {
                Notifications.getInstance().show(Notifications.Type.WARNING, "Please select Group!");
                return;
            }

        }

    }//GEN-LAST:event_jPanel12MouseClicked

    private void jPanel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseClicked

        if (evt.getClickCount() == 1) {
            int getSelectedRow = jTable1.getSelectedRow();
            if (getSelectedRow >= 0) {
                UPGID = (int) jTable1.getValueAt(getSelectedRow, 0);
                jTextField2.setText(String.valueOf(jTable1.getValueAt(getSelectedRow, 1)));

                jButton1.setVisible(false);
                jButton3.setVisible(true);
            }
        } else {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please select Group!");
            return;
        }

    }//GEN-LAST:event_jPanel11MouseClicked

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            int getSelectedRow = jTable1.getSelectedRow();
            if (getSelectedRow >= 0) {
                UPGID = (int) jTable1.getValueAt(getSelectedRow, 0);
                jTextField2.setText(String.valueOf(jTable1.getValueAt(getSelectedRow, 1)));

                jButton1.setVisible(false);
                jButton3.setVisible(true);

            } else {
                Notifications.getInstance().show(Notifications.Type.WARNING, "Please select Group!");
                return;
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        GroupProduct group = (GroupProduct) session.get(GroupProduct.class, UPGID);
        Criteria ctr = session.createCriteria(GroupProduct.class);
        ctr.add(Restrictions.eq("id", group.getId()));

        if (ctr.list().isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Group not found!");
            return;
        } else {
            group.setName(jTextField2.getText());
            session.update(group);
            session.beginTransaction().commit();

            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Group update successfully!");
            ResetComponantes();
        }

    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private model.CustomeComponanets.PictureBox Delete1;
    private model.CustomeComponanets.PictureBox Delete2;
    private model.CustomeComponanets.PictureBox Edit1;
    private model.CustomeComponanets.PictureBox Edit2;
    private model.CustomeComponanets.PictureBox Next1;
    private model.CustomeComponanets.PictureBox Next2;
    private model.CustomeComponanets.PictureBox Refresh1;
    private model.CustomeComponanets.PictureBox Refresh2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
