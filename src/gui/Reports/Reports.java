package gui.Reports;

import hibernate.Admin;
import hibernate.CompanyData;
import hibernate.GroupProduct;
import hibernate.HibernateUtil;
import hibernate.InvoiceItems;
import hibernate.Product;
import hibernate.StockControl;
import hibernate.User;
import java.awt.Color;
import java.awt.event.ItemEvent;
import java.io.File;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import model.CustomeComponanets.DateBetween;
import model.CustomeComponanets.DateChooser;
import model.CustomeComponanets.DateChooserAction;
import model.CustomeComponanets.DateChooserAdapter;
import model.CustomeComponanets.DateSelectable;
import model.ProfitMarginDTO;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRField;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.type.OrientationEnum;
import net.sf.jasperreports.view.JasperViewer;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

public class Reports extends javax.swing.JInternalFrame {

    private Session session;

    private Map<String, Integer> CustomerAndSupplier = new HashMap<>();
    private Map<String, Integer> Users = new HashMap<>();
    private Map<String, Integer> Groups = new HashMap<>();
    private Map<String, Integer> Products = new HashMap<>();

    private DateBetween dateBetween;

    private Object companyLogo;
    private String address;
    private String companyName;

    private int code;

    private List<Map<String, Object>> ProfitAndMarginList = new ArrayList<>();
    private HashMap<String, Object> parameters = new HashMap<>();

    private LocalDateTime fromDate;
    private LocalDateTime toDate;

    private int customerOrSuppilerId;
    private int userId;
    private int productGroupId;
    private int productId;

    public Reports() {
        initComponents();

        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();
        ui.setNorthPane(null);

        session = HibernateUtil.getSessionFactory().openSession();

        jScrollPane2.getVerticalScrollBar().setUnitIncrement(30);

        onLoadFunctions();

        DateChooser();
        loadCustomerAndSupplier();
        loadUser();
        loadProductGroup();
    }

    private void onLoadFunctions() {

        jComboBox1.setEnabled(false);
        jComboBox2.setEnabled(false);
        jComboBox3.setEnabled(false);
        jComboBox4.setEnabled(false);
        jComboBox5.setEnabled(false);
        jPanel4.setBackground(new Color(102, 102, 102));
        jTextField1.setEditable(false);

    }

    private void DateChooser() {

        DateChooser chooser = new DateChooser();
        chooser.setDateSelectionMode(DateChooser.DateSelectionMode.BETWEEN_DATE_SELECTED);
        chooser.setTextField(jTextField1);

        chooser.setDateSelectable(new DateSelectable() {
            @Override
            public boolean isDateSelectable(Date date) {
                return true;
            }
        });

        chooser.addActionDateChooserListener(new DateChooserAdapter() {
            @Override
            public void dateChanged(Date date, DateChooserAction action) {
                System.out.println("DATE SINGLE SELECTED...");
            }

            @Override
            public void dateBetweenChanged(DateBetween date, DateChooserAction action) {
                dateBetween = date;
            }

        });

        DateBetween defaultDates = chooser.getSelectedDateBetween();
        if (defaultDates != null) {
            dateBetween = defaultDates;
        }

    }

    private void loadCustomerAndSupplier() {

        Criteria ctr = session.createCriteria(User.class);
        ctr.add(Restrictions.in("role.id", Arrays.asList(3, 4)));
        List<User> customerAndSupplierList = ctr.list();

        Vector<String> customerAndSupplierName = new Vector<>();

        if (customerAndSupplierList != null || !customerAndSupplierList.isEmpty()) {
            customerAndSupplierName.add("ALL");
            CustomerAndSupplier.put("ALL", -1);
            for (User customerAndSupplier : customerAndSupplierList) {

                customerAndSupplierName.add(customerAndSupplier.getFullname());
                CustomerAndSupplier.put(customerAndSupplier.getFullname(), customerAndSupplier.getId());
            }
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(customerAndSupplierName);
        jComboBox1.setModel(model);

        AutoCompleteDecorator.decorate(jComboBox1);

    }

    private void loadUser() {

        Criteria ctr = session.createCriteria(Admin.class);
        List<Admin> userrNameList = ctr.list();

        Vector<String> userrName = new Vector<>();

        if (userrNameList != null || !userrNameList.isEmpty()) {
            userrName.add("ALL");
            Users.put("ALL", -1);
            for (Admin user : userrNameList) {
                userrName.add(user.getFullname());
                Users.put(user.getFullname(), user.getId());
            }
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(userrName);
        jComboBox2.setModel(model);

        AutoCompleteDecorator.decorate(jComboBox2);

    }

    private void loadProductGroup() {

        Criteria ctr = session.createCriteria(GroupProduct.class);
        ctr.addOrder(Order.desc("name"));
        List<GroupProduct> groupNameList = ctr.list();

        Vector<String> groupName = new Vector<>();

        if (groupNameList != null || !groupNameList.isEmpty()) {

            for (GroupProduct group : groupNameList) {
                groupName.add(group.getName());
                Groups.put(group.getName(), group.getId());
            }
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(groupName);
        jComboBox4.setModel(model);

        AutoCompleteDecorator.decorate(jComboBox4);

    }

    private void loadProducts(GroupProduct groupProduct) {

        Criteria ctr = session.createCriteria(Product.class);
        ctr.add(Restrictions.eq("group_product", groupProduct));
        ctr.addOrder(Order.desc("name"));

        List<Product> productNameList = ctr.list();

        Vector<String> productName = new Vector<>();

        if (productNameList != null || !productNameList.isEmpty()) {
            productName.add("ALL");
            Products.put("ALL", -1);
            for (Product product : productNameList) {

                productName.add(product.getName());
                Products.put(product.getName(), product.getId());
            }
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(productName);
        jComboBox5.setModel(model);

        AutoCompleteDecorator.decorate(jComboBox5);

    }

    private void getSelectedDetails(int Code) {

        String customerOrSuppiler = (String) jComboBox1.getSelectedItem();

        String user = (String) jComboBox2.getSelectedItem();

        String productGroup = (String) jComboBox4.getSelectedItem();

        String product = (String) jComboBox5.getSelectedItem();

        if (dateBetween != null && dateBetween.getFromDate() != null && dateBetween.getToDate() != null) {

            fromDate = dateBetween.getFromDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime()
                    .withHour(0).withMinute(0).withSecond(0);

            toDate = dateBetween.getToDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime()
                    .withHour(23).withMinute(59).withSecond(59);

        }

        if (customerOrSuppiler != null) {
            customerOrSuppilerId = CustomerAndSupplier.get(customerOrSuppiler);
        }
        if (user != null) {
            userId = Users.get(user);
        }
        if (productGroup != null) {
            productGroupId = Groups.get(productGroup);
        }
        if (product != null) {
            productId = Products.get(product);
        }

        Criteria criteria = session.createCriteria(CompanyData.class);
        CompanyData companyData = (CompanyData) criteria.uniqueResult();

        if (companyData != null && companyData.getLogo() != null) {
            try {
                String logoPath = companyData.getLogo();
                File logoFile = new File(logoPath);
                if (logoFile.exists()) {
                    companyLogo = logoFile.getAbsolutePath();
                }

            } catch (Exception e) {
                System.out.println(e);
            }

            address = companyData.getAddress_id().getLine_1() + ", "
                    + companyData.getAddress_id().getLine_2() + ", "
                    + companyData.getAddress_id().getCity() + ", "
                    + companyData.getAddress_id().getState_province() + ", "
                    + companyData.getAddress_id().getPostal_code();
            companyName = companyData.getName();
        }

        if(code == 890){
        
        }
        
        if (Code == 900) {

            try {

                Criteria criteria1 = session.createCriteria(InvoiceItems.class, "invoiceItem");
                criteria1.createAlias("invoiceItem.invoice_id", "invoice_id");
                criteria1.createAlias("invoiceItem.product_id", "product_id");
                criteria1.createAlias("invoice_id.user_id", "user_id");
                criteria1.createAlias("invoice_id.admin", "admin_id");
                criteria1.createAlias("product_id.group_product", "group_product_id");

                if (fromDate != null && toDate != null) {
                    criteria1.add(Restrictions.between("invoice_id.issues_date_time", fromDate, toDate));
                    parameters.put("FROM_DATE", String.valueOf(fromDate));
                    parameters.put("TO_DATE", String.valueOf(toDate));
                }

                parameters.put("LOGO", companyLogo);
                parameters.put("ADDRESS", address);
                parameters.put("COMPANY_NAME", companyName);

                if (customerOrSuppilerId != -1) {
                    criteria1.add(Restrictions.eq("user_id.id", customerOrSuppilerId));

                    User userDetails = (User) session.get(User.class, customerOrSuppilerId);
                    parameters.put("CUSTOMER", userDetails.getFullname());
                }

                if (userId != -1) {
                    criteria1.add(Restrictions.eq("admin_id.id", userId));

                    Admin adminDetails = (Admin) session.get(Admin.class, userId);
                    parameters.put("USER", adminDetails.getFullname());
                }

                if (productGroupId != -1) {
                    criteria1.add(Restrictions.eq("group_product_id.id", productGroupId));
                    System.out.println(productGroupId);
                }

                if (productId != -1) {
                    criteria1.add(Restrictions.eq("product_id.id", productId));

                    Product productDetails = (Product) session.get(Product.class, productId);
                    parameters.put("PRODUCT", productDetails.getName());
                }

                criteria1.setProjection(Projections.projectionList()
                        .add(Projections.property("product_id.code"), "productCode")
                        .add(Projections.property("product_id.name"), "productName")
                        .add(Projections.property("invoice_id.recipt_number"), "invoiceNumber")
                        .add(Projections.property("invoice_id.issues_date_time"), "saleDate")
                        .add(Projections.property("invoiceItem.qty"), "quantity")
                        .add(Projections.property("product_id.sale_price"), "salePrice")
                        .add(Projections.property("product_id.cost"), "costPrice")
                        .add(Projections.property("invoiceItem.discount_price"), "discount")
                        .add(Projections.property("invoiceItem.our_price"), "ourPrice")
                );
                criteria1.setResultTransformer(Transformers.aliasToBean(ProfitMarginDTO.class));
                List<ProfitMarginDTO> results = criteria1.list();

                double totalProfit = 0;
                double totalRevenue = 0;
                double totalCost = 0;

                for (ProfitMarginDTO item : results) {
                    totalProfit += item.getProfit();
                    totalRevenue += item.getTotalRevenue();
                    totalCost += item.getTotalCost();

                    Map<String, Object> profitItemData = new HashMap<>();
                    profitItemData.put("code", item.getProductCode());
                    profitItemData.put("product", item.getProductName());
                    profitItemData.put("quantity", item.getQuantity());
                    profitItemData.put("cost", item.getCostPrice());
                    profitItemData.put("total", item.getTotalCost());
                    profitItemData.put("profit", item.getProfit());
                    profitItemData.put("margin", item.getMarginPercent());

                    ProfitAndMarginList.add(profitItemData);
                }

                System.out.println(totalCost);
                parameters.put("PROFIT", totalProfit);
                parameters.put("COST", totalCost);
                parameters.put("TOTAL", totalRevenue);

                JRDataSource dataSource;

                if (!ProfitAndMarginList.isEmpty()) {
                    dataSource = createCutomDateSource(ProfitAndMarginList);
                } else {
                    dataSource = new JREmptyDataSource();
                }

                String path = "src//Reports/PROFIT & MARGIN.jasper";

                parameters.put("ItemDataSource", dataSource);

                JasperPrint jasperPrint = JasperFillManager.fillReport(path, parameters, dataSource);
                jasperPrint.setOrientation(OrientationEnum.PORTRAIT);
                JasperViewer viewer = new JasperViewer(jasperPrint, false);
                viewer.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        if (Code == 920) {
            try {

                Criteria suppilerCriteria = session.createCriteria(StockControl.class,"stockControl");
                  suppilerCriteria.createAlias("stockControl.user_id", "user");
                
                  if (fromDate != null && toDate != null) {
                    suppilerCriteria.add(Restrictions.between("invoice_id.issues_date_time", fromDate, toDate));
                    parameters.put("FROM_DATE", String.valueOf(fromDate));
                    parameters.put("TO_DATE", String.valueOf(toDate));
                }

                parameters.put("LOGO", companyLogo);
                parameters.put("ADDRESS", address);
                parameters.put("COMPANY_NAME", companyName);

                if (customerOrSuppilerId != -1) {
                    suppilerCriteria.add(Restrictions.eq("user_id.id", customerOrSuppilerId));

                    User userDetails = (User) session.get(User.class, customerOrSuppilerId);
                    parameters.put("CUSTOMER", userDetails.getFullname());
                }

                if (userId != -1) {
                    suppilerCriteria.add(Restrictions.eq("admin_id.id", userId));

                    Admin adminDetails = (Admin) session.get(Admin.class, userId);
                    parameters.put("USER", adminDetails.getFullname());
                }

                if (productGroupId != -1) {
                    suppilerCriteria.add(Restrictions.eq("group_product_id.id", productGroupId));
                    System.out.println(productGroupId);
                }

                if (productId != -1) {
                    suppilerCriteria.add(Restrictions.eq("product_id.id", productId));

                    Product productDetails = (Product) session.get(Product.class, productId);
                    parameters.put("PRODUCT", productDetails.getName());
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
          
    }

    private JRDataSource createCutomDateSource(List<Map<String, Object>> dateList) {

        return new JRDataSource() {
            private int currentIndex = -1;
            private List<Map<String, Object>> items = dateList;

            @Override
            public boolean next() throws JRException {
                currentIndex++;
                return currentIndex < items.size();
            }

            @Override
            public Object getFieldValue(JRField field) throws JRException {
                if (currentIndex < 0 || currentIndex >= items.size()) {
                    return null;
                }

                Map<String, Object> currentRow = items.get(currentIndex);
                String fieldName = field.getName();
                Object value = currentRow.get(fieldName);

                if (value == null) {
                    System.out.println("Field" + fieldName + "is null at index " + currentIndex);
                }

                return value != null ? value : "";
            }
        };
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        jComboBox5 = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        pictureBox4 = new model.CustomeComponanets.PictureBox();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        ProductPanel = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        pictureBox1 = new model.CustomeComponanets.PictureBox();
        CustomerPanel = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        pictureBox2 = new model.CustomeComponanets.PictureBox();
        UsersPanel = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        pictureBox3 = new model.CustomeComponanets.PictureBox();
        ItemListPanel = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        pictureBox7 = new model.CustomeComponanets.PictureBox();
        RefundsPanel = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        pictureBox8 = new model.CustomeComponanets.PictureBox();
        InvoiceListPanel = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        pictureBox9 = new model.CustomeComponanets.PictureBox();
        DailySalesPanel = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        pictureBox10 = new model.CustomeComponanets.PictureBox();
        HourlySalesPanel = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        pictureBox11 = new model.CustomeComponanets.PictureBox();
        ProfitMarginPanel = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        pictureBox12 = new model.CustomeComponanets.PictureBox();
        UnpaidSalesPanel = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        pictureBox13 = new model.CustomeComponanets.PictureBox();
        VoidedItemsPanel = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        pictureBox14 = new model.CustomeComponanets.PictureBox();
        StockMovementPanel = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        pictureBox15 = new model.CustomeComponanets.PictureBox();
        jLabel35 = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        PurchaseProducts = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        pictureBox16 = new model.CustomeComponanets.PictureBox();
        PurchaseSuppliers = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        pictureBox17 = new model.CustomeComponanets.PictureBox();
        PurchaseUnpaidPurchase = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        pictureBox18 = new model.CustomeComponanets.PictureBox();
        PurchaseInvoiceList = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        pictureBox19 = new model.CustomeComponanets.PictureBox();
        PurchaseTaxRates = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        pictureBox20 = new model.CustomeComponanets.PictureBox();
        PurchaseExpirationDate = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        pictureBox21 = new model.CustomeComponanets.PictureBox();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel42 = new javax.swing.JLabel();
        StockReturnProducts = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        pictureBox22 = new model.CustomeComponanets.PictureBox();
        jLabel44 = new javax.swing.JLabel();
        jSeparator6 = new javax.swing.JSeparator();
        LossDamageProducts = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        pictureBox23 = new model.CustomeComponanets.PictureBox();
        jLabel46 = new javax.swing.JLabel();
        jSeparator7 = new javax.swing.JSeparator();
        FinanceTransactionHistory = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        pictureBox24 = new model.CustomeComponanets.PictureBox();
        jLabel48 = new javax.swing.JLabel();
        jSeparator8 = new javax.swing.JSeparator();
        StockControlRecordPL = new javax.swing.JPanel();
        jLabel49 = new javax.swing.JLabel();
        pictureBox25 = new model.CustomeComponanets.PictureBox();
        StockControlLSW = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        pictureBox26 = new model.CustomeComponanets.PictureBox();

        setBorder(null);

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel13.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("SELECT REPORT TO VIEW OR PRINT");

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));

        jLabel16.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("CUSTOMERS & SUPPLIERS");

        jLabel17.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("USER");

        jLabel18.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("CASH REGISTER");

        jLabel19.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("PRODUCT GROUP");

        jSeparator2.setForeground(new java.awt.Color(255, 255, 255));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-report-35.png"))); // NOI18N
        jButton1.setText("SHOW REPORT");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 0, 0));
        jButton3.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-print-35.png"))); // NOI18N
        jButton3.setText("PRINT");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-excel-35.png"))); // NOI18N
        jButton4.setText("EXCEL");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 0, 0));
        jButton5.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-pdf-35.png"))); // NOI18N
        jButton5.setText("PDF");
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jComboBox1.setFont(new java.awt.Font("Nirmala UI", 0, 14)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECT" }));

        jComboBox2.setFont(new java.awt.Font("Nirmala UI", 0, 14)); // NOI18N
        jComboBox2.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECT" }));

        jComboBox3.setFont(new java.awt.Font("Nirmala UI", 0, 14)); // NOI18N
        jComboBox3.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "POS" }));

        jComboBox4.setFont(new java.awt.Font("Nirmala UI", 0, 14)); // NOI18N
        jComboBox4.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECT" }));
        jComboBox4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox4ItemStateChanged(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("PRODUCT");

        jComboBox5.setFont(new java.awt.Font("Nirmala UI", 0, 14)); // NOI18N
        jComboBox5.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECT" }));

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        jTextField1.setEditable(false);
        jTextField1.setBackground(new java.awt.Color(51, 51, 51));
        jTextField1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(255, 255, 255));
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setBorder(null);

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-date-50.png"))); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pictureBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox4, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox5, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addGap(18, 18, 18)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addGap(12, 12, 12)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(116, Short.MAX_VALUE))
        );

        jLabel14.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("FILTER");

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));

        jLabel20.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("SALES");

        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));

        ProductPanel.setBackground(new java.awt.Color(51, 51, 51));
        ProductPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ProductPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProductPanelMouseClicked(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("PRODUCTS");

        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout ProductPanelLayout = new javax.swing.GroupLayout(ProductPanel);
        ProductPanel.setLayout(ProductPanelLayout);
        ProductPanelLayout.setHorizontalGroup(
            ProductPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProductPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ProductPanelLayout.setVerticalGroup(
            ProductPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProductPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ProductPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        CustomerPanel.setBackground(new java.awt.Color(51, 51, 51));
        CustomerPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CustomerPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                CustomerPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                CustomerPanelMouseExited(evt);
            }
        });

        jLabel21.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("CUSTOMERS");

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout CustomerPanelLayout = new javax.swing.GroupLayout(CustomerPanel);
        CustomerPanel.setLayout(CustomerPanelLayout);
        CustomerPanelLayout.setHorizontalGroup(
            CustomerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CustomerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel21)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        CustomerPanelLayout.setVerticalGroup(
            CustomerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CustomerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(CustomerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        UsersPanel.setBackground(new java.awt.Color(51, 51, 51));
        UsersPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        UsersPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                UsersPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                UsersPanelMouseExited(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("USERS");

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout UsersPanelLayout = new javax.swing.GroupLayout(UsersPanel);
        UsersPanel.setLayout(UsersPanelLayout);
        UsersPanelLayout.setHorizontalGroup(
            UsersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(UsersPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel22)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        UsersPanelLayout.setVerticalGroup(
            UsersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, UsersPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(UsersPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        ItemListPanel.setBackground(new java.awt.Color(51, 51, 51));
        ItemListPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ItemListPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ItemListPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ItemListPanelMouseExited(evt);
            }
        });

        jLabel26.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("ITEM LIST");

        pictureBox7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout ItemListPanelLayout = new javax.swing.GroupLayout(ItemListPanel);
        ItemListPanel.setLayout(ItemListPanelLayout);
        ItemListPanelLayout.setHorizontalGroup(
            ItemListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ItemListPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel26)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ItemListPanelLayout.setVerticalGroup(
            ItemListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ItemListPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ItemListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        RefundsPanel.setBackground(new java.awt.Color(51, 51, 51));
        RefundsPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RefundsPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                RefundsPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                RefundsPanelMouseExited(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("REFUNDS");

        pictureBox8.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout RefundsPanelLayout = new javax.swing.GroupLayout(RefundsPanel);
        RefundsPanel.setLayout(RefundsPanelLayout);
        RefundsPanelLayout.setHorizontalGroup(
            RefundsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RefundsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox8, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel27)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        RefundsPanelLayout.setVerticalGroup(
            RefundsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RefundsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(RefundsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        InvoiceListPanel.setBackground(new java.awt.Color(51, 51, 51));
        InvoiceListPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        InvoiceListPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                InvoiceListPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                InvoiceListPanelMouseExited(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("INVOICE LIST");

        pictureBox9.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout InvoiceListPanelLayout = new javax.swing.GroupLayout(InvoiceListPanel);
        InvoiceListPanel.setLayout(InvoiceListPanelLayout);
        InvoiceListPanelLayout.setHorizontalGroup(
            InvoiceListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InvoiceListPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox9, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel28)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        InvoiceListPanelLayout.setVerticalGroup(
            InvoiceListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, InvoiceListPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(InvoiceListPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
                .addContainerGap())
        );

        DailySalesPanel.setBackground(new java.awt.Color(51, 51, 51));
        DailySalesPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DailySalesPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DailySalesPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DailySalesPanelMouseExited(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("DAILY SALES");

        pictureBox10.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout DailySalesPanelLayout = new javax.swing.GroupLayout(DailySalesPanel);
        DailySalesPanel.setLayout(DailySalesPanelLayout);
        DailySalesPanelLayout.setHorizontalGroup(
            DailySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DailySalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox10, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel29)
                .addContainerGap(754, Short.MAX_VALUE))
        );
        DailySalesPanelLayout.setVerticalGroup(
            DailySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DailySalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DailySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        HourlySalesPanel.setBackground(new java.awt.Color(51, 51, 51));
        HourlySalesPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        HourlySalesPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                HourlySalesPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                HourlySalesPanelMouseExited(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("HOURLY SALES");

        pictureBox11.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout HourlySalesPanelLayout = new javax.swing.GroupLayout(HourlySalesPanel);
        HourlySalesPanel.setLayout(HourlySalesPanelLayout);
        HourlySalesPanelLayout.setHorizontalGroup(
            HourlySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HourlySalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox11, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel30)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        HourlySalesPanelLayout.setVerticalGroup(
            HourlySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HourlySalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(HourlySalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel30, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        ProfitMarginPanel.setBackground(new java.awt.Color(51, 51, 51));
        ProfitMarginPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ProfitMarginPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProfitMarginPanelMouseClicked(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel31.setText("PROFIT & MARGIN");

        pictureBox12.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout ProfitMarginPanelLayout = new javax.swing.GroupLayout(ProfitMarginPanel);
        ProfitMarginPanel.setLayout(ProfitMarginPanelLayout);
        ProfitMarginPanelLayout.setHorizontalGroup(
            ProfitMarginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfitMarginPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox12, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel31)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ProfitMarginPanelLayout.setVerticalGroup(
            ProfitMarginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProfitMarginPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ProfitMarginPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        UnpaidSalesPanel.setBackground(new java.awt.Color(51, 51, 51));
        UnpaidSalesPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        UnpaidSalesPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                UnpaidSalesPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                UnpaidSalesPanelMouseExited(evt);
            }
        });

        jLabel32.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel32.setText("UNPAID SALES");

        pictureBox13.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout UnpaidSalesPanelLayout = new javax.swing.GroupLayout(UnpaidSalesPanel);
        UnpaidSalesPanel.setLayout(UnpaidSalesPanelLayout);
        UnpaidSalesPanelLayout.setHorizontalGroup(
            UnpaidSalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(UnpaidSalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox13, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel32)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        UnpaidSalesPanelLayout.setVerticalGroup(
            UnpaidSalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, UnpaidSalesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(UnpaidSalesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        VoidedItemsPanel.setBackground(new java.awt.Color(51, 51, 51));
        VoidedItemsPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        VoidedItemsPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                VoidedItemsPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                VoidedItemsPanelMouseExited(evt);
            }
        });

        jLabel33.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setText("VOIDED ITEMS");

        pictureBox14.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout VoidedItemsPanelLayout = new javax.swing.GroupLayout(VoidedItemsPanel);
        VoidedItemsPanel.setLayout(VoidedItemsPanelLayout);
        VoidedItemsPanelLayout.setHorizontalGroup(
            VoidedItemsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VoidedItemsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox14, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel33)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        VoidedItemsPanelLayout.setVerticalGroup(
            VoidedItemsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VoidedItemsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(VoidedItemsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        StockMovementPanel.setBackground(new java.awt.Color(51, 51, 51));
        StockMovementPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        StockMovementPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                StockMovementPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                StockMovementPanelMouseExited(evt);
            }
        });

        jLabel34.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel34.setText("STOCK MOVEMENT");

        pictureBox15.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout StockMovementPanelLayout = new javax.swing.GroupLayout(StockMovementPanel);
        StockMovementPanel.setLayout(StockMovementPanelLayout);
        StockMovementPanelLayout.setHorizontalGroup(
            StockMovementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StockMovementPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox15, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel34)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        StockMovementPanelLayout.setVerticalGroup(
            StockMovementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, StockMovementPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(StockMovementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel35.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("PURCHASE");

        jSeparator4.setForeground(new java.awt.Color(255, 255, 255));

        PurchaseProducts.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseProducts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseProductsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseProductsMouseExited(evt);
            }
        });

        jLabel36.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setText("PRODUCTS");

        pictureBox16.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseProductsLayout = new javax.swing.GroupLayout(PurchaseProducts);
        PurchaseProducts.setLayout(PurchaseProductsLayout);
        PurchaseProductsLayout.setHorizontalGroup(
            PurchaseProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox16, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel36)
                .addContainerGap(746, Short.MAX_VALUE))
        );
        PurchaseProductsLayout.setVerticalGroup(
            PurchaseProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        PurchaseSuppliers.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseSuppliers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseSuppliers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PurchaseSuppliersMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseSuppliersMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseSuppliersMouseExited(evt);
            }
        });

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setText("SUPPLIERS");

        pictureBox17.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseSuppliersLayout = new javax.swing.GroupLayout(PurchaseSuppliers);
        PurchaseSuppliers.setLayout(PurchaseSuppliersLayout);
        PurchaseSuppliersLayout.setHorizontalGroup(
            PurchaseSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseSuppliersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox17, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel37)
                .addContainerGap(764, Short.MAX_VALUE))
        );
        PurchaseSuppliersLayout.setVerticalGroup(
            PurchaseSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseSuppliersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        PurchaseUnpaidPurchase.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseUnpaidPurchase.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseUnpaidPurchase.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseUnpaidPurchaseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseUnpaidPurchaseMouseExited(evt);
            }
        });

        jLabel38.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel38.setText("UPAID PURCHASE");

        pictureBox18.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseUnpaidPurchaseLayout = new javax.swing.GroupLayout(PurchaseUnpaidPurchase);
        PurchaseUnpaidPurchase.setLayout(PurchaseUnpaidPurchaseLayout);
        PurchaseUnpaidPurchaseLayout.setHorizontalGroup(
            PurchaseUnpaidPurchaseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseUnpaidPurchaseLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox18, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel38)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PurchaseUnpaidPurchaseLayout.setVerticalGroup(
            PurchaseUnpaidPurchaseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseUnpaidPurchaseLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseUnpaidPurchaseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        PurchaseInvoiceList.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseInvoiceList.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseInvoiceList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseInvoiceListMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseInvoiceListMouseExited(evt);
            }
        });

        jLabel39.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel39.setText("PURCHASE INVOICE LIST");

        pictureBox19.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseInvoiceListLayout = new javax.swing.GroupLayout(PurchaseInvoiceList);
        PurchaseInvoiceList.setLayout(PurchaseInvoiceListLayout);
        PurchaseInvoiceListLayout.setHorizontalGroup(
            PurchaseInvoiceListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseInvoiceListLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox19, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel39)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PurchaseInvoiceListLayout.setVerticalGroup(
            PurchaseInvoiceListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseInvoiceListLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseInvoiceListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        PurchaseTaxRates.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseTaxRates.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseTaxRates.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseTaxRatesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseTaxRatesMouseExited(evt);
            }
        });

        jLabel40.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel40.setText("TAX RATES");

        pictureBox20.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseTaxRatesLayout = new javax.swing.GroupLayout(PurchaseTaxRates);
        PurchaseTaxRates.setLayout(PurchaseTaxRatesLayout);
        PurchaseTaxRatesLayout.setHorizontalGroup(
            PurchaseTaxRatesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseTaxRatesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox20, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel40)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PurchaseTaxRatesLayout.setVerticalGroup(
            PurchaseTaxRatesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseTaxRatesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseTaxRatesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel40, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        PurchaseExpirationDate.setBackground(new java.awt.Color(51, 51, 51));
        PurchaseExpirationDate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PurchaseExpirationDate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PurchaseExpirationDateMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PurchaseExpirationDateMouseExited(evt);
            }
        });

        jLabel41.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel41.setText("EXPIRATION DATE");

        pictureBox21.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout PurchaseExpirationDateLayout = new javax.swing.GroupLayout(PurchaseExpirationDate);
        PurchaseExpirationDate.setLayout(PurchaseExpirationDateLayout);
        PurchaseExpirationDateLayout.setHorizontalGroup(
            PurchaseExpirationDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PurchaseExpirationDateLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox21, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel41)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PurchaseExpirationDateLayout.setVerticalGroup(
            PurchaseExpirationDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PurchaseExpirationDateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PurchaseExpirationDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        jSeparator5.setForeground(new java.awt.Color(255, 255, 255));

        jLabel42.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("STOCK RETURN");

        StockReturnProducts.setBackground(new java.awt.Color(51, 51, 51));
        StockReturnProducts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        StockReturnProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                StockReturnProductsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                StockReturnProductsMouseExited(evt);
            }
        });

        jLabel43.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel43.setText("PRODUCTS");

        pictureBox22.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout StockReturnProductsLayout = new javax.swing.GroupLayout(StockReturnProducts);
        StockReturnProducts.setLayout(StockReturnProductsLayout);
        StockReturnProductsLayout.setHorizontalGroup(
            StockReturnProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StockReturnProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox22, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel43)
                .addContainerGap(746, Short.MAX_VALUE))
        );
        StockReturnProductsLayout.setVerticalGroup(
            StockReturnProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, StockReturnProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(StockReturnProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel43, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel44.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("LOSS & DAMAGE");

        jSeparator6.setForeground(new java.awt.Color(255, 255, 255));

        LossDamageProducts.setBackground(new java.awt.Color(51, 51, 51));
        LossDamageProducts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LossDamageProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LossDamageProductsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LossDamageProductsMouseExited(evt);
            }
        });

        jLabel45.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel45.setText("PRODUCTS");

        pictureBox23.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout LossDamageProductsLayout = new javax.swing.GroupLayout(LossDamageProducts);
        LossDamageProducts.setLayout(LossDamageProductsLayout);
        LossDamageProductsLayout.setHorizontalGroup(
            LossDamageProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LossDamageProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox23, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel45)
                .addContainerGap(746, Short.MAX_VALUE))
        );
        LossDamageProductsLayout.setVerticalGroup(
            LossDamageProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, LossDamageProductsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(LossDamageProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel46.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(255, 255, 255));
        jLabel46.setText("FINANCE");

        jSeparator7.setForeground(new java.awt.Color(255, 255, 255));

        FinanceTransactionHistory.setBackground(new java.awt.Color(51, 51, 51));
        FinanceTransactionHistory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        FinanceTransactionHistory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                FinanceTransactionHistoryMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                FinanceTransactionHistoryMouseExited(evt);
            }
        });

        jLabel47.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel47.setText("TRANSACTION HISTORY");

        pictureBox24.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout FinanceTransactionHistoryLayout = new javax.swing.GroupLayout(FinanceTransactionHistory);
        FinanceTransactionHistory.setLayout(FinanceTransactionHistoryLayout);
        FinanceTransactionHistoryLayout.setHorizontalGroup(
            FinanceTransactionHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FinanceTransactionHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox24, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel47)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        FinanceTransactionHistoryLayout.setVerticalGroup(
            FinanceTransactionHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FinanceTransactionHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FinanceTransactionHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel48.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setText("STOCK CONTROL");

        jSeparator8.setForeground(new java.awt.Color(255, 255, 255));

        StockControlRecordPL.setBackground(new java.awt.Color(51, 51, 51));
        StockControlRecordPL.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        StockControlRecordPL.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                StockControlRecordPLMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                StockControlRecordPLMouseExited(evt);
            }
        });

        jLabel49.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(255, 255, 255));
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel49.setText("REORDER PRODUCT LIST");

        pictureBox25.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout StockControlRecordPLLayout = new javax.swing.GroupLayout(StockControlRecordPL);
        StockControlRecordPL.setLayout(StockControlRecordPLLayout);
        StockControlRecordPLLayout.setHorizontalGroup(
            StockControlRecordPLLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StockControlRecordPLLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox25, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel49)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        StockControlRecordPLLayout.setVerticalGroup(
            StockControlRecordPLLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, StockControlRecordPLLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(StockControlRecordPLLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel49, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        StockControlLSW.setBackground(new java.awt.Color(51, 51, 51));
        StockControlLSW.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        StockControlLSW.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                StockControlLSWMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                StockControlLSWMouseExited(evt);
            }
        });

        jLabel50.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(255, 255, 255));
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel50.setText("LOW STOCK WARNING");

        pictureBox26.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-document-28.png"))); // NOI18N

        javax.swing.GroupLayout StockControlLSWLayout = new javax.swing.GroupLayout(StockControlLSW);
        StockControlLSW.setLayout(StockControlLSWLayout);
        StockControlLSWLayout.setHorizontalGroup(
            StockControlLSWLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StockControlLSWLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pictureBox26, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel50)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        StockControlLSWLayout.setVerticalGroup(
            StockControlLSWLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, StockControlLSWLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(StockControlLSWLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pictureBox26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel50, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(StockControlLSW, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(StockControlRecordPL, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel48)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator8, javax.swing.GroupLayout.DEFAULT_SIZE, 753, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(PurchaseExpirationDate, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PurchaseInvoiceList, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PurchaseProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel35)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jSeparator4))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel20)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jSeparator3))
                                .addComponent(StockMovementPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(VoidedItemsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(UnpaidSalesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ProfitMarginPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(HourlySalesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DailySalesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(InvoiceListPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(RefundsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ProductPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(CustomerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(UsersPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ItemListPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PurchaseSuppliers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PurchaseUnpaidPurchase, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PurchaseTaxRates, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel42)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jSeparator5)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel44)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jSeparator6))
                                .addComponent(StockReturnProducts, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(FinanceTransactionHistory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel46)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jSeparator7))
                                .addComponent(LossDamageProducts, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(42, 42, 42))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20))
                .addGap(18, 18, 18)
                .addComponent(ProductPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CustomerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UsersPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ItemListPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(RefundsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(InvoiceListPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DailySalesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(HourlySalesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ProfitMarginPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UnpaidSalesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(VoidedItemsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(StockMovementPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel35))
                .addGap(18, 18, 18)
                .addComponent(PurchaseProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PurchaseSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PurchaseUnpaidPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PurchaseInvoiceList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PurchaseTaxRates, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PurchaseExpirationDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42))
                .addGap(18, 18, 18)
                .addComponent(StockReturnProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel44))
                .addGap(18, 18, 18)
                .addComponent(LossDamageProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator7, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46))
                .addGap(18, 18, 18)
                .addComponent(FinanceTransactionHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel48)
                    .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(StockControlRecordPL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(StockControlLSW, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 890, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 88, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(654, 654, 654))
        );

        jScrollPane1.setViewportView(jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        getSelectedDetails(code);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void CustomerPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CustomerPanelMouseEntered
        CustomerPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_CustomerPanelMouseEntered

    private void CustomerPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CustomerPanelMouseExited
        CustomerPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_CustomerPanelMouseExited

    private void UsersPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsersPanelMouseEntered
        UsersPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_UsersPanelMouseEntered

    private void UsersPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsersPanelMouseExited
        UsersPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_UsersPanelMouseExited

    private void ItemListPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ItemListPanelMouseEntered
        ItemListPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_ItemListPanelMouseEntered

    private void ItemListPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ItemListPanelMouseExited
        ItemListPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_ItemListPanelMouseExited

    private void RefundsPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RefundsPanelMouseEntered
        RefundsPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_RefundsPanelMouseEntered

    private void RefundsPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RefundsPanelMouseExited
        RefundsPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_RefundsPanelMouseExited

    private void InvoiceListPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InvoiceListPanelMouseEntered
        InvoiceListPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_InvoiceListPanelMouseEntered

    private void InvoiceListPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InvoiceListPanelMouseExited
        InvoiceListPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_InvoiceListPanelMouseExited

    private void DailySalesPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DailySalesPanelMouseEntered
        DailySalesPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_DailySalesPanelMouseEntered

    private void DailySalesPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DailySalesPanelMouseExited
        DailySalesPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_DailySalesPanelMouseExited

    private void HourlySalesPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HourlySalesPanelMouseEntered
        HourlySalesPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_HourlySalesPanelMouseEntered

    private void HourlySalesPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HourlySalesPanelMouseExited
        HourlySalesPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_HourlySalesPanelMouseExited

    private void UnpaidSalesPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UnpaidSalesPanelMouseEntered
        UnpaidSalesPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_UnpaidSalesPanelMouseEntered

    private void UnpaidSalesPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UnpaidSalesPanelMouseExited
        UnpaidSalesPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_UnpaidSalesPanelMouseExited

    private void VoidedItemsPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VoidedItemsPanelMouseEntered
        VoidedItemsPanel.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_VoidedItemsPanelMouseEntered

    private void VoidedItemsPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VoidedItemsPanelMouseExited
        VoidedItemsPanel.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_VoidedItemsPanelMouseExited

    private void StockMovementPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockMovementPanelMouseEntered
        StockControlLSW.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_StockMovementPanelMouseEntered

    private void StockMovementPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockMovementPanelMouseExited
        StockControlLSW.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_StockMovementPanelMouseExited

    private void PurchaseProductsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseProductsMouseEntered
        PurchaseProducts.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseProductsMouseEntered

    private void PurchaseProductsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseProductsMouseExited
        PurchaseProducts.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseProductsMouseExited

    private void PurchaseSuppliersMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseSuppliersMouseEntered
        PurchaseSuppliers.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseSuppliersMouseEntered

    private void PurchaseSuppliersMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseSuppliersMouseExited
        PurchaseSuppliers.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseSuppliersMouseExited

    private void PurchaseUnpaidPurchaseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseUnpaidPurchaseMouseEntered
        PurchaseUnpaidPurchase.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseUnpaidPurchaseMouseEntered

    private void PurchaseUnpaidPurchaseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseUnpaidPurchaseMouseExited
        PurchaseUnpaidPurchase.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseUnpaidPurchaseMouseExited

    private void PurchaseInvoiceListMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseInvoiceListMouseEntered
        PurchaseInvoiceList.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseInvoiceListMouseEntered

    private void PurchaseInvoiceListMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseInvoiceListMouseExited
        PurchaseInvoiceList.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseInvoiceListMouseExited

    private void PurchaseTaxRatesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseTaxRatesMouseEntered
        PurchaseTaxRates.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseTaxRatesMouseEntered

    private void PurchaseTaxRatesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseTaxRatesMouseExited
        PurchaseTaxRates.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseTaxRatesMouseExited

    private void PurchaseExpirationDateMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseExpirationDateMouseEntered
        PurchaseExpirationDate.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_PurchaseExpirationDateMouseEntered

    private void PurchaseExpirationDateMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseExpirationDateMouseExited
        PurchaseExpirationDate.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_PurchaseExpirationDateMouseExited

    private void StockReturnProductsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockReturnProductsMouseEntered
        StockReturnProducts.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_StockReturnProductsMouseEntered

    private void StockReturnProductsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockReturnProductsMouseExited
        StockReturnProducts.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_StockReturnProductsMouseExited

    private void LossDamageProductsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LossDamageProductsMouseEntered
        LossDamageProducts.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_LossDamageProductsMouseEntered

    private void LossDamageProductsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LossDamageProductsMouseExited
        LossDamageProducts.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_LossDamageProductsMouseExited

    private void FinanceTransactionHistoryMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FinanceTransactionHistoryMouseEntered
        FinanceTransactionHistory.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_FinanceTransactionHistoryMouseEntered

    private void FinanceTransactionHistoryMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FinanceTransactionHistoryMouseExited
        FinanceTransactionHistory.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_FinanceTransactionHistoryMouseExited

    private void StockControlRecordPLMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockControlRecordPLMouseEntered
        StockControlRecordPL.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_StockControlRecordPLMouseEntered

    private void StockControlRecordPLMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockControlRecordPLMouseExited
        StockControlRecordPL.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_StockControlRecordPLMouseExited

    private void StockControlLSWMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockControlLSWMouseEntered
        StockControlLSW.setBackground(new Color(72, 143, 254));
    }//GEN-LAST:event_StockControlLSWMouseEntered

    private void StockControlLSWMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StockControlLSWMouseExited
        StockControlLSW.setBackground(new Color(51, 51, 51));
    }//GEN-LAST:event_StockControlLSWMouseExited

    private void ProductPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProductPanelMouseClicked

        ProductPanel.setBackground(new Color(72, 143, 254));
        ProfitMarginPanel.setBackground(new Color(51, 51, 51));

        jComboBox1.setEnabled(true);
        jComboBox2.setEnabled(true);
        jComboBox3.setEnabled(true);
        jComboBox4.setEnabled(true);
        jComboBox5.setEnabled(true);
        jPanel4.setBackground(new Color(51, 51, 51));
        jTextField1.setEditable(true);

        code = 890;
    }//GEN-LAST:event_ProductPanelMouseClicked

    private void jComboBox4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox4ItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int selectedProductGroup = jComboBox4.getSelectedIndex();

            if (selectedProductGroup < 0 || selectedProductGroup >= jComboBox4.getItemCount()) {
                jComboBox5.setModel(new DefaultComboBoxModel<>());
                return;
            }

            Object selectedItem = jComboBox4.getSelectedItem();
            Integer groupProductId = null;

            if (selectedItem != null) {
                groupProductId = Groups.get(selectedItem);
            }

            if (groupProductId != 0) {
                GroupProduct groupProduct = (GroupProduct) session.get(GroupProduct.class, groupProductId);

                if (groupProduct != null) {
                    loadProducts(groupProduct);
                } else {

                    jComboBox5.setModel(new DefaultComboBoxModel<>(new String[]{"Group not found"}));
                }
            } else {

                jComboBox5.setModel(new DefaultComboBoxModel<>(new String[]{"Select a valid group"}));
            }
        }
    }//GEN-LAST:event_jComboBox4ItemStateChanged

    private void ProfitMarginPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProfitMarginPanelMouseClicked

        ProfitMarginPanel.setBackground(new Color(72, 143, 254));
        ProductPanel.setBackground(new Color(51, 51, 51));

        jComboBox1.setEnabled(true);
        jComboBox2.setEnabled(true);
        jComboBox3.setEnabled(true);
        jComboBox4.setEnabled(true);
        jComboBox5.setEnabled(true);
        jPanel4.setBackground(new Color(51, 51, 51));
        jTextField1.setEditable(true);

        code = 900;
    }//GEN-LAST:event_ProfitMarginPanelMouseClicked

    private void PurchaseSuppliersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PurchaseSuppliersMouseClicked
        PurchaseSuppliers.setBackground(new Color(72, 143, 254));
        ProductPanel.setBackground(new Color(51, 51, 51));

        jComboBox1.setEnabled(true);
        jComboBox2.setEnabled(true);
        jComboBox3.setEnabled(true);
        jComboBox4.setEnabled(true);
        jComboBox5.setEnabled(true);
        jPanel4.setBackground(new Color(51, 51, 51));
        jTextField1.setEditable(true);

        code = 920;
    }//GEN-LAST:event_PurchaseSuppliersMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel CustomerPanel;
    private javax.swing.JPanel DailySalesPanel;
    private javax.swing.JPanel FinanceTransactionHistory;
    private javax.swing.JPanel HourlySalesPanel;
    private javax.swing.JPanel InvoiceListPanel;
    private javax.swing.JPanel ItemListPanel;
    private javax.swing.JPanel LossDamageProducts;
    private javax.swing.JPanel ProductPanel;
    private javax.swing.JPanel ProfitMarginPanel;
    private javax.swing.JPanel PurchaseExpirationDate;
    private javax.swing.JPanel PurchaseInvoiceList;
    private javax.swing.JPanel PurchaseProducts;
    private javax.swing.JPanel PurchaseSuppliers;
    private javax.swing.JPanel PurchaseTaxRates;
    private javax.swing.JPanel PurchaseUnpaidPurchase;
    private javax.swing.JPanel RefundsPanel;
    private javax.swing.JPanel StockControlLSW;
    private javax.swing.JPanel StockControlRecordPL;
    private javax.swing.JPanel StockMovementPanel;
    private javax.swing.JPanel StockReturnProducts;
    private javax.swing.JPanel UnpaidSalesPanel;
    private javax.swing.JPanel UsersPanel;
    private javax.swing.JPanel VoidedItemsPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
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
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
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
    private model.CustomeComponanets.PictureBox pictureBox23;
    private model.CustomeComponanets.PictureBox pictureBox24;
    private model.CustomeComponanets.PictureBox pictureBox25;
    private model.CustomeComponanets.PictureBox pictureBox26;
    private model.CustomeComponanets.PictureBox pictureBox3;
    private model.CustomeComponanets.PictureBox pictureBox4;
    private model.CustomeComponanets.PictureBox pictureBox7;
    private model.CustomeComponanets.PictureBox pictureBox8;
    private model.CustomeComponanets.PictureBox pictureBox9;
    // End of variables declaration//GEN-END:variables
}
