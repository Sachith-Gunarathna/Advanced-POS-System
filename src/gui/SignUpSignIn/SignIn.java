package gui.SignUpSignIn;

import com.formdev.flatlaf.FlatDarkLaf;
import gui.Invoice.Invoice;
import hibernate.Admin;
import hibernate.HibernateUtil;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class SignIn extends javax.swing.JFrame {

    public SignIn() {
        initComponents();
        Notifications.getInstance().setJFrame(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPasswordField1 = new javax.swing.JPasswordField();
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

        jLabel1.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel1.setAlignmentY(0.0F);
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 780, 20));

        jLabel2.setFont(new java.awt.Font("Garamond", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("SIGN IN");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 810, 50));

        jLabel3.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("WELCOME TO COMPANY NAME");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 810, 50));

        jTextField1.setBackground(new java.awt.Color(255, 255, 255));
        jTextField1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(0, 0, 0));
        jTextField1.setBorder(null);
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 770, 40));

        jLabel4.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("PASSWORD");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 780, 40));

        jLabel5.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel5.setAlignmentY(0.0F);
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 780, 20));

        jLabel6.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("USERNAME");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 780, 40));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Franklin Gothic Demi", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("LOGIN");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 360, 160, 40));

        jPasswordField1.setBackground(new java.awt.Color(255, 255, 255));
        jPasswordField1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jPasswordField1.setForeground(new java.awt.Color(0, 0, 0));
        jPasswordField1.setBorder(null);
        jPanel1.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 292, 780, 40));

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 50, 50));

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-96.png"))); // NOI18N
        jPanel1.add(pictureBox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 90));

        pictureBox5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, 30, 30));

        pictureBox6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 410, 20, 20));

        pictureBox7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox7, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 400, 30, 30));

        pictureBox8.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 380, 50, 50));

        pictureBox9.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox9, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 410, 20, 20));

        pictureBox10.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, 40, 40));

        pictureBox11.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox11, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 400, 30, 30));

        pictureBox12.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox12, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 410, 20, 20));

        pictureBox13.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox13, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 400, 30, 30));

        pictureBox14.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox14, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 380, 50, 50));

        pictureBox15.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox15, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 410, 20, 20));

        pictureBox16.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        jPanel1.add(pictureBox16, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 390, 40, 40));

        pictureBox17.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox17, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 380, 40, 60));

        pictureBox18.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox18, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 340, 60, 100));

        pictureBox19.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox19, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 340, 60, 100));

        pictureBox20.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-grass-100.png"))); // NOI18N
        pictureBox20.add(pictureBox3);
        pictureBox3.setBounds(10, 30, 50, 50);

        jPanel1.add(pictureBox20, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 350, 60, 90));

        pictureBox21.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 60, 90));

        pictureBox22.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-flower-100 (1).png"))); // NOI18N
        jPanel1.add(pictureBox22, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 380, 40, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 434, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        setSize(new java.awt.Dimension(812, 434));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pictureBox1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pictureBox1MouseClicked
        System.exit(0);
    }//GEN-LAST:event_pictureBox1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

//        String username = jTextField1.getText();
//        char[] passwordArray  = jPasswordField1.getPassword();
//        
//        if (username.isEmpty()) {
//            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter username!");
//        }else if(passwordArray.length == 0){
//            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter password!");
//        }else{
        Session session = HibernateUtil.getSessionFactory().openSession();
        Criteria criteria = session.createCriteria(Admin.class);

//            String password = new String(passwordArray);
        Criterion ctr1 = Restrictions.eq("username", "Sachith");
        Criterion ctr2 = Restrictions.eq("password", "123");

        criteria.add(ctr1);
        criteria.add(ctr2);

        if (!criteria.list().isEmpty()) {

            Admin admin = (Admin) criteria.list().get(0);
           

            this.dispose();
            new Invoice(admin).setVisible(true);


//            }else{
//            
//                Notifications.getInstance().show(Notifications.Type.WARNING, "Invalid username or password !");
//                
//            }
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        FlatDarkLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SignIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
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
