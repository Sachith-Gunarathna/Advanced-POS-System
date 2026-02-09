package gui.SignUpSignIn;

import com.formdev.flatlaf.FlatDarkLaf;
import gui.Home.Home;
import hibernate.ActiveStatus;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.Role;
import java.awt.Color;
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
        setBackground(new Color(0,0,0,0));

        jTextField2.setOpaque(false);
        jTextField3.setOpaque(false);
        jTextField5.setOpaque(false);
        jTextField6.setOpaque(false);

        jPasswordField1.setOpaque(false);
        jPasswordField1.setOpaque(false);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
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
        pictureBox2 = new model.CustomeComponanets.PictureBox();
        pictureBox3 = new model.CustomeComponanets.PictureBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        jPanel1 = new model.CustomeComponanets.RoundedPanel(50);
        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pictureBox1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-shutdown-32.png"))); // NOI18N
        pictureBox1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pictureBox1MouseClicked(evt);
            }
        });
        jPanel1.add(pictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 40, 40));

        jLabel2.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 40)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("SIGN UP");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 810, 50));

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("REGISTER");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 740, 160, 40));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FULL NAME");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 780, 20));

        jTextField2.setBackground(new java.awt.Color(255, 255, 255));
        jTextField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(0, 0, 0));
        jTextField2.setBorder(null);
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 770, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 780, 20));

        jLabel9.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("MOBILE NUMBER");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 780, 20));

        jTextField3.setBackground(new java.awt.Color(255, 255, 255));
        jTextField3.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField3.setForeground(new java.awt.Color(0, 0, 0));
        jTextField3.setBorder(null);
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 770, 40));

        jLabel10.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel10.setAlignmentY(0.0F);
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 780, 20));

        jLabel13.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("USERNAME");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 780, 20));

        jTextField5.setBackground(new java.awt.Color(255, 255, 255));
        jTextField5.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField5.setForeground(new java.awt.Color(0, 0, 0));
        jTextField5.setBorder(null);
        jPanel1.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 770, 40));

        jLabel14.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel14.setAlignmentY(0.0F);
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 780, 20));

        jLabel15.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("EMAIL ADDRESS");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 780, 20));

        jTextField6.setBackground(new java.awt.Color(255, 255, 255));
        jTextField6.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField6.setForeground(new java.awt.Color(0, 0, 0));
        jTextField6.setBorder(null);
        jPanel1.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, 770, 40));

        jLabel16.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel16.setAlignmentY(0.0F);
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 780, 20));

        jLabel17.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("PASSWORD");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 780, 20));

        jLabel18.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel18.setAlignmentY(0.0F);
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 570, 780, 20));

        jLabel19.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("RE-ENTER PASSWORD");
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, 780, 20));

        jLabel20.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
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

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/logo2.png"))); // NOI18N
        jPanel1.add(pictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 230, 60));

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/Dynamic-Area.png"))); // NOI18N
        jPanel1.add(pictureBox3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 810, 680));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 805, Short.MAX_VALUE)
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
    private model.CustomeComponanets.PictureBox pictureBox2;
    private model.CustomeComponanets.PictureBox pictureBox3;
    // End of variables declaration//GEN-END:variables
}
