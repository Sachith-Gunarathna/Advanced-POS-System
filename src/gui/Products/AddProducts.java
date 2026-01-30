package gui.Products;

import hibernate.ActiveStatus;
import hibernate.GroupProduct;
import hibernate.HibernateUtil;
import hibernate.Product;
import hibernate.ProductHasTax;
import hibernate.StockControl;
import hibernate.Tax;
import hibernate.User;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.hibernate.Query;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.Document;
import model.CustomeComponanets.ComboBoxSuggestion;
import model.CustomeComponanets.PictureBox;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import raven.toast.Notifications;

public class AddProducts extends javax.swing.JFrame {

    private Session session;
    public int groupId;

    private int PID;
    private int NEWPID;

    private ComboBoxSuggestion<String>[] combos;
    private Map<String, Integer> Taxes = new HashMap<>();
    private Map<String, Integer> Suppliers = new HashMap<>();
    private PictureBox[] ATBPBoxes;
    private PictureBox[] RTBPBoxes;
    private int cc = 0;

    private boolean updatingUI = false;

    private double cost;
    private int markUp;
    private double sellPrice;

    private int reOrderPoint;
    private int prefrredQty;
    private int LSWQ;
    private StockControl SCC;
    private int Qty;

    private static final String YES = "YES";

    public AddProducts() {
        initComponents();
        session = HibernateUtil.getSessionFactory().openSession();

        ResetComponants();
    }

    private void ResetComponants() {
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextArea1.setText("");

        toggleSwitch4.isOn();
        DQS.isOn();
        toggleSwitch1.isOn();
        PIT.isOn();
        PCA.isOn();

        jScrollPane2.getVerticalScrollBar().setUnitIncrement(30);

        combos = new ComboBoxSuggestion[]{
            TaxCombo1, TaxCombo2, TaxCombo3, TaxCombo4, TaxCombo5, TaxCombo6, TaxCombo7, TaxCombo8, TaxCombo9, TaxCombo10
        };

        ATBPBoxes = new PictureBox[]{
            ATB1, ATB2, ATB3, ATB4, ATB5, ATB6, ATB7, ATB8, ATB9, ATB10
        };

        RTBPBoxes = new PictureBox[]{
            RTB1, RTB2, RTB3, RTB4, RTB5, RTB6, RTB7, RTB8, RTB9, RTB10
        };

        loadTaxes();
        loadSuppliers();

        for (int x = 0; x < combos.length; x++) {
            if (combos[x] != null) {
                ATBPBoxes[x].setVisible(false);
                ATBPBoxes[x].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        loadNextTaxBox();

                    }

                });
                RTBPBoxes[x].setVisible(false);
                RTBPBoxes[x].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        removeNextTaxBox();
                    }

                });
                combos[x].setVisible(false);
            }

        }

        setupPriceListner();

    }

    private void loadTaxes() {

        Taxes.clear();

        Criteria ctr1 = session.createCriteria(Tax.class);
        List<Tax> taxesList = ctr1.list();

        Vector<String> taxNames = new Vector<>();
        taxNames.add("SELECT TAX");

        if (taxesList != null || !taxesList.isEmpty()) {
            for (Tax tax : taxesList) {
                String taxName = tax.getName();
                taxNames.add(taxName);
                Taxes.put(taxName, tax.getId());
            }

        } else {
            Notifications.getInstance().show(Notifications.Type.INFO, "No taxes available");
            return;
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(taxNames);

        for (int i = 0; i < combos.length; i++) {
            if (combos[i] != null) {
                combos[i].setModel(model);
                combos[i].setForeground(Color.WHITE);
            }
        }

    }

    public void loadAPD(int id) {

        Criteria ctr1 = session.createCriteria(Product.class);
        ctr1.add(Restrictions.eq("id", id));

        PID = id;

        Product p = (Product) ctr1.uniqueResult();
        if (p != null) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Product not found!");

            jTextField2.setText(p.getName());
            jTextField3.setText(p.getCode());
            jTextField4.setText(p.getBarcode());
            jTextField5.setText(String.valueOf(p.getUom()));
            jTextArea1.setText(p.getDescription());
            Cost.setText(String.valueOf(p.getCost()));
            Markup.setText(String.valueOf(p.getMarkup()));
            SalePrice.setText(String.valueOf(p.getSale_price()));
            groupId = p.getGroup_product().getId();

            toggleSwitch1.setSelected("1".equals(String.valueOf(p.getActive_status().getId())));

            DQS.setSelected(YES.equals(String.valueOf(p.getDefault_qty())));

            PIT.setSelected(YES.equals(String.valueOf(p.getInclude_tax())));
            PCA.setSelected(YES.equals(String.valueOf(p.getChangable_price())));
        }

        Criteria ctr2 = session.createCriteria(ProductHasTax.class);
        ctr2.add(Restrictions.eq("product_id.id", id));
        List<ProductHasTax> productHasTaxList = ctr2.list();
        if (productHasTaxList != null && !productHasTaxList.isEmpty()) {
            loadNextTaxBox();
            for (int i = 0; i < ctr2.list().size(); i++) {
                if (combos[i] != null && combos[i].isVisible()) {
                    for (ProductHasTax taxes : productHasTaxList) {
                        String taxName = String.valueOf(taxes.getTax_id().getName());
                        combos[i].setSelectedItem(taxName);
                    }

                }
            }
        }

        Criteria ctr3 = session.createCriteria(StockControl.class);
        ctr3.add(Restrictions.eq("product_id.id", id));

        StockControl SC = (StockControl) ctr3.uniqueResult();

        if (SC != null) {

            String userName = SC.getUser_id().getFullname();
            comboBoxSuggestion2.setSelectedItem(userName);

            jTextField9.setText(String.valueOf(SC.getReorder_point()));
            jTextField10.setText(String.valueOf(SC.getPreferred_qty()));

            if (SC.getLow_stock_warning_qty() != 0) {
                toggleSwitch4.setSelected(true);

                jLabel45.setForeground(new Color(255, 255, 255));
                jTextField12.setForeground(new Color(255, 255, 255));
                jTextField12.setEnabled(true);
                jLabel44.setForeground(new Color(255, 255, 255));

                jTextField12.setText(String.valueOf(SC.getLow_stock_warning_qty()));

            }

        }

    }

    private void loadSuppliers() {

        Criteria ctr1 = session.createCriteria(User.class);
        ctr1.add(Restrictions.eq("role.id", 4));
        ctr1.add(Restrictions.eq("active_status.id", 1));

        List<User> suppliersList = ctr1.list();

        Vector<String> supplier = new Vector<>();
        supplier.add("SELECT SUPPLIER");

        if (suppliersList != null && !suppliersList.isEmpty()) {
            for (User user : suppliersList) {
                String name = user.getFullname();
                supplier.add(name);
                Suppliers.put(name, user.getId());
            }
        } else {
            Notifications.getInstance().show(Notifications.Type.INFO, "No supplliers available");
            return;
        }

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(supplier);
        comboBoxSuggestion2.setModel(model);

    }

    private void loadNextTaxBox() {
        if (cc < 10) {
            if (combos[cc] != null) {
                ATBPBoxes[cc].setVisible(true);
                RTBPBoxes[cc].setVisible(true);
                combos[cc].setVisible(true);
                jButton5.setVisible(false);
            }
            cc++;
        }
    }

    private void removeNextTaxBox() {
        if (cc > 0) {
            cc--;
            if (combos[cc] != null) {
                ATBPBoxes[cc].setVisible(false);
                RTBPBoxes[cc].setVisible(false);
                combos[cc].setVisible(false);
            }
        }

        if (cc == 0) {
            jButton5.setVisible(true);
        }
    }

    private void setupPriceListner() {

        DocumentListener listner = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                calculateSalePrice(e.getDocument());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                calculateSalePrice(e.getDocument());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                calculateSalePrice(e.getDocument());
            }
        };

        Markup.getDocument().addDocumentListener(listner);
        Cost.getDocument().addDocumentListener(listner);
        SalePrice.getDocument().addDocumentListener(listner);

    }

    private void calculateSalePrice(Document sourceDocument) {

        if (updatingUI) {
            return;
        }

        SwingUtilities.invokeLater(() -> {

            updatingUI = true;

            try {

                String costText = Cost.getText().trim();
                String markupText = Markup.getText().trim();
                String salePriceText = SalePrice.getText().trim();

                double costValue = Util.praseDoubleSafe(costText);
                double markupValue = Util.praseDoubleSafe(markupText);
                double salePriceValue = Util.praseDoubleSafe(salePriceText);

                boolean costModified = sourceDocument == Cost.getDocument();
                boolean markupModified = sourceDocument == Markup.getDocument();
                boolean salePriceModified = sourceDocument == SalePrice.getDocument();

                if ((costModified || markupModified) && costValue > 0 && markupValue >= 0) {
                    double calculatePrice = costValue + (costValue * markupValue / 100.0);
                    SalePrice.setText(String.format("%.2f", calculatePrice));
                    cost = costValue;
                    markUp = (int) Math.round(markupValue);
                    sellPrice = calculatePrice;

                } else if (salePriceModified && costValue > 0 && salePriceValue >= 0) {

                    double markupPercentage = ((salePriceValue - costValue) / costValue) * 100.0;
                    Markup.setText(String.format("%.2f%%", markupPercentage));
                    markUp = (int) Math.round(markupPercentage);

                }

            } catch (Exception e) {

            } finally {
                updatingUI = false;
            }
        });

    }

    private boolean validateProductData(String name, String code, String barCode, String UOM) {
        if (name.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter product name!");
            return false;
        }

        if (code.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter product code!");
            return false;
        }
        Criteria nameCheck = session.createCriteria(Product.class);
        nameCheck.add(Restrictions.eq("name", name));

        if (PID > 0) {
            nameCheck.add(Restrictions.ne("id", PID));
        }

        if (nameCheck.uniqueResult() != null) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Product name already exists!");
            return false;
        }

        if (barCode.isEmpty()) {
            Notifications.getInstance().show(Notifications.Type.WARNING, "Please enter product barcode!");
            return false;
        }

        Criteria codeCheck = session.createCriteria(Product.class);
        codeCheck.add(Restrictions.eq("code", code));

        if (PID > 0) {
            codeCheck.add(Restrictions.ne("id", PID));
        } else if (codeCheck.uniqueResult() != null) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Product code already exists!");
            return false;
        }

        Criteria barcodeCheck = session.createCriteria(Product.class);
        barcodeCheck.add(Restrictions.eq("barcode", barCode));
        barcodeCheck.setProjection(Projections.rowCount());

        Long count2 = (Long) barcodeCheck.uniqueResult();

        if (PID > 0) {
            barcodeCheck.add(Restrictions.eq("id", PID));
        } else if (count2 == 1) {
            Notifications.getInstance().show(Notifications.Type.INFO, "Product barcode already exists!");
            return false;
        }

        if (!UOM.isEmpty() && !UOM.equals(0)) {
            if (!Util.isInteger(UOM)) {
                Notifications.getInstance().show(Notifications.Type.WARNING, "Unit of measurment must have integer value!");
                return false;
            }

        } else {
            UOM = "0";
        }

        return true;
    }

    private Product saveOrUpdateProductData(String name, String code, String barCode, String UOM, String description, String active_status, double cost, int markUp, double sellPrice, Product.Include_tax include_tax, Product.Changable_price price_change_allowed, Product.Default_qty default_qty) {

        Product product;

        if (PID > 0) {
            product = (Product) session.get(Product.class, PID);
            product.setUpdated_at(new Date());
        } else {
            product = new Product();
            product.setCreated_at(new Date());
            product.setUpdated_at(new Date());
        }

        product.setName(name);
        product.setCode(code);
        product.setBarcode(barCode);
        product.setUom(Integer.parseInt(UOM));
        product.setDescription(description.isEmpty() ? "N/A" : description);
        product.setInclude_tax(include_tax);
        product.setChangable_price(price_change_allowed);
        product.setDefault_qty(default_qty);

        GroupProduct GPID = (GroupProduct) session.get(GroupProduct.class, groupId);
        product.setGroup_product(GPID);

        ActiveStatus ASID = (ActiveStatus) session.get(ActiveStatus.class, Integer.parseInt(active_status));
        product.setActive_status(ASID);

        product.setCost(cost);
        product.setMarkup(markUp);
        product.setSale_price(sellPrice);

        if (PID > 0) {
            session.update(product);
        } else {
            session.save(product);
            NEWPID = product.getId();
        }

        return product;
    }

    private void saveProductTaxes(Product product) {
        if (PID > 0) {
            Query deleteQuery = (Query) session.createQuery("DELETE FROM ProductHasTax WHERE product_id.id = :product_id");
            deleteQuery.setParameter("product_id", product.getId());
            deleteQuery.executeUpdate();
        }

        for (int i = 0; i < combos.length; i++) {
            if (combos[i] != null && combos[i].isVisible()) {
                String selectedTax = (String) combos[i].getSelectedItem();

                if (selectedTax != null && !selectedTax.equals("SELECT TAX")) {
                    int taxId = Taxes.get(selectedTax);
                    if (taxId != 0) {
                        Tax tax = (Tax) session.get(Tax.class, taxId);
                        if (tax != null) {
                            ProductHasTax PHT = new ProductHasTax();
                            PHT.setProduct_id(product);
                            PHT.setTax_id(tax);
                            PHT.setAdded_at(new Date());

                            session.save(PHT);
                        }
                    }
                }
            }
        }

    }

    private void saveSKCData(Product product) {

        StockControl stockControl;

        if (PID > 0) {
            Criteria ctr1 = session.createCriteria(StockControl.class);
            ctr1.add(Restrictions.eq("product_id.id", product.getId()));
            stockControl = (StockControl) ctr1.uniqueResult();
            SCC = (StockControl) ctr1.uniqueResult();

            if (SCC == null) {
                stockControl = new StockControl();
                stockControl.setCreated_at(new Date());
                stockControl.setUpdated_at(new Date());
            } else {
                stockControl.setUpdated_at(new Date());
            }

        } else {
            stockControl = new StockControl();
            stockControl.setCreated_at(new Date());
            stockControl.setUpdated_at(new Date());
        }

        String reorderPoinText = jTextField9.getText().trim();
        String preferredQtyText = jTextField10.getText().trim();
        String selectedSupplier = (String) comboBoxSuggestion2.getSelectedItem();
        String LSWQText = jTextField12.getText().trim();

        reOrderPoint = reorderPoinText.isEmpty() ? 0 : Integer.parseInt(reorderPoinText);
        prefrredQty = preferredQtyText.isEmpty() ? 0 : Integer.parseInt(preferredQtyText);
        LSWQ = LSWQText.isEmpty() ? 0 : Integer.parseInt(LSWQText);

        if (stockControl.getQty() <= 0) {
            Qty = prefrredQty;
        } else {
            Qty = stockControl.getQty() + prefrredQty;
        }

        stockControl.setReorder_point(reOrderPoint);
        stockControl.setPreferred_qty(prefrredQty);
        stockControl.setLow_stock_warning_qty(LSWQ);
        stockControl.setQty(Qty);
        stockControl.setProduct_id(product);

        if (selectedSupplier != null && !selectedSupplier.equals("SELECT SUPPLIER")) {
            int supplierId = Suppliers.get(selectedSupplier);

            if (supplierId != 0) {
                User user = (User) session.get(User.class, supplierId);
                if (user != null) {
                    stockControl.setUser_id(user);

                }
            }
        }

        if (PID > 0) {
            if (SCC == null) {
                session.save(stockControl);
            } else {
                session.update(stockControl);
            }

        } else {
            session.save(stockControl);
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel5 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel6 = new javax.swing.JPanel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel20 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        toggleSwitch1 = new model.CustomeComponanets.ToggleSwitch();
        jLabel27 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel21 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        DQS = new model.CustomeComponanets.ToggleSwitch();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel55 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        TaxCombo1 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB1 = new model.CustomeComponanets.PictureBox();
        RTB1 = new model.CustomeComponanets.PictureBox();
        TaxCombo2 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB2 = new model.CustomeComponanets.PictureBox();
        RTB2 = new model.CustomeComponanets.PictureBox();
        TaxCombo3 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB3 = new model.CustomeComponanets.PictureBox();
        RTB3 = new model.CustomeComponanets.PictureBox();
        TaxCombo4 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB4 = new model.CustomeComponanets.PictureBox();
        RTB4 = new model.CustomeComponanets.PictureBox();
        TaxCombo5 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB5 = new model.CustomeComponanets.PictureBox();
        RTB5 = new model.CustomeComponanets.PictureBox();
        TaxCombo6 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB6 = new model.CustomeComponanets.PictureBox();
        RTB6 = new model.CustomeComponanets.PictureBox();
        TaxCombo7 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB7 = new model.CustomeComponanets.PictureBox();
        RTB7 = new model.CustomeComponanets.PictureBox();
        TaxCombo8 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB8 = new model.CustomeComponanets.PictureBox();
        RTB8 = new model.CustomeComponanets.PictureBox();
        TaxCombo9 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB9 = new model.CustomeComponanets.PictureBox();
        RTB9 = new model.CustomeComponanets.PictureBox();
        TaxCombo10 = new model.CustomeComponanets.ComboBoxSuggestion();
        ATB10 = new model.CustomeComponanets.PictureBox();
        RTB10 = new model.CustomeComponanets.PictureBox();
        jLabel56 = new javax.swing.JLabel();
        Cost = new javax.swing.JTextField();
        jLabel57 = new javax.swing.JLabel();
        Markup = new javax.swing.JTextField();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        SalePrice = new javax.swing.JTextField();
        PIT = new model.CustomeComponanets.ToggleSwitch();
        jLabel60 = new javax.swing.JLabel();
        PCA = new model.CustomeComponanets.ToggleSwitch();
        jLabel61 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        panelRound1 = new model.CustomeComponanets.PanelRound();
        panelRound2 = new model.CustomeComponanets.PanelRound();
        jLabel34 = new javax.swing.JLabel();
        pictureBox3 = new model.CustomeComponanets.PictureBox();
        jLabel35 = new javax.swing.JLabel();
        comboBoxSuggestion2 = new model.CustomeComponanets.ComboBoxSuggestion();
        jLabel39 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        toggleSwitch4 = new model.CustomeComponanets.ToggleSwitch();
        jTextField12 = new javax.swing.JTextField();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        Next1 = new model.CustomeComponanets.PictureBox();
        Next2 = new model.CustomeComponanets.PictureBox();
        jLabel37 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setUndecorated(true);

        jPanel5.setBackground(new java.awt.Color(0, 0, 0));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jPanel5.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(735, 700, 140, 41));

        jTabbedPane2.setBackground(new java.awt.Color(0, 0, 0));
        jTabbedPane2.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane2.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel6.setBackground(new java.awt.Color(0, 0, 0));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel6.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 13, 854, 11));

        jLabel20.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("PRODUCT INFO");
        jPanel6.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 6, 144, -1));

        jLabel15.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("NAME");
        jPanel6.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 42, 450, 23));

        jTextField2.setBackground(new java.awt.Color(0, 0, 0));
        jTextField2.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(255, 255, 255));
        jTextField2.setBorder(null);
        jPanel6.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 77, 450, 40));

        jLabel8.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("--------------------------------------------------------------------------------------------");
        jLabel8.setAlignmentY(0.0F);
        jPanel6.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 107, 470, 20));

        jLabel16.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("CODE");
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(544, 42, 460, 23));

        jTextField3.setBackground(new java.awt.Color(0, 0, 0));
        jTextField3.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField3.setForeground(new java.awt.Color(255, 255, 255));
        jTextField3.setBorder(null);
        jPanel6.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(544, 77, 460, 40));

        jLabel9.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(153, 153, 153));
        jLabel9.setText("--------------------------------------------------------------------------------------------");
        jLabel9.setAlignmentY(0.0F);
        jPanel6.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(544, 107, -1, 20));

        jLabel17.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("BARCODE");
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 145, 460, 23));

        jTextField4.setBackground(new java.awt.Color(0, 0, 0));
        jTextField4.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField4.setForeground(new java.awt.Color(255, 255, 255));
        jTextField4.setBorder(null);
        jPanel6.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 174, 460, 40));

        jLabel10.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("--------------------------------------------------------------------------------------------");
        jLabel10.setAlignmentY(0.0F);
        jPanel6.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 204, 460, 20));

        jTextField5.setBackground(new java.awt.Color(0, 0, 0));
        jTextField5.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField5.setForeground(new java.awt.Color(255, 255, 255));
        jTextField5.setBorder(null);
        jPanel6.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 277, 450, 40));

        jLabel11.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("--------------------------------------------------------------------------------------------");
        jLabel11.setAlignmentY(0.0F);
        jPanel6.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 307, 460, 20));

        toggleSwitch1.setText("toggleSwitch1");
        jPanel6.add(toggleSwitch1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, -1, -1));

        jLabel27.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("ACTIVE");
        jPanel6.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 350, 87, -1));

        jLabel19.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("DESCRIPTION");
        jPanel6.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(544, 242, 460, 23));

        jTextArea1.setBackground(new java.awt.Color(0, 0, 0));
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextArea1.setForeground(new java.awt.Color(255, 255, 255));
        jTextArea1.setRows(5);
        jScrollPane5.setViewportView(jTextArea1);

        jPanel6.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(544, 277, 460, 220));

        jLabel21.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("UNIT OF MEASURMENT (KG)");
        jPanel6.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 242, 450, 23));

        jLabel48.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setText("DEFAULT QTY");
        jPanel6.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 400, -1, -1));

        DQS.setText("toggleSwitch1");
        jPanel6.add(DQS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, -1, -1));

        jScrollPane1.setViewportView(jPanel6);

        jTabbedPane2.addTab("DETAILS", jScrollPane1);

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jSeparator5.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(196, 13, 822, 11));

        jLabel55.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(255, 255, 255));
        jLabel55.setText("SET PRICE & TAX");
        jPanel3.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 6, 176, -1));

        jPanel8.setBackground(new java.awt.Color(0, 0, 0));
        jPanel8.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel8.setName(""); // NOI18N
        jPanel8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEADING, 10, 20));

        jLabel47.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setText("TAXES");
        jLabel47.setPreferredSize(new java.awt.Dimension(243, 16));
        jPanel8.add(jLabel47);

        jButton5.setBackground(new java.awt.Color(0, 102, 0));
        jButton5.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("ADD TAXES");
        jButton5.setPreferredSize(new java.awt.Dimension(243, 38));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton5);

        TaxCombo1.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo1.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo1.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo1);

        ATB1.setToolTipText("ADD TAX");
        ATB1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB1.setPreferredSize(new java.awt.Dimension(26, 26));
        ATB1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ATB1MouseClicked(evt);
            }
        });
        jPanel8.add(ATB1);

        RTB1.setToolTipText("REMOVE TAX");
        RTB1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB1.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB1);

        TaxCombo2.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo2.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo2.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo2);

        ATB2.setToolTipText("ADD TAX");
        ATB2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB2.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB2);

        RTB2.setToolTipText("REMOVE TAX");
        RTB2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB2.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB2.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB2);

        TaxCombo3.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo3.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo3.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo3);

        ATB3.setToolTipText("ADD TAX");
        ATB3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB3.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB3);

        RTB3.setToolTipText("REMOVE TAX");
        RTB3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB3.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB3.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB3);

        TaxCombo4.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo4.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo4.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo4);

        ATB4.setToolTipText("ADD TAX");
        ATB4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB4.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB4);

        RTB4.setToolTipText("REMOVE TAX");
        RTB4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB4.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB4.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB4);

        TaxCombo5.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo5.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo5.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo5);

        ATB5.setToolTipText("ADD TAX");
        ATB5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB5.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB5);

        RTB5.setToolTipText("REMOVE TAX");
        RTB5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB5.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB5.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB5);

        TaxCombo6.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo6.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo6.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo6);

        ATB6.setToolTipText("ADD TAX");
        ATB6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB6.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB6);

        RTB6.setToolTipText("REMOVE TAX");
        RTB6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB6.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB6.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB6);

        TaxCombo7.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo7.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo7.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo7);

        ATB7.setToolTipText("ADD TAX");
        ATB7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB7.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB7);

        RTB7.setToolTipText("REMOVE TAX");
        RTB7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB7.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB7.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB7);

        TaxCombo8.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo8.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo8.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo8);

        ATB8.setToolTipText("ADD TAX");
        ATB8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB8.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB8.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB8);

        RTB8.setToolTipText("REMOVE TAX");
        RTB8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB8.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB8.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB8);

        TaxCombo9.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo9.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo9.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo9);

        ATB9.setToolTipText("ADD TAX");
        ATB9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB9.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB9.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB9);

        RTB9.setToolTipText("REMOVE TAX");
        RTB9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB9.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB9.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB9);

        TaxCombo10.setForeground(new java.awt.Color(255, 255, 255));
        TaxCombo10.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        TaxCombo10.setPreferredSize(new java.awt.Dimension(243, 32));
        jPanel8.add(TaxCombo10);

        ATB10.setToolTipText("ADD TAX");
        ATB10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ATB10.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-add-26.png"))); // NOI18N
        ATB10.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(ATB10);

        RTB10.setToolTipText("REMOVE TAX");
        RTB10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RTB10.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-minus-26.png"))); // NOI18N
        RTB10.setPreferredSize(new java.awt.Dimension(26, 26));
        jPanel8.add(RTB10);

        jLabel56.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(255, 255, 255));
        jLabel56.setText("COST");
        jLabel56.setPreferredSize(new java.awt.Dimension(243, 16));
        jPanel8.add(jLabel56);

        Cost.setBackground(new java.awt.Color(0, 0, 0));
        Cost.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        Cost.setForeground(new java.awt.Color(255, 255, 255));
        Cost.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        Cost.setText("0");
        Cost.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Cost.setPreferredSize(new java.awt.Dimension(243, 38));
        jPanel8.add(Cost);

        jLabel57.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(255, 255, 255));
        jLabel57.setText("MARKUP");
        jLabel57.setPreferredSize(new java.awt.Dimension(243, 16));
        jPanel8.add(jLabel57);

        Markup.setBackground(new java.awt.Color(0, 0, 0));
        Markup.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        Markup.setForeground(new java.awt.Color(255, 255, 255));
        Markup.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        Markup.setText("0");
        Markup.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Markup.setPreferredSize(new java.awt.Dimension(243, 38));
        Markup.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                MarkupKeyTyped(evt);
            }
        });
        jPanel8.add(Markup);

        jLabel58.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(255, 255, 255));
        jLabel58.setText("%");
        jPanel8.add(jLabel58);

        jLabel59.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(255, 255, 255));
        jLabel59.setText("SALE PRICE");
        jLabel59.setPreferredSize(new java.awt.Dimension(243, 16));
        jPanel8.add(jLabel59);

        SalePrice.setBackground(new java.awt.Color(0, 0, 0));
        SalePrice.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        SalePrice.setForeground(new java.awt.Color(255, 255, 255));
        SalePrice.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        SalePrice.setText("0");
        SalePrice.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        SalePrice.setPreferredSize(new java.awt.Dimension(243, 38));
        jPanel8.add(SalePrice);

        PIT.setText("toggleSwitch1");
        jPanel8.add(PIT);

        jLabel60.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(255, 255, 255));
        jLabel60.setText("PRICE INCLUDED TAX");
        jLabel60.setPreferredSize(new java.awt.Dimension(150, 16));
        jPanel8.add(jLabel60);

        PCA.setText("toggleSwitch1");
        jPanel8.add(PCA);

        jLabel61.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(255, 255, 255));
        jLabel61.setText("PRICE CHANGE ALLOWED");
        jPanel8.add(jLabel61);

        jPanel3.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 330, 1020));

        jScrollPane2.setViewportView(jPanel3);

        jTabbedPane2.addTab("PRICE & TAX", jScrollPane2);

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));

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
        jLabel34.setText("SET LOW STOCK QUANTITY RULES THAT CAN BE USED AS A STOCK RECOEDER POINT.");

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, 905, Short.MAX_VALUE)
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
                .addComponent(pictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, 83, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        jLabel35.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("SUPPLIER");

        comboBoxSuggestion2.setForeground(new java.awt.Color(255, 255, 255));
        comboBoxSuggestion2.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N

        jLabel39.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("REORDER POINT");

        jTextField9.setBackground(new java.awt.Color(0, 0, 0));
        jTextField9.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField9.setForeground(new java.awt.Color(255, 255, 255));
        jTextField9.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jTextField9.setText("0");
        jTextField9.setBorder(null);

        jLabel40.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("-------------------------------------------------");
        jLabel40.setAlignmentY(0.0F);

        jLabel41.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("PREFERRED QUANTITY");

        jTextField10.setBackground(new java.awt.Color(0, 0, 0));
        jTextField10.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField10.setForeground(new java.awt.Color(255, 255, 255));
        jTextField10.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jTextField10.setText("0");
        jTextField10.setBorder(null);

        jLabel42.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("-------------------------------------------------");
        jLabel42.setAlignmentY(0.0F);

        jLabel43.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("LOW STOCK WARNING");

        toggleSwitch4.setText("toggleSwitch1");
        toggleSwitch4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                toggleSwitch4ActionPerformed(evt);
            }
        });

        jTextField12.setBackground(new java.awt.Color(0, 0, 0));
        jTextField12.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        jTextField12.setForeground(new java.awt.Color(102, 102, 102));
        jTextField12.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jTextField12.setText("0");
        jTextField12.setBorder(null);
        jTextField12.setEnabled(false);

        jLabel44.setFont(new java.awt.Font("Franklin Gothic Book", 0, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(102, 102, 102));
        jLabel44.setText("-------------------------------------------------");
        jLabel44.setAlignmentY(0.0F);

        jLabel45.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(102, 102, 102));
        jLabel45.setText("LOW STOCK WARNING QUANTITY");

        jLabel46.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(72, 143, 254));
        jLabel46.setText("RESET TO DEFAULT");
        jLabel46.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel46.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel46MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel46MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRound1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel39, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel41, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel45, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboBoxSuggestion2, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(toggleSwitch4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(comboBoxSuggestion2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(toggleSwitch4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel43)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel46, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(97, 97, 97))
        );

        jTabbedPane2.addTab("STOCK CONTROL", jPanel4);

        jPanel5.add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 38, 1030, 634));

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
        jPanel5.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(897, 700, 140, 41));

        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel5.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 684, 1030, 10));

        Next1.setToolTipText("");
        Next1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Next1.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-next-24.png"))); // NOI18N
        Next1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Next1MouseEntered(evt);
            }
        });
        jPanel5.add(Next1, new org.netbeans.lib.awtextra.AbsoluteConstraints(979, 6, 58, 26));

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
        jPanel5.add(Next2, new org.netbeans.lib.awtextra.AbsoluteConstraints(979, 6, 58, 26));

        jLabel37.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("NEW PRODUCT");
        jPanel5.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(1043, 750));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String name = jTextField2.getText().trim();
        String code = jTextField3.getText().trim();
        String barCode = jTextField4.getText().trim();
        String UOM = jTextField5.getText().trim();
        String description = jTextArea1.getText().trim();

        String active_status = toggleSwitch1.isOn() ? "1" : "2";

        Product.Include_tax include_tax = PIT.isOn() ? Product.Include_tax.YES : Product.Include_tax.NO;
        Product.Changable_price price_change_allowed = PCA.isOn() ? Product.Changable_price.YES : Product.Changable_price.NO;
        Product.Default_qty default_qty = DQS.isOn() ? Product.Default_qty.YES : Product.Default_qty.NO;

        if (!validateProductData(name, code, barCode, UOM)) {
            return;
        }

        Product product = saveOrUpdateProductData(name, code, barCode, UOM, description, active_status, cost, markUp, sellPrice, include_tax, price_change_allowed, default_qty);

        saveProductTaxes(product);

        saveSKCData(product);

        session.beginTransaction().commit();
        this.dispose();

        String message = (PID > 0) ? "Product updated successfully!" : "Product added successfully!";
        Notifications.getInstance().show(Notifications.Type.SUCCESS, message);

        if (PID == 0) {
            ResetComponants();
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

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

    private void jLabel46MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel46MouseEntered
        jLabel46.setForeground(Color.WHITE);
    }//GEN-LAST:event_jLabel46MouseEntered

    private void jLabel46MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel46MouseExited
        jLabel46.setForeground(new Color(72, 143, 254));
    }//GEN-LAST:event_jLabel46MouseExited

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        loadNextTaxBox();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void ATB1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ATB1MouseClicked

    }//GEN-LAST:event_ATB1MouseClicked

    private void MarkupKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MarkupKeyTyped

    }//GEN-LAST:event_MarkupKeyTyped

    private void toggleSwitch4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_toggleSwitch4ActionPerformed
        if (!toggleSwitch4.isOn()) {
            jLabel45.setForeground(new Color(102, 102, 102));
            jTextField12.setForeground(new Color(102, 102, 102));
            jTextField12.setEnabled(false);
            jLabel44.setForeground(new Color(102, 102, 102));

        } else {
            jLabel45.setForeground(new Color(255, 255, 255));
            jTextField12.setForeground(new Color(255, 255, 255));
            jTextField12.setEnabled(true);
            jLabel44.setForeground(new Color(255, 255, 255));

        }
    }//GEN-LAST:event_toggleSwitch4ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private model.CustomeComponanets.PictureBox ATB1;
    private model.CustomeComponanets.PictureBox ATB10;
    private model.CustomeComponanets.PictureBox ATB2;
    private model.CustomeComponanets.PictureBox ATB3;
    private model.CustomeComponanets.PictureBox ATB4;
    private model.CustomeComponanets.PictureBox ATB5;
    private model.CustomeComponanets.PictureBox ATB6;
    private model.CustomeComponanets.PictureBox ATB7;
    private model.CustomeComponanets.PictureBox ATB8;
    private model.CustomeComponanets.PictureBox ATB9;
    private javax.swing.JTextField Cost;
    private model.CustomeComponanets.ToggleSwitch DQS;
    private javax.swing.JTextField Markup;
    private model.CustomeComponanets.PictureBox Next1;
    private model.CustomeComponanets.PictureBox Next2;
    private model.CustomeComponanets.ToggleSwitch PCA;
    private model.CustomeComponanets.ToggleSwitch PIT;
    private model.CustomeComponanets.PictureBox RTB1;
    private model.CustomeComponanets.PictureBox RTB10;
    private model.CustomeComponanets.PictureBox RTB2;
    private model.CustomeComponanets.PictureBox RTB3;
    private model.CustomeComponanets.PictureBox RTB4;
    private model.CustomeComponanets.PictureBox RTB5;
    private model.CustomeComponanets.PictureBox RTB6;
    private model.CustomeComponanets.PictureBox RTB7;
    private model.CustomeComponanets.PictureBox RTB8;
    private model.CustomeComponanets.PictureBox RTB9;
    private javax.swing.JTextField SalePrice;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo1;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo10;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo2;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo3;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo4;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo5;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo6;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo7;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo8;
    private model.CustomeComponanets.ComboBoxSuggestion TaxCombo9;
    private model.CustomeComponanets.ComboBoxSuggestion comboBoxSuggestion2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel37;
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
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField9;
    private model.CustomeComponanets.PanelRound panelRound1;
    private model.CustomeComponanets.PanelRound panelRound2;
    private model.CustomeComponanets.PictureBox pictureBox3;
    private model.CustomeComponanets.ToggleSwitch toggleSwitch1;
    private model.CustomeComponanets.ToggleSwitch toggleSwitch4;
    // End of variables declaration//GEN-END:variables
}
