package gui.Documents;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class SelectedDocument extends javax.swing.JFrame {

    private static final int EXPENSES = 1;
    private static final int SALES = 2;
    private static final int INVENTORY = 3;
    private static final int LOSS = 4;

    private int DOCUMENT_MODEL_ID;
    private int DOCUMENT_TYPE_ID;

    private int selectedDocumentTypeId = 0;

    private Map<Integer, MenuConfig> menuConfig = new HashMap<>();

    public SelectedDocument(java.awt.Frame parent) {
        initComponents();

        initializeMenuConfig();

        selectMenuItem(EXPENSES);
    }

    private class MenuConfig {

        int docModelId;
        Color activeColor;
        String[] optionLabels;
        boolean[] visibleOptions;

        public MenuConfig(int docModelId, Color activeColor, String[] optionLabels, boolean[] visibleOptions) {
            this.docModelId = docModelId;
            this.activeColor = activeColor;
            this.optionLabels = optionLabels;
            this.visibleOptions = visibleOptions;
        }

    }

    private void initializeMenuConfig() {
        menuConfig.put(EXPENSES, new MenuConfig(1, new Color(72, 143, 254),
                new String[]{"PURCHASE", "STOCK RETURN", ""}, new boolean[]{true, true, false}));

        menuConfig.put(SALES, new MenuConfig(2, new Color(72, 143, 254),
                new String[]{"SALES", "REFUND", "PROFORMA"}, new boolean[]{true, true, true}));

        menuConfig.put(INVENTORY, new MenuConfig(3, new Color(72, 143, 254),
                new String[]{"INVENTORY COUNT", "", ""}, new boolean[]{true, false, false}));

        menuConfig.put(LOSS, new MenuConfig(4, new Color(72, 143, 254),
                new String[]{"LOSS AND DAMAGE", "", ""}, new boolean[]{true, false, false}));
    }

    private int[][] documentTypeIds = {
        {1, 2, -1},
        {3, 4, 5},
        {6, -1, -1},
        {7, -1, -1}
    };

    private void selectMenuItem(int menuItem) {

        Expenses.setBackground(Color.BLACK);
        Sales.setBackground(Color.BLACK);
        Inventory.setBackground(Color.BLACK);
        Loss.setBackground(Color.BLACK);

        EX.setVisible(false);
        SL.setVisible(false);
        IN.setVisible(false);
        LO.setVisible(false);

        MenuConfig config = menuConfig.get(menuItem);

        DOCUMENT_MODEL_ID = config.docModelId;

        switch (menuItem) {

            case EXPENSES:
                Expenses.setBackground(config.activeColor);
                EX.setVisible(true);
                break;

            case SALES:
                Sales.setBackground(config.activeColor);
                SL.setVisible(true);
                break;

            case INVENTORY:
                Inventory.setBackground(config.activeColor);
                IN.setVisible(true);
                break;

            case LOSS:
                Loss.setBackground(config.activeColor);
                LO.setVisible(true);
                break;

        }

        if (config.optionLabels[0] != null && !config.optionLabels[0].isEmpty()) {
            jLabel5.setText(config.optionLabels[0]);
        }
        if (config.optionLabels[1] != null && !config.optionLabels[1].isEmpty()) {
            jLabel6.setText(config.optionLabels[1]);
        }
        if (config.optionLabels[2] != null && !config.optionLabels[2].isEmpty()) {
            jLabel7.setText(config.optionLabels[2]);
        }

        Option1.setVisible(config.visibleOptions[0]);
        Option2.setVisible(config.visibleOptions[1]);
        Option3.setVisible(config.visibleOptions[2]);

        if (config.visibleOptions[0]) {
            Option1.setBackground(config.activeColor);
            Option2.setBackground(Color.BLACK);
            Option3.setBackground(Color.BLACK);

            setDocumentTypeForOption(0);
        }
    }

    private void selectOption(int optionIndex) {

        Option1.setBackground(Color.BLACK);
        Option2.setBackground(Color.BLACK);
        Option3.setBackground(Color.BLACK);

        Color activeColor = new Color(72, 143, 254);
        switch (optionIndex) {
            case 0:
                Option1.setBackground(activeColor);
                break;
            case 1:
                Option2.setBackground(activeColor);
                break;
            case 2:
                Option3.setBackground(activeColor);
                break;
        }

        setDocumentTypeForOption(optionIndex);
    }

    private void setDocumentTypeForOption(int optionIndex) {
        if (DOCUMENT_MODEL_ID >= 1 && DOCUMENT_MODEL_ID <= 4
                && optionIndex >= 0 && optionIndex <= 2) {

            DOCUMENT_TYPE_ID = documentTypeIds[DOCUMENT_MODEL_ID - 1][optionIndex];
            selectedDocumentTypeId = DOCUMENT_TYPE_ID; // Store it

        }
    }

    public int getSelectedDocumentTypeId() {
        return selectedDocumentTypeId;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel11 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        Expenses = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Sales = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Inventory = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        Loss = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        Option1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        Option2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        Option3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        LO = new model.CustomeComponanets.PictureBox();
        EX = new model.CustomeComponanets.PictureBox();
        IN = new model.CustomeComponanets.PictureBox();
        SL = new model.CustomeComponanets.PictureBox();
        jLabel13 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(51, 51, 51));
        setUndecorated(true);
        addWindowFocusListener(new java.awt.event.WindowFocusListener() {
            public void windowGainedFocus(java.awt.event.WindowEvent evt) {
            }
            public void windowLostFocus(java.awt.event.WindowEvent evt) {
                formWindowLostFocus(evt);
            }
        });

        jPanel11.setBackground(new java.awt.Color(51, 51, 51));
        jPanel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(72, 143, 254)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        Expenses.setBackground(new java.awt.Color(72, 143, 254));
        Expenses.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Expenses.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExpensesMouseClicked(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("EXPENSES");

        javax.swing.GroupLayout ExpensesLayout = new javax.swing.GroupLayout(Expenses);
        Expenses.setLayout(ExpensesLayout);
        ExpensesLayout.setHorizontalGroup(
            ExpensesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ExpensesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        ExpensesLayout.setVerticalGroup(
            ExpensesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ExpensesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                .addContainerGap())
        );

        Sales.setBackground(new java.awt.Color(0, 0, 0));
        Sales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Sales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SalesMouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SALES");

        javax.swing.GroupLayout SalesLayout = new javax.swing.GroupLayout(Sales);
        Sales.setLayout(SalesLayout);
        SalesLayout.setHorizontalGroup(
            SalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SalesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        SalesLayout.setVerticalGroup(
            SalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SalesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                .addContainerGap())
        );

        Inventory.setBackground(new java.awt.Color(0, 0, 0));
        Inventory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Inventory.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                InventoryMouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("INVENTORY");

        javax.swing.GroupLayout InventoryLayout = new javax.swing.GroupLayout(Inventory);
        Inventory.setLayout(InventoryLayout);
        InventoryLayout.setHorizontalGroup(
            InventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InventoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(73, Short.MAX_VALUE))
        );
        InventoryLayout.setVerticalGroup(
            InventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InventoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
                .addContainerGap())
        );

        Loss.setBackground(new java.awt.Color(0, 0, 0));
        Loss.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Loss.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LossMouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("LOSS");

        javax.swing.GroupLayout LossLayout = new javax.swing.GroupLayout(Loss);
        Loss.setLayout(LossLayout);
        LossLayout.setHorizontalGroup(
            LossLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LossLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        LossLayout.setVerticalGroup(
            LossLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LossLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Expenses, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Sales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Inventory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Loss, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(Expenses, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Sales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Inventory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Loss, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 100, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 170, 290));

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));

        Option1.setBackground(new java.awt.Color(0, 0, 0));
        Option1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Option1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Option1MouseClicked(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("SALES");

        javax.swing.GroupLayout Option1Layout = new javax.swing.GroupLayout(Option1);
        Option1.setLayout(Option1Layout);
        Option1Layout.setHorizontalGroup(
            Option1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        Option1Layout.setVerticalGroup(
            Option1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                .addContainerGap())
        );

        Option2.setBackground(new java.awt.Color(0, 0, 0));
        Option2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Option2.setPreferredSize(new java.awt.Dimension(368, 35));
        Option2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Option2MouseClicked(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("SALES");

        javax.swing.GroupLayout Option2Layout = new javax.swing.GroupLayout(Option2);
        Option2.setLayout(Option2Layout);
        Option2Layout.setHorizontalGroup(
            Option2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 516, Short.MAX_VALUE)
                .addContainerGap())
        );
        Option2Layout.setVerticalGroup(
            Option2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                .addContainerGap())
        );

        Option3.setBackground(new java.awt.Color(0, 0, 0));
        Option3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Option3.setPreferredSize(new java.awt.Dimension(368, 35));
        Option3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Option3MouseClicked(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("SALES");

        javax.swing.GroupLayout Option3Layout = new javax.swing.GroupLayout(Option3);
        Option3.setLayout(Option3Layout);
        Option3Layout.setHorizontalGroup(
            Option3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        Option3Layout.setVerticalGroup(
            Option3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Option3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Option1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Option2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 528, Short.MAX_VALUE)
                    .addComponent(Option3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 528, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Option1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Option2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Option3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(161, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, 540, 290));

        LO.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-triangle-100.png"))); // NOI18N
        jPanel1.add(LO, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, 20, 20));

        EX.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-triangle-100.png"))); // NOI18N
        jPanel1.add(EX, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 20, 20));

        IN.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-triangle-100.png"))); // NOI18N
        jPanel1.add(IN, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 120, 20, 20));

        SL.setImage(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-triangle-100.png"))); // NOI18N
        jPanel1.add(SL, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 20, 20));

        jLabel13.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("SELECT DOCUMENT TYPE");

        jButton1.setBackground(new java.awt.Color(51, 51, 51));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-correct-24.png"))); // NOI18N
        jButton1.setText("OK");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(51, 51, 51));
        jButton2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Images/icons8-cancel-24.png"))); // NOI18N
        jButton2.setText("CANCEL");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 734, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowLostFocus(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowLostFocus
        this.dispose();
    }//GEN-LAST:event_formWindowLostFocus

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void SalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SalesMouseClicked
        selectMenuItem(SALES);
    }//GEN-LAST:event_SalesMouseClicked

    private void ExpensesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExpensesMouseClicked
        selectMenuItem(EXPENSES);
    }//GEN-LAST:event_ExpensesMouseClicked

    private void InventoryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InventoryMouseClicked
        selectMenuItem(INVENTORY);
    }//GEN-LAST:event_InventoryMouseClicked

    private void LossMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LossMouseClicked
        selectMenuItem(LOSS);
    }//GEN-LAST:event_LossMouseClicked

    private void Option1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Option1MouseClicked
        selectOption(0);
    }//GEN-LAST:event_Option1MouseClicked

    private void Option2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Option2MouseClicked
        selectOption(1);
    }//GEN-LAST:event_Option2MouseClicked

    private void Option3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Option3MouseClicked
        selectOption(2);
    }//GEN-LAST:event_Option3MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        selectedDocumentTypeId = DOCUMENT_TYPE_ID;
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private model.CustomeComponanets.PictureBox EX;
    private javax.swing.JPanel Expenses;
    private model.CustomeComponanets.PictureBox IN;
    private javax.swing.JPanel Inventory;
    private model.CustomeComponanets.PictureBox LO;
    private javax.swing.JPanel Loss;
    private javax.swing.JPanel Option1;
    private javax.swing.JPanel Option2;
    private javax.swing.JPanel Option3;
    private model.CustomeComponanets.PictureBox SL;
    private javax.swing.JPanel Sales;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables

}
