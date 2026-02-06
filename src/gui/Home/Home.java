package gui.Home;

import gui.CustomersSuppliers.CustomersSuppliers;
import gui.Documents.Documents;
import gui.Invoice.Invoice;
import gui.Products.Products;
import gui.Promotion.Promotion;
import gui.Reports.Reports;
import gui.Settings.Settings;
import gui.Stock.Stock;
import hibernate.Admin;
import java.awt.Color;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

public class Home extends javax.swing.JFrame {

    public int getDOCUMRNT_TYPE_ID() {
        return DOCUMRNT_TYPE_ID;
        
    }

    public void setDOCUMRNT_TYPE_ID(int DOCUMRNT_TYPE_ID) {
        this.DOCUMRNT_TYPE_ID = DOCUMRNT_TYPE_ID;
    }

    private static Admin PUBLIC_USERNAME;
    private int DOCUMRNT_TYPE_ID;

    public Home(Admin username) {
        PUBLIC_USERNAME = username;

        initComponents();
        loadComponanets();

    }

    private void loadComponanets() {

        LocalTime currentTime = LocalTime.now();

        int hour = currentTime.getHour();

        if (hour >= 5 && hour < 12) {
            jLabel13.setText("Good Morning 🌄");
        } else if (hour >= 12 && hour < 17) {
            jLabel13.setText("Good Afternoon 🕑");
        } else if (hour >= 17 && hour < 21) {
            jLabel13.setText("Good Evening 🌆");
        } else {
            jLabel13.setText("Good Night 💤 💤");
        }

        clock();

        dhb2.setVisible(true);
        dhb1.setVisible(false);
        doc2.setVisible(false);
        PM2.setVisible(false);
        PL2.setVisible(false);
        STM2.setVisible(false);
        RP2.setVisible(false);
        CM2.setVisible(false);
        PRO2.setVisible(false);
        US2.setVisible(false);
        SE2.setVisible(false);

        jLabel12.setText(PUBLIC_USERNAME.getFullname().toUpperCase());

        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Dashboard()).setVisible(true);

    }

    public void openDocument(int documentTypeId) {
        this.DOCUMRNT_TYPE_ID = documentTypeId;

        docText.setForeground(new Color(72, 143, 254));
        doc2.setVisible(true);
        doc1.setVisible(false);
        DOCUMENT.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        jLabel10.setText("DOCUMENT");
        jDesktopPane1.removeAll();

        Documents doc = new Documents(1);
        jDesktopPane1.add(doc);
        doc.setVisible(true);

        try {
            doc.setMaximum(true);
        } catch (Exception e) {
            doc.setSize(jDesktopPane1.getWidth() - 20, jDesktopPane1.getHeight() - 20);
            doc.setLocation(10, 10);
        }
    }

    public void clock() {
        Thread clock = new Thread() {
            public void run() {
                try {
                    while (true) {
                        Calendar cal = new GregorianCalendar();
                        int day = cal.get(Calendar.DAY_OF_MONTH);
                        int month = cal.get(Calendar.MONTH) + 1;
                        int year = cal.get(Calendar.YEAR);

                        DateFormat date = new SimpleDateFormat("hh : mm : ss aa");
                        String time = date.format(new Date()).toString();

                        TimeLable.setText(time);
                        DateLable.setText(year + "-" + month + "-" + day);

                        sleep(1000);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(rootPane, e);
                }
            }
        };
        clock.start();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        pictureBox2 = new model.CustomeComponanets.PictureBox();
        DASHBOARD = new javax.swing.JPanel();
        dhbText = new javax.swing.JLabel();
        dhb1 = new model.CustomeComponanets.PictureBox();
        dhb2 = new model.CustomeComponanets.PictureBox();
        DOCUMENT = new javax.swing.JPanel();
        docText = new javax.swing.JLabel();
        doc1 = new model.CustomeComponanets.PictureBox();
        doc2 = new model.CustomeComponanets.PictureBox();
        PRODUCT = new javax.swing.JPanel();
        pmText = new javax.swing.JLabel();
        PM1 = new model.CustomeComponanets.PictureBox();
        PM2 = new model.CustomeComponanets.PictureBox();
        PRICE_LIST = new javax.swing.JPanel();
        PL1 = new model.CustomeComponanets.PictureBox();
        PL2 = new model.CustomeComponanets.PictureBox();
        plText = new javax.swing.JLabel();
        STOCK = new javax.swing.JPanel();
        STM1 = new model.CustomeComponanets.PictureBox();
        STM2 = new model.CustomeComponanets.PictureBox();
        stmText = new javax.swing.JLabel();
        REPORTS = new javax.swing.JPanel();
        rpText = new javax.swing.JLabel();
        RP1 = new model.CustomeComponanets.PictureBox();
        RP2 = new model.CustomeComponanets.PictureBox();
        CUSTOMER_SUPPLIERS = new javax.swing.JPanel();
        cmText = new javax.swing.JLabel();
        CM1 = new model.CustomeComponanets.PictureBox();
        CM2 = new model.CustomeComponanets.PictureBox();
        PROMOTION = new javax.swing.JPanel();
        proText = new javax.swing.JLabel();
        PRO1 = new model.CustomeComponanets.PictureBox();
        PRO2 = new model.CustomeComponanets.PictureBox();
        USER_SECURITY = new javax.swing.JPanel();
        usText = new javax.swing.JLabel();
        US1 = new model.CustomeComponanets.PictureBox();
        US2 = new model.CustomeComponanets.PictureBox();
        SETTINGS = new javax.swing.JPanel();
        seText = new javax.swing.JLabel();
        SE1 = new model.CustomeComponanets.PictureBox();
        SE2 = new model.CustomeComponanets.PictureBox();
        jPanel3 = new javax.swing.JPanel();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        panelRound1 = new model.CustomeComponanets.PanelRound();
        pictureBox4 = new model.CustomeComponanets.PictureBox();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        pictureBox5 = new model.CustomeComponanets.PictureBox();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        pictureBox6 = new model.CustomeComponanets.PictureBox();
        jLabel13 = new javax.swing.JLabel();
        TimeLable = new javax.swing.JLabel();
        DateLable = new javax.swing.JLabel();
        pictureBox7 = new model.CustomeComponanets.PictureBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setBackground(new java.awt.Color(0, 0, 0));
        jLabel8.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("COMPANY NAME");
        jLabel8.setToolTipText("LogOut");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 210, 20));

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-system-100.png"))); // NOI18N
        jPanel2.add(pictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 70, 70));

        DASHBOARD.setBackground(new java.awt.Color(51, 51, 51));
        DASHBOARD.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 0, 2, 0, new java.awt.Color(72, 143, 254)));
        DASHBOARD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DASHBOARDMouseClicked(evt);
            }
        });
        DASHBOARD.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dhbText.setBackground(new java.awt.Color(0, 0, 0));
        dhbText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        dhbText.setForeground(new java.awt.Color(72, 143, 254));
        dhbText.setText("DASHBOARD");
        dhbText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DASHBOARD.add(dhbText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        dhb1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dhb1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-dashboard-45.png"))); // NOI18N
        DASHBOARD.add(dhb1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        dhb2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dhb2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-dashboard-gauge-45.png"))); // NOI18N
        DASHBOARD.add(dhb2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(DASHBOARD, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 220, 60));

        DOCUMENT.setBackground(new java.awt.Color(51, 51, 51));
        DOCUMENT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DOCUMENTMouseClicked(evt);
            }
        });
        DOCUMENT.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        docText.setBackground(new java.awt.Color(0, 0, 0));
        docText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        docText.setForeground(new java.awt.Color(255, 255, 255));
        docText.setText("DOCUMENTS");
        docText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DOCUMENT.add(docText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        doc1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        doc1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-45 (2).png"))); // NOI18N
        DOCUMENT.add(doc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        doc2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        doc2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-45 (1).png"))); // NOI18N
        DOCUMENT.add(doc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(DOCUMENT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 220, 60));

        PRODUCT.setBackground(new java.awt.Color(51, 51, 51));
        PRODUCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PRODUCTMouseClicked(evt);
            }
        });
        PRODUCT.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pmText.setBackground(new java.awt.Color(0, 0, 0));
        pmText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        pmText.setForeground(new java.awt.Color(255, 255, 255));
        pmText.setText("PRODUCTS");
        pmText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PRODUCT.add(pmText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        PM1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PM1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-product-45 (1).png"))); // NOI18N
        PRODUCT.add(PM1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        PM2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PM2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-product-45.png"))); // NOI18N
        PRODUCT.add(PM2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(PRODUCT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 220, 60));

        PRICE_LIST.setBackground(new java.awt.Color(51, 51, 51));
        PRICE_LIST.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PRICE_LISTMouseClicked(evt);
            }
        });
        PRICE_LIST.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PL1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PL1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-parcel-cost-45.png"))); // NOI18N
        PRICE_LIST.add(PL1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        PL2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PL2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-parcel-cost-45 (1).png"))); // NOI18N
        PRICE_LIST.add(PL2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        plText.setBackground(new java.awt.Color(0, 0, 0));
        plText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        plText.setForeground(new java.awt.Color(255, 255, 255));
        plText.setText("PRICE LISTS");
        plText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PRICE_LIST.add(plText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        jPanel2.add(PRICE_LIST, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 220, 60));

        STOCK.setBackground(new java.awt.Color(51, 51, 51));
        STOCK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                STOCKMouseClicked(evt);
            }
        });
        STOCK.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        STM1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        STM1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-investment-48.png"))); // NOI18N
        STOCK.add(STM1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        STM2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        STM2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-stock-45.png"))); // NOI18N
        STOCK.add(STM2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        stmText.setBackground(new java.awt.Color(0, 0, 0));
        stmText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        stmText.setForeground(new java.awt.Color(255, 255, 255));
        stmText.setText("STOCK");
        stmText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        STOCK.add(stmText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        jPanel2.add(STOCK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, 220, 60));

        REPORTS.setBackground(new java.awt.Color(51, 51, 51));
        REPORTS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                REPORTSMouseClicked(evt);
            }
        });
        REPORTS.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rpText.setBackground(new java.awt.Color(0, 0, 0));
        rpText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        rpText.setForeground(new java.awt.Color(255, 255, 255));
        rpText.setText("REPORTS");
        rpText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        REPORTS.add(rpText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        RP1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RP1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-statistics-report-48.png"))); // NOI18N
        REPORTS.add(RP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        RP2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RP2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-report-45.png"))); // NOI18N
        REPORTS.add(RP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(REPORTS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 220, 60));

        CUSTOMER_SUPPLIERS.setBackground(new java.awt.Color(51, 51, 51));
        CUSTOMER_SUPPLIERS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CUSTOMER_SUPPLIERSMouseClicked(evt);
            }
        });
        CUSTOMER_SUPPLIERS.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cmText.setBackground(new java.awt.Color(0, 0, 0));
        cmText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        cmText.setForeground(new java.awt.Color(255, 255, 255));
        cmText.setText("<html><p>CUSTOMER </br>& SUPPLIERS</p></html>");
        cmText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CUSTOMER_SUPPLIERS.add(cmText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        CM1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CM1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-customer-48.png"))); // NOI18N
        CUSTOMER_SUPPLIERS.add(CM1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        CM2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CM2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-user-45.png"))); // NOI18N
        CUSTOMER_SUPPLIERS.add(CM2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(CUSTOMER_SUPPLIERS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 580, 220, 60));

        PROMOTION.setBackground(new java.awt.Color(51, 51, 51));
        PROMOTION.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PROMOTIONMouseClicked(evt);
            }
        });
        PROMOTION.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        proText.setBackground(new java.awt.Color(0, 0, 0));
        proText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        proText.setForeground(new java.awt.Color(255, 255, 255));
        proText.setText("PROMOTIONS");
        proText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PROMOTION.add(proText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        PRO1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PRO1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-love-45.png"))); // NOI18N
        PROMOTION.add(PRO1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        PRO2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PRO2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-love-45 (1).png"))); // NOI18N
        PROMOTION.add(PRO2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(PROMOTION, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 650, 220, -1));

        USER_SECURITY.setBackground(new java.awt.Color(51, 51, 51));
        USER_SECURITY.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                USER_SECURITYMouseClicked(evt);
            }
        });
        USER_SECURITY.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        usText.setBackground(new java.awt.Color(0, 0, 0));
        usText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        usText.setForeground(new java.awt.Color(255, 255, 255));
        usText.setText("<html><p>USER </br>& SECURITY</p></html>");
        usText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        USER_SECURITY.add(usText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        US1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        US1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-key-45.png"))); // NOI18N
        USER_SECURITY.add(US1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        US2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        US2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-key-45 (1).png"))); // NOI18N
        USER_SECURITY.add(US2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(USER_SECURITY, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 720, 220, 60));

        SETTINGS.setBackground(new java.awt.Color(51, 51, 51));
        SETTINGS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SETTINGSMouseClicked(evt);
            }
        });
        SETTINGS.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        seText.setBackground(new java.awt.Color(0, 0, 0));
        seText.setFont(new java.awt.Font("Lucida Fax", 1, 18)); // NOI18N
        seText.setForeground(new java.awt.Color(255, 255, 255));
        seText.setText("SETTINGS");
        seText.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SETTINGS.add(seText, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 150, 60));

        SE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SE1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-settings-48.png"))); // NOI18N
        SETTINGS.add(SE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        SE2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SE2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-settings-45.png"))); // NOI18N
        SETTINGS.add(SE2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        jPanel2.add(SETTINGS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 790, 220, 60));

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1341, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 768, Short.MAX_VALUE)
        );

        pictureBox1.setToolTipText("Close");
        pictureBox1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-power-button-100.png"))); // NOI18N
        pictureBox1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pictureBox1MouseClicked(evt);
            }
        });

        panelRound1.setBackground(new java.awt.Color(255, 255, 255));
        panelRound1.setPreferredSize(new java.awt.Dimension(1260, 50));
        panelRound1.setRoundBottomLeft(50);
        panelRound1.setRoundBottomRight(50);
        panelRound1.setRoundTopLeft(50);
        panelRound1.setRoundTopRight(50);

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-home-24.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Lucida Fax", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("HOME  ->");

        jLabel10.setFont(new java.awt.Font("Lucida Fax", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("DASHBOARD");

        pictureBox5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-user-32.png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("Lucida Fax", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("WELCOME BACK");

        jLabel12.setFont(new java.awt.Font("Lucida Fax", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("SACHITH GUNRATHNA");

        pictureBox6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-clock-24.png"))); // NOI18N

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("GOOD MORNING !");

        TimeLable.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 1, 14)); // NOI18N
        TimeLable.setForeground(new java.awt.Color(0, 0, 0));
        TimeLable.setText("4:34 AM");

        DateLable.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 1, 14)); // NOI18N
        DateLable.setForeground(new java.awt.Color(0, 0, 0));
        DateLable.setText("4:34 AM");

        pictureBox7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-date-24.png"))); // NOI18N

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(pictureBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(pictureBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(pictureBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRound1Layout.createSequentialGroup()
                        .addComponent(TimeLable, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pictureBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(DateLable, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(41, 41, 41))
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRound1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(pictureBox4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelRound1Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pictureBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(TimeLable)
                                        .addComponent(DateLable))))
                            .addComponent(pictureBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(panelRound1Layout.createSequentialGroup()
                                    .addGap(11, 11, 11)
                                    .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel11)
                                        .addComponent(jLabel12))
                                    .addGap(12, 12, 12))
                                .addComponent(pictureBox5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jDesktopPane1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(jDesktopPane1)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 856, Short.MAX_VALUE))
                .addContainerGap())
        );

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

        setSize(new java.awt.Dimension(1591, 868));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pictureBox1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pictureBox1MouseClicked

        this.dispose();
        new Invoice(PUBLIC_USERNAME).setVisible(true);

    }//GEN-LAST:event_pictureBox1MouseClicked

    private void DASHBOARDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DASHBOARDMouseClicked

        dhbText.setForeground(new Color(72, 143, 254));
        dhb2.setVisible(true);
        dhb1.setVisible(false);
        DASHBOARD.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("DASHBOARD");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Dashboard()).setVisible(true);

    }//GEN-LAST:event_DASHBOARDMouseClicked

    private void DOCUMENTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DOCUMENTMouseClicked

        docText.setForeground(new Color(72, 143, 254));
        doc2.setVisible(true);
        doc1.setVisible(false);
        DOCUMENT.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("DOCUMENT");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Documents(0)).setVisible(true);
    }//GEN-LAST:event_DOCUMENTMouseClicked

    private void PRODUCTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PRODUCTMouseClicked

        pmText.setForeground(new Color(72, 143, 254));
        PM2.setVisible(true);
        PM1.setVisible(false);
        PRODUCT.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("PRODUCT");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Products()).setVisible(true);

    }//GEN-LAST:event_PRODUCTMouseClicked

    private void PRICE_LISTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PRICE_LISTMouseClicked

        plText.setForeground(new Color(72, 143, 254));
        PL2.setVisible(true);
        PL1.setVisible(false);
        PRICE_LIST.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("PRICE LIST");
        jDesktopPane1.removeAll();
//        jDesktopPane1.add(new Products()).setVisible(true);

    }//GEN-LAST:event_PRICE_LISTMouseClicked

    private void STOCKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_STOCKMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(new Color(72, 143, 254));
        STM2.setVisible(true);
        STM1.setVisible(false);
        STOCK.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("STOCK");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Stock()).setVisible(true);

    }//GEN-LAST:event_STOCKMouseClicked

    private void REPORTSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_REPORTSMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(new Color(72, 143, 254));
        RP2.setVisible(true);
        RP1.setVisible(false);
        REPORTS.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("REPORT");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Reports()).setVisible(true);

    }//GEN-LAST:event_REPORTSMouseClicked

    private void CUSTOMER_SUPPLIERSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CUSTOMER_SUPPLIERSMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(new Color(72, 143, 254));
        CM2.setVisible(true);
        CM1.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("CUSTOMER & SUPPLIERS");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new CustomersSuppliers()).setVisible(true);

    }//GEN-LAST:event_CUSTOMER_SUPPLIERSMouseClicked

    private void PROMOTIONMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PROMOTIONMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(new Color(72, 143, 254));
        PRO2.setVisible(true);
        PRO1.setVisible(false);
        PROMOTION.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("PROMOSTIONS");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Promotion()).setVisible(true);

    }//GEN-LAST:event_PROMOTIONMouseClicked

    private void USER_SECURITYMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_USER_SECURITYMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(new Color(72, 143, 254));
        US2.setVisible(true);
        US1.setVisible(false);
        USER_SECURITY.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        seText.setForeground(Color.WHITE);
        SE1.setVisible(true);
        SE2.setVisible(false);
        SETTINGS.setBorder(null);

        jLabel10.setText("USER & SECURITY");
        jDesktopPane1.removeAll();
//        jDesktopPane1.add(new CustomersSuppliers()).setVisible(true);

    }//GEN-LAST:event_USER_SECURITYMouseClicked

    private void SETTINGSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SETTINGSMouseClicked

        dhbText.setForeground(Color.WHITE);
        dhb1.setVisible(true);
        dhb2.setVisible(false);
        DASHBOARD.setBorder(null);

        docText.setForeground(Color.WHITE);
        doc1.setVisible(true);
        doc2.setVisible(false);
        DOCUMENT.setBorder(null);

        pmText.setForeground(Color.WHITE);
        PM1.setVisible(true);
        PM2.setVisible(false);
        PRODUCT.setBorder(null);

        plText.setForeground(Color.WHITE);
        PL1.setVisible(true);
        PL2.setVisible(false);
        PRICE_LIST.setBorder(null);

        stmText.setForeground(Color.WHITE);
        STM1.setVisible(true);
        STM2.setVisible(false);
        STOCK.setBorder(null);

        rpText.setForeground(Color.WHITE);
        RP1.setVisible(true);
        RP2.setVisible(false);
        REPORTS.setBorder(null);

        cmText.setForeground(Color.WHITE);
        CM1.setVisible(true);
        CM2.setVisible(false);
        CUSTOMER_SUPPLIERS.setBorder(null);

        proText.setForeground(Color.WHITE);
        PRO1.setVisible(true);
        PRO2.setVisible(false);
        PROMOTION.setBorder(null);

        usText.setForeground(Color.WHITE);
        US1.setVisible(true);
        US2.setVisible(false);
        USER_SECURITY.setBorder(null);

        seText.setForeground(new Color(72, 143, 254));
        SE2.setVisible(true);
        SE1.setVisible(false);
        SETTINGS.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, new Color(72, 143, 254)));

        jLabel10.setText("SETTINGS");
        jDesktopPane1.removeAll();
        jDesktopPane1.add(new Settings()).setVisible(true);

    }//GEN-LAST:event_SETTINGSMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private model.CustomeComponanets.PictureBox CM1;
    private model.CustomeComponanets.PictureBox CM2;
    private javax.swing.JPanel CUSTOMER_SUPPLIERS;
    private javax.swing.JPanel DASHBOARD;
    private javax.swing.JPanel DOCUMENT;
    private javax.swing.JLabel DateLable;
    private model.CustomeComponanets.PictureBox PL1;
    private model.CustomeComponanets.PictureBox PL2;
    private model.CustomeComponanets.PictureBox PM1;
    private model.CustomeComponanets.PictureBox PM2;
    private javax.swing.JPanel PRICE_LIST;
    private model.CustomeComponanets.PictureBox PRO1;
    private model.CustomeComponanets.PictureBox PRO2;
    private javax.swing.JPanel PRODUCT;
    private javax.swing.JPanel PROMOTION;
    private javax.swing.JPanel REPORTS;
    private model.CustomeComponanets.PictureBox RP1;
    private model.CustomeComponanets.PictureBox RP2;
    private model.CustomeComponanets.PictureBox SE1;
    private model.CustomeComponanets.PictureBox SE2;
    private javax.swing.JPanel SETTINGS;
    private model.CustomeComponanets.PictureBox STM1;
    private model.CustomeComponanets.PictureBox STM2;
    private javax.swing.JPanel STOCK;
    private javax.swing.JLabel TimeLable;
    private model.CustomeComponanets.PictureBox US1;
    private model.CustomeComponanets.PictureBox US2;
    private javax.swing.JPanel USER_SECURITY;
    private javax.swing.JLabel cmText;
    private model.CustomeComponanets.PictureBox dhb1;
    private model.CustomeComponanets.PictureBox dhb2;
    private javax.swing.JLabel dhbText;
    private model.CustomeComponanets.PictureBox doc1;
    private model.CustomeComponanets.PictureBox doc2;
    private javax.swing.JLabel docText;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private model.CustomeComponanets.PanelRound panelRound1;
    private model.CustomeComponanets.PictureBox pictureBox1;
    private model.CustomeComponanets.PictureBox pictureBox2;
    private model.CustomeComponanets.PictureBox pictureBox4;
    private model.CustomeComponanets.PictureBox pictureBox5;
    private model.CustomeComponanets.PictureBox pictureBox6;
    private model.CustomeComponanets.PictureBox pictureBox7;
    private javax.swing.JLabel plText;
    private javax.swing.JLabel pmText;
    private javax.swing.JLabel proText;
    private javax.swing.JLabel rpText;
    private javax.swing.JLabel seText;
    private javax.swing.JLabel stmText;
    private javax.swing.JLabel usText;
    // End of variables declaration//GEN-END:variables

}
