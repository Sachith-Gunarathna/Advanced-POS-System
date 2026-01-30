package gui.Settings;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import hibernate.Address;
import hibernate.BrAndQrTypes;
import hibernate.CompanyData;
import hibernate.HibernateUtil;
import hibernate.SystemLanguage;
import hibernate.Tax;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.CustomeComponanets.TableImageRender;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class Settings extends javax.swing.JInternalFrame {

    Session session;
    private JFileChooser fileChooser;

    private Map<String, Integer> QrAndBr = new HashMap<>();
    private int language;

    private static File FileDirectory;
    private static final String UPLOAD_DIR = "src//resources/CompanyLogo/CompanyLogo/";

    private Integer companyId;

    private String taxCode;

    private TableImageRender imageRender;

    public Settings() {
        initComponents();

        session = HibernateUtil.getSessionFactory().openSession();

        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();
        ui.setNorthPane(null);

        TableImageRender IR = new TableImageRender();
        imageRender = IR;

        fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif", "bmp"));

        beautifulRadioButton1.setBlueTheme();
        beautifulRadioButton2.setBlueTheme();

        if (beautifulRadioButton1.isSelected()) {
            language = 1;
        } else if (beautifulRadioButton2.isSelected()) {
            language = 2;
        }

        ResetComponants();

        loadTaxes();
    }

    public void ResetComponants() {
        Save2.setVisible(false);
        Save4.setVisible(false);
        Refresh4.setVisible(false);
        Add2.setVisible(false);
        Edit2.setVisible(false);
        Delete2.setVisible(false);

        loadCompanyData();
        loadQrBarName();

    }

    private void loadCompanyData() {

        Criteria criteria = session.createCriteria(CompanyData.class);
        CompanyData companyData = (CompanyData) criteria.uniqueResult();

        if (companyData != null) {

            AddressLine1.setText(companyData.getAddress_id().getLine_1());
            AddressLine2.setText(companyData.getAddress_id().getLine_2());
            PostalCode.setText(companyData.getAddress_id().getPostal_code());
            City.setText(companyData.getAddress_id().getCity());
            StateOrProvince.setText(companyData.getAddress_id().getState_province());

            CompanyName.setText(companyData.getName());
            CompanyTaxNumber.setText(companyData.getTax_number());
            CompanyBuildingNumber.setText(companyData.getBuilding_number());
            MobileNumber1.setText(companyData.getMobile_number_1());
            MobileNumber2.setText(companyData.getMobile_number_2());
            EmailAddress.setText(companyData.getEmail());
            About.setText(companyData.getAbout());

            File file = new File(companyData.getLogo());
            displayImage(file);

        }

    }

    private void displayImage(File imageFile) {

        try {

            ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
            Image scaleImage = icon.getImage().getScaledInstance(
                    jLabel5.getWidth(),
                    jLabel5.getHeight(),
                    Image.SCALE_SMOOTH
            );

            jLabel5.setIcon(new ImageIcon(scaleImage));

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void loadQrBarName() {

        Criteria criteria = session.createCriteria(BrAndQrTypes.class);
        List<BrAndQrTypes> brAndQrList = criteria.list();

        Vector<String> QrBrNames = new Vector<>();
        QrBrNames.add("SELECT BR OR QR TYPE");

        if (brAndQrList != null || !brAndQrList.isEmpty()) {
            for (BrAndQrTypes BrQr : brAndQrList) {
                String brQrName = BrQr.getName();
                QrBrNames.add(brQrName);
                QrAndBr.put(brQrName, BrQr.getId());
            }
        } else {
            Notifications.getInstance().show(Notifications.Type.INFO, "No br or qr type available");
            return;
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(QrBrNames);
        comboBoxSuggestion1.setModel(model);

    }

    private void generateBarcode() {

        String text = jLabel1.getText();

        try {
            if (comboBoxSuggestion1.getSelectedItem().toString().equals("SELECT BR OR QR TYPE")) {
                jLabel2.setText("NOT BR OR QR TYPE SELECTED");
            } else {

                BarcodeFormat formate = BarcodeFormat.valueOf(
                        comboBoxSuggestion1.getSelectedItem().toString()
                );

                BitMatrix bitMatrix = new MultiFormatWriter().encode(text, formate, 314, 174);

                BufferedImage image = new BufferedImage(314, 174, BufferedImage.TYPE_INT_RGB);

                for (int x = 0; x < 314; x++) {
                    for (int y = 0; y < 174; y++) {
                        image.setRGB(x, y, bitMatrix.get(x, y)
                                ? Color.BLACK.getRGB() : Color.WHITE.getRGB());
                    }
                }

                jLabel2.setIcon(new ImageIcon(image));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private void loadTaxes() {

        Criteria criteria = session.createCriteria(Tax.class);
        List<Tax> taxList = criteria.list();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        for (Tax tax : taxList) {
            Vector v = new Vector();

            v.add(tax.getName());
            v.add(tax.getRate());
            v.add(tax.getCode());

            if (tax.getFixed().toString().equals("YES")) {
                v.add(imageRender.addImage(getClass().getResource("/resources/Images/icons8-correct-25.png")));
            } else {
                v.add(imageRender.addImage(getClass().getResource("/resources/Images/icons8-wrong-25.png")));
            }

            if (tax.getActiveId().getId() == 1) {
                v.add(imageRender.addImage(getClass().getResource("/resources/Images/icons8-correct-25.png")));
            } else {
                v.add(imageRender.addImage(getClass().getResource("/resources/Images/icons8-wrong-25.png")));
            }

            model.addRow(v);

        }

        DefaultTableCellRenderer centerRender = new DefaultTableCellRenderer();
        centerRender.setHorizontalAlignment(JLabel.CENTER);

        DefaultTableCellRenderer leftRender = new DefaultTableCellRenderer();
        leftRender.setHorizontalAlignment(JLabel.LEFT);

        jTable1.getColumnModel().getColumn(0).setCellRenderer(centerRender);
        jTable1.getColumnModel().getColumn(1).setCellRenderer(centerRender);
        jTable1.getColumnModel().getColumn(2).setCellRenderer(centerRender);
        jTable1.getColumnModel().getColumn(3).setCellRenderer(new TableImageRender());
        jTable1.getColumnModel().getColumn(4).setCellRenderer(new TableImageRender());

        jTable1.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupMenu1 = new java.awt.PopupMenu();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        CompanyName = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        CompanyTaxNumber = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        CompanyBuildingNumber = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        AddressLine1 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        PostalCode = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        City = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        StateOrProvince = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        MobileNumber1 = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        EmailAddress = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        MobileNumber2 = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        Save = new javax.swing.JLabel();
        Save2 = new model.CustomeComponanets.PictureBox();
        Save1 = new model.CustomeComponanets.PictureBox();
        jLabel27 = new javax.swing.JLabel();
        AddressLine2 = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        About = new javax.swing.JTextArea();
        jLabel40 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        Refresh3 = new model.CustomeComponanets.PictureBox();
        Refresh4 = new model.CustomeComponanets.PictureBox();
        jLabel28 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        Add1 = new model.CustomeComponanets.PictureBox();
        Add2 = new model.CustomeComponanets.PictureBox();
        jLabel29 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        Edit1 = new model.CustomeComponanets.PictureBox();
        Edit2 = new model.CustomeComponanets.PictureBox();
        jLabel30 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        Delete1 = new model.CustomeComponanets.PictureBox();
        Delete2 = new model.CustomeComponanets.PictureBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        panelRound1 = new model.CustomeComponanets.PanelRound();
        panelRound2 = new model.CustomeComponanets.PanelRound();
        jLabel34 = new javax.swing.JLabel();
        pictureBox3 = new model.CustomeComponanets.PictureBox();
        jLabel35 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        comboBoxSuggestion1 = new model.CustomeComponanets.ComboBoxSuggestion();
        jPanel16 = new javax.swing.JPanel();
        Save3 = new javax.swing.JLabel();
        Save4 = new model.CustomeComponanets.PictureBox();
        Save5 = new model.CustomeComponanets.PictureBox();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        beautifulRadioButton1 = new model.CustomeComponanets.BeautifulRadioButton();
        beautifulRadioButton2 = new model.CustomeComponanets.BeautifulRadioButton();
        jPanel12 = new javax.swing.JPanel();
        panelRound3 = new model.CustomeComponanets.PanelRound();
        panelRound4 = new model.CustomeComponanets.PanelRound();
        jLabel36 = new javax.swing.JLabel();
        pictureBox4 = new model.CustomeComponanets.PictureBox();
        jLabel37 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        EnglishRecipt = new javax.swing.JPanel();
        pictureBox5 = new model.CustomeComponanets.PictureBox();
        jLabel119 = new javax.swing.JLabel();
        jLabel120 = new javax.swing.JLabel();
        jLabel121 = new javax.swing.JLabel();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel122 = new javax.swing.JLabel();
        jLabel123 = new javax.swing.JLabel();
        jLabel124 = new javax.swing.JLabel();
        jLabel125 = new javax.swing.JLabel();
        jLabel126 = new javax.swing.JLabel();
        jLabel127 = new javax.swing.JLabel();
        jLabel128 = new javax.swing.JLabel();
        jLabel129 = new javax.swing.JLabel();
        jLabel130 = new javax.swing.JLabel();
        jLabel131 = new javax.swing.JLabel();
        jLabel132 = new javax.swing.JLabel();
        jLabel133 = new javax.swing.JLabel();
        jSeparator15 = new javax.swing.JSeparator();
        jSeparator16 = new javax.swing.JSeparator();
        jSeparator17 = new javax.swing.JSeparator();
        jLabel134 = new javax.swing.JLabel();
        jLabel135 = new javax.swing.JLabel();
        jLabel136 = new javax.swing.JLabel();
        jLabel137 = new javax.swing.JLabel();
        jLabel138 = new javax.swing.JLabel();
        jLabel139 = new javax.swing.JLabel();
        jSeparator18 = new javax.swing.JSeparator();
        jLabel140 = new javax.swing.JLabel();
        jLabel141 = new javax.swing.JLabel();
        jLabel142 = new javax.swing.JLabel();
        jSeparator19 = new javax.swing.JSeparator();
        jLabel143 = new javax.swing.JLabel();
        jLabel144 = new javax.swing.JLabel();
        jLabel145 = new javax.swing.JLabel();
        jLabel146 = new javax.swing.JLabel();
        jLabel147 = new javax.swing.JLabel();
        jLabel148 = new javax.swing.JLabel();
        jLabel149 = new javax.swing.JLabel();
        jLabel150 = new javax.swing.JLabel();
        jLabel151 = new javax.swing.JLabel();
        jLabel152 = new javax.swing.JLabel();
        jLabel153 = new javax.swing.JLabel();
        jLabel154 = new javax.swing.JLabel();
        jLabel155 = new javax.swing.JLabel();
        jLabel156 = new javax.swing.JLabel();
        jLabel157 = new javax.swing.JLabel();
        jLabel158 = new javax.swing.JLabel();
        jLabel159 = new javax.swing.JLabel();
        jLabel160 = new javax.swing.JLabel();
        jLabel161 = new javax.swing.JLabel();
        jLabel162 = new javax.swing.JLabel();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        jPanel14 = new javax.swing.JPanel();
        EnglishRecipt1 = new javax.swing.JPanel();
        pictureBox6 = new model.CustomeComponanets.PictureBox();
        jLabel163 = new javax.swing.JLabel();
        jLabel164 = new javax.swing.JLabel();
        jLabel165 = new javax.swing.JLabel();
        jSeparator20 = new javax.swing.JSeparator();
        jLabel166 = new javax.swing.JLabel();
        jLabel167 = new javax.swing.JLabel();
        jLabel168 = new javax.swing.JLabel();
        jLabel169 = new javax.swing.JLabel();
        jLabel170 = new javax.swing.JLabel();
        jLabel171 = new javax.swing.JLabel();
        jLabel172 = new javax.swing.JLabel();
        jLabel173 = new javax.swing.JLabel();
        jLabel174 = new javax.swing.JLabel();
        jLabel175 = new javax.swing.JLabel();
        jLabel176 = new javax.swing.JLabel();
        jLabel177 = new javax.swing.JLabel();
        jSeparator21 = new javax.swing.JSeparator();
        jSeparator22 = new javax.swing.JSeparator();
        jSeparator23 = new javax.swing.JSeparator();
        jLabel178 = new javax.swing.JLabel();
        jLabel179 = new javax.swing.JLabel();
        jLabel180 = new javax.swing.JLabel();
        jLabel181 = new javax.swing.JLabel();
        jLabel182 = new javax.swing.JLabel();
        jLabel183 = new javax.swing.JLabel();
        jSeparator24 = new javax.swing.JSeparator();
        jLabel184 = new javax.swing.JLabel();
        jLabel185 = new javax.swing.JLabel();
        jLabel186 = new javax.swing.JLabel();
        jSeparator25 = new javax.swing.JSeparator();
        jLabel187 = new javax.swing.JLabel();
        jLabel188 = new javax.swing.JLabel();
        jLabel189 = new javax.swing.JLabel();
        jLabel190 = new javax.swing.JLabel();
        jLabel191 = new javax.swing.JLabel();
        jLabel192 = new javax.swing.JLabel();
        jLabel193 = new javax.swing.JLabel();
        jLabel194 = new javax.swing.JLabel();
        jLabel195 = new javax.swing.JLabel();
        jLabel196 = new javax.swing.JLabel();
        jLabel197 = new javax.swing.JLabel();
        jLabel198 = new javax.swing.JLabel();
        jLabel199 = new javax.swing.JLabel();
        jLabel200 = new javax.swing.JLabel();
        jLabel201 = new javax.swing.JLabel();
        jLabel202 = new javax.swing.JLabel();
        jLabel203 = new javax.swing.JLabel();
        jLabel204 = new javax.swing.JLabel();
        jLabel205 = new javax.swing.JLabel();
        jLabel206 = new javax.swing.JLabel();
        pictureBox2 = new model.CustomeComponanets.PictureBox();

        popupMenu1.setLabel("popupMenu1");

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jTabbedPane1.setBackground(new java.awt.Color(0, 0, 0));
        jTabbedPane1.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CompanyName.setBackground(new java.awt.Color(0, 0, 0));
        CompanyName.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        CompanyName.setForeground(new java.awt.Color(255, 255, 255));
        CompanyName.setBorder(null);
        jPanel2.add(CompanyName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 690, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("------------------------------------------------------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 690, 20));

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("LOGO");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 70, 23));

        jLabel20.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("MY COMPANY DATA");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 180, 30));

        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, 1130, 11));

        jLabel16.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("TAX NUMBER");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 220, 250, 23));

        CompanyTaxNumber.setBackground(new java.awt.Color(0, 0, 0));
        CompanyTaxNumber.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        CompanyTaxNumber.setForeground(new java.awt.Color(255, 255, 255));
        CompanyTaxNumber.setBorder(null);
        jPanel2.add(CompanyTaxNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 260, 250, 40));

        jLabel9.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("--------------------------------------------------");
        jLabel9.setAlignmentY(0.0F);
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 290, 260, 20));

        jLabel17.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("BUILDING NUMBER");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 220, 250, 23));

        CompanyBuildingNumber.setBackground(new java.awt.Color(0, 0, 0));
        CompanyBuildingNumber.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        CompanyBuildingNumber.setForeground(new java.awt.Color(255, 255, 255));
        CompanyBuildingNumber.setBorder(null);
        jPanel2.add(CompanyBuildingNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 260, 250, 40));

        jLabel10.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("--------------------------------------------------");
        jLabel10.setAlignmentY(0.0F);
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 290, 260, 20));

        jLabel18.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("ADDRESS LINE 01");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 260, 23));

        AddressLine1.setBackground(new java.awt.Color(0, 0, 0));
        AddressLine1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        AddressLine1.setForeground(new java.awt.Color(255, 255, 255));
        AddressLine1.setBorder(null);
        jPanel2.add(AddressLine1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 260, 40));

        jLabel11.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("--------------------------------------------------");
        jLabel11.setAlignmentY(0.0F);
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 260, 20));

        jLabel12.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("------------------------------------------------");
        jLabel12.setAlignmentY(0.0F);
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 420, 240, 20));

        PostalCode.setBackground(new java.awt.Color(0, 0, 0));
        PostalCode.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        PostalCode.setForeground(new java.awt.Color(255, 255, 255));
        PostalCode.setBorder(null);
        jPanel2.add(PostalCode, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 390, 240, 40));

        jLabel19.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("POSTAL CODE");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 350, 240, 23));

        jLabel21.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("CITY");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 350, 290, 23));

        City.setBackground(new java.awt.Color(0, 0, 0));
        City.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        City.setForeground(new java.awt.Color(255, 255, 255));
        City.setBorder(null);
        jPanel2.add(City, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 390, 290, 40));

        jLabel13.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("----------------------------------------------------------");
        jLabel13.setAlignmentY(0.0F);
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 420, 290, 20));

        jLabel22.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("STATE / PROVINCE");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, 320, 23));

        StateOrProvince.setBackground(new java.awt.Color(0, 0, 0));
        StateOrProvince.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        StateOrProvince.setForeground(new java.awt.Color(255, 255, 255));
        StateOrProvince.setBorder(null);
        jPanel2.add(StateOrProvince, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 520, 320, 40));

        jLabel14.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("----------------------------------------------------------------");
        jLabel14.setAlignmentY(0.0F);
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 550, 320, 20));

        jLabel23.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("MOBILE NUMBER 01");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, 330, 23));

        MobileNumber1.setBackground(new java.awt.Color(0, 0, 0));
        MobileNumber1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        MobileNumber1.setForeground(new java.awt.Color(255, 255, 255));
        MobileNumber1.setBorder(null);
        jPanel2.add(MobileNumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 520, 330, 40));

        jLabel24.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("------------------------------------------------------------------");
        jLabel24.setAlignmentY(0.0F);
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 550, 330, 20));

        jLabel25.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("ABOUT");
        jPanel2.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 600, 520, 23));

        EmailAddress.setBackground(new java.awt.Color(0, 0, 0));
        EmailAddress.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        EmailAddress.setForeground(new java.awt.Color(255, 255, 255));
        EmailAddress.setBorder(null);
        jPanel2.add(EmailAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 640, 520, 40));

        jLabel26.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("------------------------------------------------------------------------------------------------------");
        jLabel26.setAlignmentY(0.0F);
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 670, 520, 20));

        jLabel32.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("MOBILE NUMBER 02");
        jPanel2.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 480, 330, 23));

        MobileNumber2.setBackground(new java.awt.Color(0, 0, 0));
        MobileNumber2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        MobileNumber2.setForeground(new java.awt.Color(255, 255, 255));
        MobileNumber2.setBorder(null);
        jPanel2.add(MobileNumber2, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 520, 330, 40));

        jLabel33.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("------------------------------------------------------------------");
        jLabel33.setAlignmentY(0.0F);
        jPanel2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 550, 330, 20));

        jPanel15.setBackground(new java.awt.Color(0, 0, 0));
        jPanel15.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel15MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel15MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel15MouseExited(evt);
            }
        });
        jPanel15.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Save.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        Save.setForeground(new java.awt.Color(255, 255, 255));
        Save.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Save.setText("SAVE");
        jPanel15.add(Save, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 80, -1));

        Save2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24 (1).png"))); // NOI18N
        jPanel15.add(Save2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 80, 60));

        Save1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jPanel15.add(Save1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 80, 60));

        jPanel2.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, 90));

        jLabel27.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("ADDRESS LINE 02");
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 350, 260, 23));

        AddressLine2.setBackground(new java.awt.Color(0, 0, 0));
        AddressLine2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        AddressLine2.setForeground(new java.awt.Color(255, 255, 255));
        AddressLine2.setBorder(null);
        jPanel2.add(AddressLine2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 390, 260, 40));

        jLabel38.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setText("--------------------------------------------------");
        jLabel38.setAlignmentY(0.0F);
        jPanel2.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 420, 260, 20));

        jLabel39.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("EMAIL ADDRESS");
        jPanel2.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 600, 520, 23));

        About.setBackground(new java.awt.Color(0, 0, 0));
        About.setColumns(20);
        About.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        About.setForeground(new java.awt.Color(255, 255, 255));
        About.setRows(5);
        jScrollPane2.setViewportView(About);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 630, 760, 90));

        jLabel40.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("NAME");
        jPanel2.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 320, 23));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("UPLOAD");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 210, 30));

        jLabel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 140, 180, 100));

        jTabbedPane1.addTab("COMPANY DATA", jPanel2);

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));

        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel8.setEnabled(false);
        jPanel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel8jPanel4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel8jPanel4MouseExited(evt);
            }
        });

        Refresh3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-refresh-100.png"))); // NOI18N
        Refresh3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Refresh3Refresh1MouseEntered(evt);
            }
        });

        Refresh4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Refresh4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-refresh-100 (1).png"))); // NOI18N

        jLabel28.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("REFRESH");
        jLabel28.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Refresh4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Refresh3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel28))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Refresh4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Refresh3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jLabel28)
                .addContainerGap())
        );

        jPanel6.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 80, 80));

        jPanel7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel7.setEnabled(false);
        jPanel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel7MouseClicked(evt);
            }
        });

        Add1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Add1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-plus-100.png"))); // NOI18N

        Add2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Add2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-plus-100 (1).png"))); // NOI18N

        jLabel29.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("ADD");
        jLabel29.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addGap(38, 41, Short.MAX_VALUE)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Add2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Add1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 36, Short.MAX_VALUE))
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Add2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Add1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addComponent(jLabel29)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel6.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 0, -1, 80));

        jPanel9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel9.setEnabled(false);
        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel9MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel9MouseExited(evt);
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

        jLabel30.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("EDIT");
        jLabel30.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel9Layout.createSequentialGroup()
                    .addGap(0, 38, Short.MAX_VALUE)
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(Edit1, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                        .addComponent(Edit2, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE))
                    .addGap(39, 39, 39))
                .addGroup(jPanel9Layout.createSequentialGroup()
                    .addComponent(jLabel30, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel9Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Edit1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Edit2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addComponent(jLabel30)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel6.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 0, 120, 80));

        jPanel10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel10.setEnabled(false);
        jPanel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel10MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel10MouseExited(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel31.setText("DELETE");
        jLabel31.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Delete1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-delete-100.png"))); // NOI18N

        Delete2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Delete2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-delete-100 (1).png"))); // NOI18N

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel10Layout.createSequentialGroup()
                    .addGap(25, 47, Short.MAX_VALUE)
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Delete2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Delete1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 55, Short.MAX_VALUE))
                .addGroup(jPanel10Layout.createSequentialGroup()
                    .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel10Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Delete2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Delete1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addComponent(jLabel31)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel6.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 0, 140, 80));

        jTable1.setBackground(new java.awt.Color(0, 0, 0));
        jTable1.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NAME", "RATE", "CODE", "FIXED", "ENABLED"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setRowHeight(30);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, 1330, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("TAX RATES", jPanel3);

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1342, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 730, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("BACKUP DATABASE", jPanel4);

        jPanel11.setBackground(new java.awt.Color(0, 0, 0));

        panelRound1.setBackground(new java.awt.Color(72, 143, 254));
        panelRound1.setRoundBottomLeft(10);
        panelRound1.setRoundBottomRight(10);
        panelRound1.setRoundTopLeft(10);
        panelRound1.setRoundTopRight(10);

        panelRound2.setBackground(new java.awt.Color(0, 0, 0));
        panelRound2.setRoundBottomLeft(10);
        panelRound2.setRoundBottomRight(10);
        panelRound2.setRoundTopLeft(10);
        panelRound2.setRoundTopRight(10);

        jLabel34.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel34.setText("THIS ALLOWS YOU TO CHANGE THE LANGUAGE YOU WANT. PLEASE NOTE THAT. THIS APPLIES WHEN ENTERING THE PRODUCT NAME AND WHEN PRINTHING A RECIPT.");

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, 1194, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, 55, Short.MAX_VALUE)
                .addContainerGap())
        );

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-info-50.png"))); // NOI18N

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelRound2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel35.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("QR OR BARCODE SETUP");

        jLabel41.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 14)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("LANGUAGE");

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("123456789012");

        comboBoxSuggestion1.setBackground(new java.awt.Color(102, 102, 102));
        comboBoxSuggestion1.setEditable(false);
        comboBoxSuggestion1.setForeground(new java.awt.Color(255, 255, 255));
        comboBoxSuggestion1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        comboBoxSuggestion1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxSuggestion1ActionPerformed(evt);
            }
        });

        jPanel16.setBackground(new java.awt.Color(0, 0, 0));
        jPanel16.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel16MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel16MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel16MouseExited(evt);
            }
        });
        jPanel16.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Save3.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        Save3.setForeground(new java.awt.Color(255, 255, 255));
        Save3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Save3.setText("SAVE");
        jPanel16.add(Save3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 80, -1));

        Save4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24 (1).png"))); // NOI18N
        jPanel16.add(Save4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 80, 60));

        Save5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jPanel16.add(Save5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 80, 60));

        jLabel3.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("eg: \"");

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("\"");

        buttonGroup1.add(beautifulRadioButton1);
        beautifulRadioButton1.setMnemonic('1');
        beautifulRadioButton1.setSelected(true);
        beautifulRadioButton1.setText("ENGLISH");

        buttonGroup1.add(beautifulRadioButton2);
        beautifulRadioButton2.setMnemonic('2');
        beautifulRadioButton2.setText("SINHALA");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(beautifulRadioButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(192, 192, 192)
                                .addComponent(beautifulRadioButton2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(comboBoxSuggestion1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(beautifulRadioButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(beautifulRadioButton2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(comboBoxSuggestion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(121, 121, 121))
        );

        jTabbedPane1.addTab("SYSTEM", jPanel11);

        jPanel12.setBackground(new java.awt.Color(0, 0, 0));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelRound3.setBackground(new java.awt.Color(72, 143, 254));
        panelRound3.setRoundBottomLeft(10);
        panelRound3.setRoundBottomRight(10);
        panelRound3.setRoundTopLeft(10);
        panelRound3.setRoundTopRight(10);

        panelRound4.setBackground(new java.awt.Color(0, 0, 0));
        panelRound4.setRoundBottomLeft(10);
        panelRound4.setRoundBottomRight(10);
        panelRound4.setRoundTopLeft(10);
        panelRound4.setRoundTopRight(10);

        jLabel36.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel36.setText("IF YOU WANT TO GET THIS IN ANOTHER LANGUAGE, FIRST SELECT THE LANGUAGE YOU WANT FROM THE LANGUAGES AVAILABLE IN THE SYSTEM. THEN IT'S CHANGED ATHOMATICALLY.");

        javax.swing.GroupLayout panelRound4Layout = new javax.swing.GroupLayout(panelRound4);
        panelRound4.setLayout(panelRound4Layout);
        panelRound4Layout.setHorizontalGroup(
            panelRound4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelRound4Layout.setVerticalGroup(
            panelRound4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, 55, Short.MAX_VALUE)
                .addContainerGap())
        );

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-info-50.png"))); // NOI18N

        javax.swing.GroupLayout panelRound3Layout = new javax.swing.GroupLayout(panelRound3);
        panelRound3.setLayout(panelRound3Layout);
        panelRound3Layout.setHorizontalGroup(
            panelRound3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelRound4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelRound3Layout.setVerticalGroup(
            panelRound3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRound3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelRound4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel12.add(panelRound3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 56, 1330, -1));

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("RECIPT PREVIEW");
        jPanel12.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 19, 1330, 19));

        jPanel13.setBackground(new java.awt.Color(51, 51, 51));
        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(72, 143, 254)));

        EnglishRecipt.setBackground(new java.awt.Color(204, 204, 204));
        EnglishRecipt.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pictureBox5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/download__1_-removebg-preview.png"))); // NOI18N
        EnglishRecipt.add(pictureBox5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 210, 60));

        jLabel119.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel119.setForeground(new java.awt.Color(0, 0, 0));
        jLabel119.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel119.setText("200.00");
        EnglishRecipt.add(jLabel119, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 320, 50, 20));

        jLabel120.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel120.setForeground(new java.awt.Color(0, 0, 0));
        jLabel120.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel120.setText("COMPANY ABOUT");
        EnglishRecipt.add(jLabel120, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 310, 36));

        jLabel121.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel121.setForeground(new java.awt.Color(0, 0, 0));
        jLabel121.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel121.setText("COMPANY ADDRESS");
        EnglishRecipt.add(jLabel121, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 310, 36));
        EnglishRecipt.add(jSeparator14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 247, 290, -1));

        jLabel122.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel122.setForeground(new java.awt.Color(0, 0, 0));
        jLabel122.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel122.setText("COMPANY MOBILE NUMBER");
        EnglishRecipt.add(jLabel122, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 310, 36));

        jLabel123.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel123.setForeground(new java.awt.Color(0, 0, 0));
        jLabel123.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel123.setText(":");
        EnglishRecipt.add(jLabel123, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 220, 10, 20));

        jLabel124.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel124.setForeground(new java.awt.Color(0, 0, 0));
        jLabel124.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel124.setText("CUSTOMER ID NUMBER");
        EnglishRecipt.add(jLabel124, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 150, 20));

        jLabel125.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel125.setForeground(new java.awt.Color(0, 0, 0));
        jLabel125.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel125.setText("DATE TIME");
        EnglishRecipt.add(jLabel125, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 150, 20));

        jLabel126.setFont(new java.awt.Font("SansSerif", 0, 9)); // NOI18N
        jLabel126.setForeground(new java.awt.Color(0, 0, 0));
        jLabel126.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel126.setText("TOTAL");
        EnglishRecipt.add(jLabel126, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 260, 30, 20));

        jLabel127.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel127.setForeground(new java.awt.Color(0, 0, 0));
        jLabel127.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel127.setText("CASH");
        EnglishRecipt.add(jLabel127, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 130, 20));

        jLabel128.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel128.setForeground(new java.awt.Color(0, 0, 0));
        jLabel128.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel128.setText(":");
        EnglishRecipt.add(jLabel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 160, 10, 20));

        jLabel129.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel129.setForeground(new java.awt.Color(0, 0, 0));
        jLabel129.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel129.setText(":");
        EnglishRecipt.add(jLabel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, 10, 20));

        jLabel130.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel130.setForeground(new java.awt.Color(0, 0, 0));
        jLabel130.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel130.setText(":");
        EnglishRecipt.add(jLabel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 200, 10, 20));

        jLabel131.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel131.setForeground(new java.awt.Color(0, 0, 0));
        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel131.setText("202554582265");
        EnglishRecipt.add(jLabel131, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 160, 130, 20));

        jLabel132.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel132.setForeground(new java.awt.Color(0, 0, 0));
        jLabel132.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel132.setText("25448266842");
        EnglishRecipt.add(jLabel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 130, 20));

        jLabel133.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel133.setForeground(new java.awt.Color(0, 0, 0));
        jLabel133.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel133.setText("2025/12/13 08:40 PM");
        EnglishRecipt.add(jLabel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 130, 20));
        EnglishRecipt.add(jSeparator15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 290, 10));
        EnglishRecipt.add(jSeparator16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 247, 270, -1));
        EnglishRecipt.add(jSeparator17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 287, 290, -1));

        jLabel134.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel134.setForeground(new java.awt.Color(0, 0, 0));
        jLabel134.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel134.setText("RECIPT NUMBER");
        EnglishRecipt.add(jLabel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 150, 20));

        jLabel135.setFont(new java.awt.Font("SansSerif", 0, 9)); // NOI18N
        jLabel135.setForeground(new java.awt.Color(0, 0, 0));
        jLabel135.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel135.setText("PRODUCT");
        EnglishRecipt.add(jLabel135, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 50, 20));

        jLabel136.setFont(new java.awt.Font("SansSerif", 0, 9)); // NOI18N
        jLabel136.setForeground(new java.awt.Color(0, 0, 0));
        jLabel136.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel136.setText("QUANTITY");
        EnglishRecipt.add(jLabel136, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, 50, 20));

        jLabel137.setFont(new java.awt.Font("SansSerif", 0, 9)); // NOI18N
        jLabel137.setForeground(new java.awt.Color(0, 0, 0));
        jLabel137.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel137.setText("SALE PRICE");
        EnglishRecipt.add(jLabel137, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 260, 60, 20));

        jLabel138.setFont(new java.awt.Font("SansSerif", 0, 9)); // NOI18N
        jLabel138.setForeground(new java.awt.Color(0, 0, 0));
        jLabel138.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel138.setText("OUR PRICE");
        EnglishRecipt.add(jLabel138, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 260, 60, 20));

        jLabel139.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel139.setForeground(new java.awt.Color(0, 0, 0));
        jLabel139.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel139.setText("PAYMENT METHOD");
        EnglishRecipt.add(jLabel139, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 150, 20));
        EnglishRecipt.add(jSeparator18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 290, 10));

        jLabel140.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel140.setForeground(new java.awt.Color(0, 0, 0));
        jLabel140.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel140.setText("01");
        EnglishRecipt.add(jLabel140, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 320, 50, 20));

        jLabel141.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel141.setForeground(new java.awt.Color(0, 0, 0));
        jLabel141.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel141.setText("250.00");
        EnglishRecipt.add(jLabel141, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 320, 50, 20));

        jLabel142.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel142.setForeground(new java.awt.Color(0, 0, 0));
        jLabel142.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel142.setText("200.00");
        EnglishRecipt.add(jLabel142, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 50, 20));
        EnglishRecipt.add(jSeparator19, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 347, 290, -1));

        jLabel143.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel143.setForeground(new java.awt.Color(0, 0, 0));
        jLabel143.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel143.setText("PRODUCT NAME");
        EnglishRecipt.add(jLabel143, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 290, 20));

        jLabel144.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jLabel144.setForeground(new java.awt.Color(0, 0, 0));
        jLabel144.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel144.setText("QUANTITY");
        EnglishRecipt.add(jLabel144, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 150, 20));

        jLabel145.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel145.setForeground(new java.awt.Color(0, 0, 0));
        jLabel145.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel145.setText(":");
        EnglishRecipt.add(jLabel145, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 360, 10, 20));

        jLabel146.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jLabel146.setForeground(new java.awt.Color(0, 0, 0));
        jLabel146.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel146.setText("01");
        EnglishRecipt.add(jLabel146, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 360, 130, 20));

        jLabel147.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel147.setForeground(new java.awt.Color(0, 0, 0));
        jLabel147.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel147.setText("SUBTOTAL");
        EnglishRecipt.add(jLabel147, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, 150, 20));

        jLabel148.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel148.setForeground(new java.awt.Color(0, 0, 0));
        jLabel148.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel148.setText(":");
        EnglishRecipt.add(jLabel148, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 380, 10, 20));

        jLabel149.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel149.setForeground(new java.awt.Color(0, 0, 0));
        jLabel149.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel149.setText("200.00");
        EnglishRecipt.add(jLabel149, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 380, 130, 20));

        jLabel150.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel150.setForeground(new java.awt.Color(0, 0, 0));
        jLabel150.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel150.setText("OUTSTANDING AMOUNT");
        EnglishRecipt.add(jLabel150, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 150, 20));

        jLabel151.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel151.setForeground(new java.awt.Color(0, 0, 0));
        jLabel151.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel151.setText(":");
        EnglishRecipt.add(jLabel151, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 400, 10, 20));

        jLabel152.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel152.setForeground(new java.awt.Color(0, 0, 0));
        jLabel152.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel152.setText("0.00");
        EnglishRecipt.add(jLabel152, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 400, 130, 20));

        jLabel153.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel153.setForeground(new java.awt.Color(0, 0, 0));
        jLabel153.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel153.setText("AMOUNT");
        EnglishRecipt.add(jLabel153, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 150, 20));

        jLabel154.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel154.setForeground(new java.awt.Color(0, 0, 0));
        jLabel154.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel154.setText(":");
        EnglishRecipt.add(jLabel154, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 420, 10, 20));

        jLabel155.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel155.setForeground(new java.awt.Color(0, 0, 0));
        jLabel155.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel155.setText("200.00");
        EnglishRecipt.add(jLabel155, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 420, 130, 20));

        jLabel156.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel156.setForeground(new java.awt.Color(0, 0, 0));
        jLabel156.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel156.setText("AMOUNT GIVEN");
        EnglishRecipt.add(jLabel156, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 150, 20));

        jLabel157.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel157.setForeground(new java.awt.Color(0, 0, 0));
        jLabel157.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel157.setText(":");
        EnglishRecipt.add(jLabel157, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 440, 10, 20));

        jLabel158.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel158.setForeground(new java.awt.Color(0, 0, 0));
        jLabel158.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel158.setText("500.00");
        EnglishRecipt.add(jLabel158, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 440, 130, 20));

        jLabel159.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel159.setForeground(new java.awt.Color(0, 0, 0));
        jLabel159.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel159.setText("300.00");
        EnglishRecipt.add(jLabel159, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 460, 130, 20));

        jLabel160.setFont(new java.awt.Font("Book Antiqua", 1, 14)); // NOI18N
        jLabel160.setForeground(new java.awt.Color(0, 0, 0));
        jLabel160.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel160.setText("***  WELCOME BACK  ***");
        EnglishRecipt.add(jLabel160, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 540, 290, 20));

        jLabel161.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel161.setForeground(new java.awt.Color(0, 0, 0));
        jLabel161.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel161.setText(":");
        EnglishRecipt.add(jLabel161, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 460, 10, 20));

        jLabel162.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel162.setForeground(new java.awt.Color(0, 0, 0));
        jLabel162.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel162.setText("BALANCE");
        EnglishRecipt.add(jLabel162, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, 150, 20));

        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/barcode-Code128-removebg-preview.png"))); // NOI18N
        EnglishRecipt.add(pictureBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 490, 170, 50));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(EnglishRecipt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addComponent(EnglishRecipt, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel12.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 150, 420, 570));

        jPanel14.setBackground(new java.awt.Color(51, 51, 51));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        EnglishRecipt1.setBackground(new java.awt.Color(255, 255, 255));
        EnglishRecipt1.setForeground(new java.awt.Color(255, 255, 255));
        EnglishRecipt1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pictureBox6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/download__1_-removebg-preview.png"))); // NOI18N
        EnglishRecipt1.add(pictureBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 220, 60));

        jLabel163.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel163.setForeground(new java.awt.Color(0, 0, 0));
        jLabel163.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel163.setText("200.00");
        EnglishRecipt1.add(jLabel163, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 320, 50, 20));

        jLabel164.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel164.setForeground(new java.awt.Color(0, 0, 0));
        jLabel164.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel164.setText("විස්තරය");
        EnglishRecipt1.add(jLabel164, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 310, 36));

        jLabel165.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel165.setForeground(new java.awt.Color(0, 0, 0));
        jLabel165.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel165.setText("ලිපිනය");
        EnglishRecipt1.add(jLabel165, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 310, 36));
        EnglishRecipt1.add(jSeparator20, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 247, 290, -1));

        jLabel166.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel166.setForeground(new java.awt.Color(0, 0, 0));
        jLabel166.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel166.setText("දුරකථන අංකය");
        EnglishRecipt1.add(jLabel166, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 310, 36));

        jLabel167.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel167.setForeground(new java.awt.Color(0, 0, 0));
        jLabel167.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel167.setText(":");
        EnglishRecipt1.add(jLabel167, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 220, 10, 20));

        jLabel168.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel168.setForeground(new java.awt.Color(0, 0, 0));
        jLabel168.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel168.setText("පාරිභෝගික අංකය");
        EnglishRecipt1.add(jLabel168, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 150, 20));

        jLabel169.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel169.setForeground(new java.awt.Color(0, 0, 0));
        jLabel169.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel169.setText("දිනය/වේලාව");
        EnglishRecipt1.add(jLabel169, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 150, 20));

        jLabel170.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel170.setForeground(new java.awt.Color(0, 0, 0));
        jLabel170.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel170.setText("එකතුව");
        EnglishRecipt1.add(jLabel170, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 260, 40, 20));

        jLabel171.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel171.setForeground(new java.awt.Color(0, 0, 0));
        jLabel171.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel171.setText("මුදල්");
        EnglishRecipt1.add(jLabel171, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 130, 20));

        jLabel172.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel172.setForeground(new java.awt.Color(0, 0, 0));
        jLabel172.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel172.setText(":");
        EnglishRecipt1.add(jLabel172, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 160, 10, 20));

        jLabel173.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel173.setForeground(new java.awt.Color(0, 0, 0));
        jLabel173.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel173.setText(":");
        EnglishRecipt1.add(jLabel173, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, 10, 20));

        jLabel174.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel174.setForeground(new java.awt.Color(0, 0, 0));
        jLabel174.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel174.setText(":");
        EnglishRecipt1.add(jLabel174, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 200, 10, 20));

        jLabel175.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel175.setForeground(new java.awt.Color(0, 0, 0));
        jLabel175.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel175.setText("202554582265");
        EnglishRecipt1.add(jLabel175, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 160, 130, 20));

        jLabel176.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel176.setForeground(new java.awt.Color(0, 0, 0));
        jLabel176.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel176.setText("25448266842");
        EnglishRecipt1.add(jLabel176, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 130, 20));

        jLabel177.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel177.setForeground(new java.awt.Color(0, 0, 0));
        jLabel177.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel177.setText("2025/12/13 08:40 PM");
        EnglishRecipt1.add(jLabel177, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 130, 20));
        EnglishRecipt1.add(jSeparator21, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 290, 10));
        EnglishRecipt1.add(jSeparator22, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 247, 270, -1));
        EnglishRecipt1.add(jSeparator23, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 287, 290, -1));

        jLabel178.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel178.setForeground(new java.awt.Color(0, 0, 0));
        jLabel178.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel178.setText("බිල්පත් අංකය");
        EnglishRecipt1.add(jLabel178, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 150, 20));

        jLabel179.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel179.setForeground(new java.awt.Color(0, 0, 0));
        jLabel179.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel179.setText("භාණ්ඩය");
        EnglishRecipt1.add(jLabel179, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 50, 20));

        jLabel180.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel180.setForeground(new java.awt.Color(0, 0, 0));
        jLabel180.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel180.setText("ප්‍රමාණය");
        EnglishRecipt1.add(jLabel180, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, 50, 20));

        jLabel181.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel181.setForeground(new java.awt.Color(0, 0, 0));
        jLabel181.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel181.setText("සඳහන් මිල");
        EnglishRecipt1.add(jLabel181, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 260, 60, 20));

        jLabel182.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel182.setForeground(new java.awt.Color(0, 0, 0));
        jLabel182.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel182.setText("අපේ මිල");
        EnglishRecipt1.add(jLabel182, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 260, 50, 20));

        jLabel183.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel183.setForeground(new java.awt.Color(0, 0, 0));
        jLabel183.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel183.setText("ගෙවීම් ක්‍රමය");
        EnglishRecipt1.add(jLabel183, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 150, 20));
        EnglishRecipt1.add(jSeparator24, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 290, 10));

        jLabel184.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel184.setForeground(new java.awt.Color(0, 0, 0));
        jLabel184.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel184.setText("01");
        EnglishRecipt1.add(jLabel184, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 320, 50, 20));

        jLabel185.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel185.setForeground(new java.awt.Color(0, 0, 0));
        jLabel185.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel185.setText("250.00");
        EnglishRecipt1.add(jLabel185, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 320, 50, 20));

        jLabel186.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel186.setForeground(new java.awt.Color(0, 0, 0));
        jLabel186.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel186.setText("200.00");
        EnglishRecipt1.add(jLabel186, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 50, 20));
        EnglishRecipt1.add(jSeparator25, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 347, 290, -1));

        jLabel187.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel187.setForeground(new java.awt.Color(0, 0, 0));
        jLabel187.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel187.setText("භාණ්ඩයේ නම");
        EnglishRecipt1.add(jLabel187, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 290, 20));

        jLabel188.setFont(new java.awt.Font("Nirmala UI", 1, 10)); // NOI18N
        jLabel188.setForeground(new java.awt.Color(0, 0, 0));
        jLabel188.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel188.setText("භාණ්ඩ සංඛ්‍යාව");
        EnglishRecipt1.add(jLabel188, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 150, 20));

        jLabel189.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel189.setForeground(new java.awt.Color(0, 0, 0));
        jLabel189.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel189.setText(":");
        EnglishRecipt1.add(jLabel189, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 360, 10, 20));

        jLabel190.setFont(new java.awt.Font("Nirmala UI", 1, 10)); // NOI18N
        jLabel190.setForeground(new java.awt.Color(0, 0, 0));
        jLabel190.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel190.setText("01");
        EnglishRecipt1.add(jLabel190, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 360, 130, 20));

        jLabel191.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel191.setForeground(new java.awt.Color(0, 0, 0));
        jLabel191.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel191.setText("එකතුව");
        EnglishRecipt1.add(jLabel191, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, 150, 20));

        jLabel192.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel192.setForeground(new java.awt.Color(0, 0, 0));
        jLabel192.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel192.setText(":");
        EnglishRecipt1.add(jLabel192, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 380, 10, 20));

        jLabel193.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel193.setForeground(new java.awt.Color(0, 0, 0));
        jLabel193.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel193.setText("200.00");
        EnglishRecipt1.add(jLabel193, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 380, 130, 20));

        jLabel194.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel194.setForeground(new java.awt.Color(0, 0, 0));
        jLabel194.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel194.setText("හිඟ මුදල");
        EnglishRecipt1.add(jLabel194, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 150, 20));

        jLabel195.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel195.setForeground(new java.awt.Color(0, 0, 0));
        jLabel195.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel195.setText(":");
        EnglishRecipt1.add(jLabel195, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 400, 10, 20));

        jLabel196.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel196.setForeground(new java.awt.Color(0, 0, 0));
        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel196.setText("0.00");
        EnglishRecipt1.add(jLabel196, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 400, 130, 20));

        jLabel197.setFont(new java.awt.Font("Nirmala UI", 1, 14)); // NOI18N
        jLabel197.setForeground(new java.awt.Color(0, 0, 0));
        jLabel197.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel197.setText("මුළු එකතුව");
        EnglishRecipt1.add(jLabel197, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 150, 20));

        jLabel198.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel198.setForeground(new java.awt.Color(0, 0, 0));
        jLabel198.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel198.setText(":");
        EnglishRecipt1.add(jLabel198, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 420, 10, 20));

        jLabel199.setFont(new java.awt.Font("Nirmala UI", 1, 14)); // NOI18N
        jLabel199.setForeground(new java.awt.Color(0, 0, 0));
        jLabel199.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel199.setText("200.00");
        EnglishRecipt1.add(jLabel199, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 420, 130, 20));

        jLabel200.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel200.setForeground(new java.awt.Color(0, 0, 0));
        jLabel200.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel200.setText("ගෙවූ මුදල");
        EnglishRecipt1.add(jLabel200, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 150, 20));

        jLabel201.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel201.setForeground(new java.awt.Color(0, 0, 0));
        jLabel201.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel201.setText(":");
        EnglishRecipt1.add(jLabel201, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 440, 10, 20));

        jLabel202.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel202.setForeground(new java.awt.Color(0, 0, 0));
        jLabel202.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel202.setText("500.00");
        EnglishRecipt1.add(jLabel202, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 440, 130, 20));

        jLabel203.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel203.setForeground(new java.awt.Color(0, 0, 0));
        jLabel203.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel203.setText("300.00");
        EnglishRecipt1.add(jLabel203, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 460, 130, 20));

        jLabel204.setFont(new java.awt.Font("Nirmala UI", 1, 14)); // NOI18N
        jLabel204.setForeground(new java.awt.Color(0, 0, 0));
        jLabel204.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel204.setText("***  ස්තූතියි ! නැවත එන්න... ***");
        EnglishRecipt1.add(jLabel204, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 540, 290, 20));

        jLabel205.setFont(new java.awt.Font("SansSerif", 0, 10)); // NOI18N
        jLabel205.setForeground(new java.awt.Color(0, 0, 0));
        jLabel205.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel205.setText(":");
        EnglishRecipt1.add(jLabel205, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 460, 10, 20));

        jLabel206.setFont(new java.awt.Font("Nirmala UI", 0, 10)); // NOI18N
        jLabel206.setForeground(new java.awt.Color(0, 0, 0));
        jLabel206.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel206.setText("ඉතිරි මුදල");
        EnglishRecipt1.add(jLabel206, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, 150, 20));

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/barcode-Code128-removebg-preview.png"))); // NOI18N
        EnglishRecipt1.add(pictureBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 490, 170, 50));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(EnglishRecipt1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addComponent(EnglishRecipt1, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel12.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 150, 420, 570));

        jTabbedPane1.addTab("RECIPT PREVIEW", jPanel12);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Refresh3Refresh1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Refresh3Refresh1MouseEntered

    }//GEN-LAST:event_Refresh3Refresh1MouseEntered

    private void jPanel8jPanel4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel8jPanel4MouseEntered
        Refresh3.setVisible(false);
        Refresh4.setVisible(true);
        jLabel28.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel8jPanel4MouseEntered

    private void jPanel8jPanel4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel8jPanel4MouseExited
        Refresh3.setVisible(true);
        Refresh4.setVisible(false);
        jLabel28.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel8jPanel4MouseExited

    private void Edit2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Edit2MouseEntered

    }//GEN-LAST:event_Edit2MouseEntered

    private void jPanel9MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseEntered
        Edit1.setVisible(false);
        Edit2.setVisible(true);
        jLabel30.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel9MouseEntered

    private void jPanel9MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseExited
        Edit1.setVisible(true);
        Edit2.setVisible(false);
        jLabel30.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel9MouseExited

    private void jPanel10MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseEntered
        Delete1.setVisible(false);
        Delete2.setVisible(true);
        jLabel31.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jPanel10MouseEntered

    private void jPanel10MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseExited
        Delete1.setVisible(true);
        Delete2.setVisible(false);
        jLabel31.setForeground(Color.WHITE);
    }//GEN-LAST:event_jPanel10MouseExited

    private void jPanel15MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel15MouseEntered
        Save1.setVisible(false);
        Save2.setVisible(true);
        Save.setForeground(new Color(72, 143, 254));
        jPanel15.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_jPanel15MouseEntered

    private void jPanel15MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel15MouseExited
        Save1.setVisible(true);
        Save2.setVisible(false);
        Save.setForeground(Color.WHITE);
        jPanel15.setBackground(Color.BLACK);
    }//GEN-LAST:event_jPanel15MouseExited

    private void jPanel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel15MouseClicked

        String line1 = AddressLine1.getText().trim();
        String line2 = AddressLine2.getText().trim();
        String postalCode = PostalCode.getText().trim();
        String city = City.getText().trim();
        String province = StateOrProvince.getText().trim();

        if (line1.isEmpty()) {
            line1 = "N/A";
        }
        if (line2.isEmpty()) {
            line2 = "N/A";
        }
        if (postalCode.isEmpty()) {
            postalCode = "N/A";
        }
        if (city.isEmpty()) {
            city = "N/A";
        }
        if (province.isEmpty()) {
            province = "N/A";
        }

        Address address = new Address();
        address.setLine_1(line1);
        address.setLine_2(line2);
        address.setState_province(province);
        address.setCity(city);
        address.setPostal_code(postalCode);
        address.setCreated_at(new Date());
        address.setUpdated_at(new Date());

        String name = CompanyName.getText().trim();
        String tax = CompanyTaxNumber.getText().trim();
        String building_number = CompanyBuildingNumber.getText().trim();
        String mobile1 = MobileNumber1.getText().trim();
        String mobile2 = MobileNumber2.getText().trim();
        String email = EmailAddress.getText().trim();
        String about = About.getText().trim();

        int defaultLanguageId = 1;

        SystemLanguage systemLanguage = (SystemLanguage) session.get(SystemLanguage.class,
                defaultLanguageId);

        if (name.isEmpty()) {
            name = "N/A";
        }
        if (tax.isEmpty()) {
            tax = "N/A";
        }
        if (building_number.isEmpty()) {
            building_number = "N/A";
        }
        if (mobile1.isEmpty()) {
            mobile1 = "N/A";
        } else if (!Util.isMobileValid(mobile1)) {

        }
        if (mobile2.isEmpty()) {
            mobile2 = "N/A";
        } else if (!Util.isMobileValid(mobile1)) {

        }
        if (email.isEmpty()) {
            email = "N/A";
        } else if (!Util.isEmailValid(email)) {

        }
        if (about.isEmpty()) {
            about = "N/A";
        }

        BrAndQrTypes brAndQrs = (BrAndQrTypes) session.get(BrAndQrTypes.class, 1);

        CompanyData companyData = new CompanyData();
        companyData.setName(name);
        companyData.setTax_number(tax);
        companyData.setBuilding_number(building_number);
        companyData.setMobile_number_1(mobile1);
        companyData.setMobile_number_2(mobile2);
        companyData.setEmail(email);
        companyData.setAbout(about);
        companyData.setCreated_at(new Date());
        companyData.setUpdated_at(new Date());
        companyData.setLanguage_id(systemLanguage);
        companyData.setBarAndQrType_id(brAndQrs);
        companyData.setAddress_id(address);

        Criteria criteria = session.createCriteria(CompanyData.class);
        criteria.add(Restrictions.eq("id", 1));

        if (FileDirectory != null) {

            try {

                java.nio.file.Path imageDirPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(imageDirPath)) {
                    Files.createDirectories(imageDirPath);
                }

                java.nio.file.Path destination = Paths.get(imageDirPath + FileDirectory.getName());
                companyData.setLogo(String.valueOf(destination));

                Files.copy(
                        FileDirectory.toPath(),
                        destination,
                        StandardCopyOption.REPLACE_EXISTING
                );

                FileDirectory = destination.toFile();
            } catch (Exception e) {
                System.out.println("Error saving image: " + e.getMessage());
            }
        } else {
            Notifications.getInstance().show(Notifications.Type.ERROR, "No image file selected");
        }

        if (criteria.uniqueResult() != null) {
            session.save(address);
            companyId = (Integer) session.save(companyData);
        } else {
            session.merge(address);
            session.merge(companyData);
        }

        session.beginTransaction().commit();

        Notifications.getInstance().show(Notifications.Type.SUCCESS, "User created successfully!");

    }//GEN-LAST:event_jPanel15MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            displayImage(selectedFile);
            FileDirectory = selectedFile;
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jPanel16MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel16MouseClicked

        int QrAndBar = comboBoxSuggestion1.getSelectedIndex();

        Criteria crteria = session.createCriteria(CompanyData.class);
        crteria.add(Restrictions.eq("id", companyId));

        CompanyData companyData = (CompanyData) crteria.uniqueResult();

        SystemLanguage systemLanguage = (SystemLanguage) session.get(SystemLanguage.class, language);
        BrAndQrTypes brAndQr = (BrAndQrTypes) session.get(BrAndQrTypes.class, QrAndBar);

        companyData.setLanguage_id(systemLanguage);
        companyData.setBarAndQrType_id(brAndQr);

        session.merge(companyData);
        session.beginTransaction().commit();

    }//GEN-LAST:event_jPanel16MouseClicked

    private void jPanel16MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel16MouseEntered
        Save3.setVisible(false);
        Save4.setVisible(true);
        Save3.setForeground(new Color(72, 143, 254));
        jPanel16.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_jPanel16MouseEntered

    private void jPanel16MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel16MouseExited
        Save3.setVisible(true);
        Save4.setVisible(false);
        Save3.setForeground(Color.WHITE);
        jPanel16.setBackground(Color.BLACK);
    }//GEN-LAST:event_jPanel16MouseExited

    private void comboBoxSuggestion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxSuggestion1ActionPerformed
        generateBarcode();
    }//GEN-LAST:event_comboBoxSuggestion1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked

        if (evt.getClickCount() == 1) {
            int getSelectedRow = jTable1.getSelectedRow();
            if (getSelectedRow >= 0) {

                String taxCodes = (String) jTable1.getValueAt(getSelectedRow, 2);

                Criteria ctr = session.createCriteria(Tax.class);
                ctr.add(Restrictions.eq("code", taxCodes));
                Tax tax = (Tax) ctr.uniqueResult();

                taxCode = tax.getCode();

                Add1.setVisible(false);
                Add2.setVisible(true);
                jLabel29.setForeground(new Color(72, 143, 254));

                if (evt.getClickCount() == 2) {

                    AddTaxRate addTaxRate = new AddTaxRate();
                    addTaxRate.filterTax(taxCode);
                    addTaxRate.setVisible(true);
                }
            }

        }

    }//GEN-LAST:event_jTable1MouseClicked

    private void jPanel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel7MouseClicked
        if (taxCode != null) {
            AddTaxRate addTaxRate = new AddTaxRate();
            addTaxRate.filterTax(taxCode);
            addTaxRate.setVisible(true);
        } else {
            AddTaxRate addTaxRate = new AddTaxRate();
            addTaxRate.setVisible(true);
        }
    }//GEN-LAST:event_jPanel7MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea About;
    private model.CustomeComponanets.PictureBox Add1;
    private model.CustomeComponanets.PictureBox Add2;
    private javax.swing.JTextField AddressLine1;
    private javax.swing.JTextField AddressLine2;
    private javax.swing.JTextField City;
    private javax.swing.JTextField CompanyBuildingNumber;
    private javax.swing.JTextField CompanyName;
    private javax.swing.JTextField CompanyTaxNumber;
    private model.CustomeComponanets.PictureBox Delete1;
    private model.CustomeComponanets.PictureBox Delete2;
    private model.CustomeComponanets.PictureBox Edit1;
    private model.CustomeComponanets.PictureBox Edit2;
    private javax.swing.JTextField EmailAddress;
    private javax.swing.JPanel EnglishRecipt;
    private javax.swing.JPanel EnglishRecipt1;
    private javax.swing.JTextField MobileNumber1;
    private javax.swing.JTextField MobileNumber2;
    private javax.swing.JTextField PostalCode;
    private model.CustomeComponanets.PictureBox Refresh3;
    private model.CustomeComponanets.PictureBox Refresh4;
    private javax.swing.JLabel Save;
    private model.CustomeComponanets.PictureBox Save1;
    private model.CustomeComponanets.PictureBox Save2;
    private javax.swing.JLabel Save3;
    private model.CustomeComponanets.PictureBox Save4;
    private model.CustomeComponanets.PictureBox Save5;
    private javax.swing.JTextField StateOrProvince;
    private model.CustomeComponanets.BeautifulRadioButton beautifulRadioButton1;
    private model.CustomeComponanets.BeautifulRadioButton beautifulRadioButton2;
    private javax.swing.ButtonGroup buttonGroup1;
    private model.CustomeComponanets.ComboBoxSuggestion comboBoxSuggestion1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel119;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel120;
    private javax.swing.JLabel jLabel121;
    private javax.swing.JLabel jLabel122;
    private javax.swing.JLabel jLabel123;
    private javax.swing.JLabel jLabel124;
    private javax.swing.JLabel jLabel125;
    private javax.swing.JLabel jLabel126;
    private javax.swing.JLabel jLabel127;
    private javax.swing.JLabel jLabel128;
    private javax.swing.JLabel jLabel129;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel130;
    private javax.swing.JLabel jLabel131;
    private javax.swing.JLabel jLabel132;
    private javax.swing.JLabel jLabel133;
    private javax.swing.JLabel jLabel134;
    private javax.swing.JLabel jLabel135;
    private javax.swing.JLabel jLabel136;
    private javax.swing.JLabel jLabel137;
    private javax.swing.JLabel jLabel138;
    private javax.swing.JLabel jLabel139;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel140;
    private javax.swing.JLabel jLabel141;
    private javax.swing.JLabel jLabel142;
    private javax.swing.JLabel jLabel143;
    private javax.swing.JLabel jLabel144;
    private javax.swing.JLabel jLabel145;
    private javax.swing.JLabel jLabel146;
    private javax.swing.JLabel jLabel147;
    private javax.swing.JLabel jLabel148;
    private javax.swing.JLabel jLabel149;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel150;
    private javax.swing.JLabel jLabel151;
    private javax.swing.JLabel jLabel152;
    private javax.swing.JLabel jLabel153;
    private javax.swing.JLabel jLabel154;
    private javax.swing.JLabel jLabel155;
    private javax.swing.JLabel jLabel156;
    private javax.swing.JLabel jLabel157;
    private javax.swing.JLabel jLabel158;
    private javax.swing.JLabel jLabel159;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel160;
    private javax.swing.JLabel jLabel161;
    private javax.swing.JLabel jLabel162;
    private javax.swing.JLabel jLabel163;
    private javax.swing.JLabel jLabel164;
    private javax.swing.JLabel jLabel165;
    private javax.swing.JLabel jLabel166;
    private javax.swing.JLabel jLabel167;
    private javax.swing.JLabel jLabel168;
    private javax.swing.JLabel jLabel169;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel170;
    private javax.swing.JLabel jLabel171;
    private javax.swing.JLabel jLabel172;
    private javax.swing.JLabel jLabel173;
    private javax.swing.JLabel jLabel174;
    private javax.swing.JLabel jLabel175;
    private javax.swing.JLabel jLabel176;
    private javax.swing.JLabel jLabel177;
    private javax.swing.JLabel jLabel178;
    private javax.swing.JLabel jLabel179;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel180;
    private javax.swing.JLabel jLabel181;
    private javax.swing.JLabel jLabel182;
    private javax.swing.JLabel jLabel183;
    private javax.swing.JLabel jLabel184;
    private javax.swing.JLabel jLabel185;
    private javax.swing.JLabel jLabel186;
    private javax.swing.JLabel jLabel187;
    private javax.swing.JLabel jLabel188;
    private javax.swing.JLabel jLabel189;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel190;
    private javax.swing.JLabel jLabel191;
    private javax.swing.JLabel jLabel192;
    private javax.swing.JLabel jLabel193;
    private javax.swing.JLabel jLabel194;
    private javax.swing.JLabel jLabel195;
    private javax.swing.JLabel jLabel196;
    private javax.swing.JLabel jLabel197;
    private javax.swing.JLabel jLabel198;
    private javax.swing.JLabel jLabel199;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel200;
    private javax.swing.JLabel jLabel201;
    private javax.swing.JLabel jLabel202;
    private javax.swing.JLabel jLabel203;
    private javax.swing.JLabel jLabel204;
    private javax.swing.JLabel jLabel205;
    private javax.swing.JLabel jLabel206;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator16;
    private javax.swing.JSeparator jSeparator17;
    private javax.swing.JSeparator jSeparator18;
    private javax.swing.JSeparator jSeparator19;
    private javax.swing.JSeparator jSeparator20;
    private javax.swing.JSeparator jSeparator21;
    private javax.swing.JSeparator jSeparator22;
    private javax.swing.JSeparator jSeparator23;
    private javax.swing.JSeparator jSeparator24;
    private javax.swing.JSeparator jSeparator25;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private model.CustomeComponanets.PanelRound panelRound1;
    private model.CustomeComponanets.PanelRound panelRound2;
    private model.CustomeComponanets.PanelRound panelRound3;
    private model.CustomeComponanets.PanelRound panelRound4;
    private model.CustomeComponanets.PictureBox pictureBox1;
    private model.CustomeComponanets.PictureBox pictureBox2;
    private model.CustomeComponanets.PictureBox pictureBox3;
    private model.CustomeComponanets.PictureBox pictureBox4;
    private model.CustomeComponanets.PictureBox pictureBox5;
    private model.CustomeComponanets.PictureBox pictureBox6;
    private java.awt.PopupMenu popupMenu1;
    // End of variables declaration//GEN-END:variables
}
