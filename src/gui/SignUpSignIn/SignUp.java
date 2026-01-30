package gui.SignUpSignIn;

import com.formdev.flatlaf.FlatDarkLaf;
import gui.Home.Home;
import hibernate.ActiveStatus;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.Role;
import java.util.Date;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class SignUp extends javax.swing.JFrame {

    public SignUp() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        pictureBox2 = new model.CustomeComponanets.PictureBox();
        pictureBox4 = new model.CustomeComponanets.PictureBox();
        pictureBox5 = new model.CustomeComponanets.PictureBox();
        pictureBox6 = new model.CustomeComponanets.PictureBox();
        pictureBox7 = new model.CustomeComponanets.PictureBox();
        pictureBox8 = new model.CustomeComponanets.PictureBox();
        pictureBox9 = new model.CustomeComponanets.PictureBox();
        pictureBox10 = new model.CustomeComponanets.PictureBox();
        pictureBox11 = new model.CustomeComponanets.PictureBox();
        pictureBox12 = new model.CustomeComponanets.PictureBox();
        pictureBox13 = new model.CustomeComponanets.PictureBox();
        pictureBox14 = new model.CustomeComponanets.PictureBox();
        pictureBox15 = new model.CustomeComponanets.PictureBox();
        pictureBox16 = new model.CustomeComponanets.PictureBox();
        pictureBox17 = new model.CustomeComponanets.PictureBox();
        pictureBox18 = new model.CustomeComponanets.PictureBox();
        pictureBox19 = new model.CustomeComponanets.PictureBox();
        pictureBox20 = new model.CustomeComponanets.PictureBox();
        pictureBox3 = new model.CustomeComponanets.PictureBox();
        pictureBox21 = new model.CustomeComponanets.PictureBox();
        pictureBox22 = new model.CustomeComponanets.PictureBox();
        jLabel7 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 5));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pictureBox1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-shutdown-32.png"))); // NOI18N
        pictureBox1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pictureBox1MouseClicked(evt);
            }
        });
        jPanel1.add(pictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 40, 40));

        jLabel2.setFont(new java.awt.Font("Garamond", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("SIGN UP");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 810, 50));

        jLabel3.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("WELCOME TO COMPANY NAME ADMIN PANEL");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 810, 50));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("REGISTER");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 740, 160, 40));

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 750, 50, 50));

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-96.png"))); // NOI18N
        jPanel1.add(pictureBox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 90));

        pictureBox5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 770, 30, 30));

        pictureBox6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 780, 20, 20));

        pictureBox7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox7, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 770, 30, 30));

        pictureBox8.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 750, 50, 50));

        pictureBox9.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox9, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 780, 20, 20));

        pictureBox10.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 760, 40, 40));

        pictureBox11.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox11, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 770, 30, 30));

        pictureBox12.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox12, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 780, 20, 20));

        pictureBox13.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox13, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 770, 30, 30));

        pictureBox14.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox14, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 750, 50, 50));

        pictureBox15.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox15, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 780, 20, 20));

        pictureBox16.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox16, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 760, 40, 40));

        pictureBox17.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox17, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 750, 40, 60));

        pictureBox18.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox18, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 710, 60, 100));

        pictureBox19.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox19, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 710, 60, 100));

        pictureBox20.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        pictureBox20.add(pictureBox3);
        pictureBox3.setBounds(20, 30, 50, 50);

        jPanel1.add(pictureBox20, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 720, 70, 90));

        pictureBox21.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 720, 60, 90));

        pictureBox22.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox22, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 750, 40, 60));

        jLabel7.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("FULL NAME");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 780, 20));

        jTextField2.setBackground(new java.awt.Color(255, 255, 255));
        jTextField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(0, 0, 0));
        jTextField2.setBorder(null);
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 770, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 780, 20));

        jLabel9.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("MOBILE NUMBER");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 780, 20));

        jTextField3.setBackground(new java.awt.Color(255, 255, 255));
        jTextField3.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField3.setForeground(new java.awt.Color(0, 0, 0));
        jTextField3.setBorder(null);
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 770, 40));

        jLabel10.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel10.setAlignmentY(0.0F);
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 780, 20));

        jLabel13.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("USERNAME");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 780, 20));

        jTextField5.setBackground(new java.awt.Color(255, 255, 255));
        jTextField5.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField5.setForeground(new java.awt.Color(0, 0, 0));
        jTextField5.setBorder(null);
        jPanel1.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 770, 40));

        jLabel14.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel14.setAlignmentY(0.0F);
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 780, 20));

        jLabel15.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("EMAIL ADDRESS");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 780, 20));

        jTextField6.setBackground(new java.awt.Color(255, 255, 255));
        jTextField6.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField6.setForeground(new java.awt.Color(0, 0, 0));
        jTextField6.setBorder(null);
        jPanel1.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, 770, 40));

        jLabel16.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel16.setAlignmentY(0.0F);
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 780, 20));

        jLabel17.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 0, 0));
        jLabel17.setText("PASSWORD");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 780, 20));

        jLabel18.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 0, 0));
        jLabel18.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel18.setAlignmentY(0.0F);
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 570, 780, 20));

        jLabel19.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(0, 0, 0));
        jLabel19.setText("RE-ENTER PASSWORD");
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, 780, 20));

        jLabel20.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(0, 0, 0));
        jLabel20.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel20.setAlignmentY(0.0F);
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 660, 780, 20));

        jPasswordField1.setBackground(new java.awt.Color(255, 255, 255));
        jPasswordField1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jPasswordField1.setForeground(new java.awt.Color(0, 0, 0));
        jPasswordField1.setBorder(null);
        jPanel1.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 540, 780, 40));

        jPasswordField2.setBackground(new java.awt.Color(255, 255, 255));
        jPasswordField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jPasswordField2.setForeground(new java.awt.Color(0, 0, 0));
        jPasswordField2.setBorder(null);
        jPanel1.add(jPasswordField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 630, 780, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 805, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(812, 805));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pictureBox1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pictureBox1MouseClicked
        System.exit(0);
    }//GEN-LAST:event_pictureBox1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        String fullname = jTextField2.getText();
        String mobile = jTextField3.getText();
        String username = jTextField5.getText();
        String email = jTextField6.getText();

        String password = jPasswordField1.getPassword().toString();
        String rePassword = jPasswordField1.getPassword().toString();

        if (fullname.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter full name!");
        } else if (mobile.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter mobile number!");
        } else if (!Util.isMobileValid(mobile)) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter valid mobile number!");
        } else if (username.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter username!");
        } else if (email.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter email address!");
        } else if (!Util.isEmailValid(email)) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter valid email address!");
        } else if (password.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter password!");
        } else if (password.length() >= 20) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "You should enter maximum length 20!");
        } else if (rePassword.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please re-enter password!");
        } else if (password.equals(rePassword)) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Password didn't match.!");
        } else {

            Session session = HibernateUtil.getSessionFactory().openSession();
            Criteria criteria = session.createCriteria(Admin.class);

            Criterion ctr1 = Restrictions.eq("username", username);
            criteria.add(ctr1);

            if (criteria.list().isEmpty()) {

                Notifications.getInstance().show(Notifications.Type.WARNING, "Username allready exists. please re-enter!");
                
            } else {

                int Active_Status = 1;
                int role = 1;

                ActiveStatus ASID = (ActiveStatus) session.get(ActiveStatus.class, Active_Status);

                Role RID = (Role) session.get(Role.class, role);

                Admin admin = new Admin();
                admin.setFullname(fullname);
                admin.setMobile(mobile);
                admin.setUsername(username);
                admin.setEmail(email);
                admin.setCreated_at(new Date());
                admin.setUpdated_at(new Date());
                admin.setPassword(rePassword);
                admin.setActive_status(ASID);
                admin.setRole(RID);

                session.save(admin);
                session.beginTransaction().commit();

                this.dispose();
                new Home(admin).setVisible(true);

                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Welcome to " + username);

            }

        }

    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        FlatDarkLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SignUp().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private model.CustomeComponanets.PictureBox pictureBox1;
    private model.CustomeComponanets.PictureBox pictureBox10;
    private model.CustomeComponanets.PictureBox pictureBox11;
    private model.CustomeComponanets.PictureBox pictureBox12;
    private model.CustomeComponanets.PictureBox pictureBox13;
    private model.CustomeComponanets.PictureBox pictureBox14;
    private model.CustomeComponanets.PictureBox pictureBox15;
    private model.CustomeComponanets.PictureBox pictureBox16;
    private model.CustomeComponanets.PictureBox pictureBox17;
    private model.CustomeComponanets.PictureBox pictureBox18;
    private model.CustomeComponanets.PictureBox pictureBox19;
    private model.CustomeComponanets.PictureBox pictureBox2;
    private model.CustomeComponanets.PictureBox pictureBox20;
    private model.CustomeComponanets.PictureBox pictureBox21;
    private model.CustomeComponanets.PictureBox pictureBox22;
    private model.CustomeComponanets.PictureBox pictureBox3;
    private model.CustomeComponanets.PictureBox pictureBox4;
    private model.CustomeComponanets.PictureBox pictureBox5;
    private model.CustomeComponanets.PictureBox pictureBox6;
    private model.CustomeComponanets.PictureBox pictureBox7;
    private model.CustomeComponanets.PictureBox pictureBox8;
    private model.CustomeComponanets.PictureBox pictureBox9;
    // End of variables declaration//GEN-END:variables
}
