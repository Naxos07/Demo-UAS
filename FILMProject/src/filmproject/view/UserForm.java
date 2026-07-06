/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package filmproject.view;
import filmproject.controller.AccountController;
import java.awt.CardLayout;
/**
 *
 * @author HP VICTUS 15
 */
public class UserForm extends javax.swing.JPanel {
private final AccountController accountController;
    /**
     * Creates new form UserForm
     */
    public UserForm() {
        initComponents();
        
        
       this.accountController  = new AccountController();
        
        
        tblUser.setRowHeight(35);
        
        
        muatDataAccount();
    }
    
    public void muatDataAccount() {
        if (tblUser != null) { 
        accountController.tampilkanDataKeTabel(tblUser);
    }
    }   

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kartuLayout = new javax.swing.JPanel();
        CardLayout = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        scrollPaneUser = new javax.swing.JScrollPane();
        tblUser = new javax.swing.JTable();
        btnTambahUser = new javax.swing.JButton();
        kartuLayoutt = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnDashboard = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        cbAction = new javax.swing.JCheckBox();
        cbAdventurer = new javax.swing.JCheckBox();
        cbComedy = new javax.swing.JCheckBox();
        cbCrime = new javax.swing.JCheckBox();
        rbAll = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        rbOngoing = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        btnApplyFilters = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        btnUserAccount = new javax.swing.JButton();
        cbDrama = new javax.swing.JCheckBox();
        cbFantasy = new javax.swing.JCheckBox();
        cbMystery = new javax.swing.JCheckBox();
        cbRomance = new javax.swing.JCheckBox();

        kartuLayout.setBackground(new java.awt.Color(0, 0, 0));

        CardLayout.setBackground(new java.awt.Color(30, 30, 30));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("KATALOG PENGGUNA");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Daftar Akun Terdaftar");

        scrollPaneUser.setBackground(new java.awt.Color(42, 42, 42));

        tblUser.setBackground(new java.awt.Color(42, 42, 42));
        tblUser.setForeground(new java.awt.Color(255, 255, 255));
        tblUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Username ", "Role", "Last Login", "Aksi"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUser.setGridColor(new java.awt.Color(68, 68, 68));
        scrollPaneUser.setViewportView(tblUser);

        btnTambahUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTambahUser.setForeground(new java.awt.Color(179, 179, 179));
        btnTambahUser.setText("TAMBAH PENGGUNA BARU");
        btnTambahUser.setContentAreaFilled(false);
        btnTambahUser.addActionListener(this::btnTambahUserActionPerformed);

        javax.swing.GroupLayout CardLayoutLayout = new javax.swing.GroupLayout(CardLayout);
        CardLayout.setLayout(CardLayoutLayout);
        CardLayoutLayout.setHorizontalGroup(
            CardLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CardLayoutLayout.createSequentialGroup()
                .addGroup(CardLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CardLayoutLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 596, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(CardLayoutLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(scrollPaneUser, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(CardLayoutLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTambahUser, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        CardLayoutLayout.setVerticalGroup(
            CardLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CardLayoutLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(CardLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(btnTambahUser))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(scrollPaneUser, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(99, Short.MAX_VALUE))
        );

        kartuLayoutt.setBackground(new java.awt.Color(30, 30, 30));
        kartuLayoutt.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel3.setBackground(new java.awt.Color(179, 179, 179));
        jLabel3.setForeground(new java.awt.Color(179, 179, 179));
        jLabel3.setText("NAVIGATION & FILTERS");

        btnDashboard.setBackground(new java.awt.Color(229, 9, 20));
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setIcon(new javax.swing.ImageIcon("C:\\Users\\HP VICTUS 15\\Downloads\\Dashboard-removebg-preview.png")); // NOI18N
        btnDashboard.setText(" Dashboard");
        btnDashboard.addActionListener(this::btnDashboardActionPerformed);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(179, 179, 179));
        jLabel8.setText("Filter by Genre");

        cbAction.setForeground(new java.awt.Color(255, 255, 255));
        cbAction.setText("Action");
        cbAction.addActionListener(this::cbActionActionPerformed);

        cbAdventurer.setForeground(new java.awt.Color(255, 255, 255));
        cbAdventurer.setText("Adventurer");

        cbComedy.setForeground(new java.awt.Color(255, 255, 255));
        cbComedy.setText("Comedy");

        cbCrime.setForeground(new java.awt.Color(255, 255, 255));
        cbCrime.setText("Crime");
        cbCrime.addActionListener(this::cbCrimeActionPerformed);

        rbAll.setForeground(new java.awt.Color(255, 255, 255));
        rbAll.setText("All");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(179, 179, 179));
        jLabel6.setText("Status");
        jLabel6.setToolTipText("");

        rbOngoing.setForeground(new java.awt.Color(255, 255, 255));
        rbOngoing.setText("On-going");
        rbOngoing.addActionListener(this::rbOngoingActionPerformed);

        jRadioButton3.setForeground(new java.awt.Color(255, 255, 255));
        jRadioButton3.setText("Complete");
        jRadioButton3.addActionListener(this::jRadioButton3ActionPerformed);

        btnApplyFilters.setBackground(new java.awt.Color(255, 51, 51));
        btnApplyFilters.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnApplyFilters.setForeground(new java.awt.Color(255, 255, 255));
        btnApplyFilters.setText("Apply Filters");
        btnApplyFilters.addActionListener(this::btnApplyFiltersActionPerformed);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(204, 204, 204));
        jLabel10.setText("Quick Actios");

        btnUserAccount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUserAccount.setForeground(new java.awt.Color(179, 179, 179));
        btnUserAccount.setIcon(new javax.swing.ImageIcon("C:\\Users\\HP VICTUS 15\\Downloads\\user-removebg-preview.png")); // NOI18N
        btnUserAccount.setText("User Account");
        btnUserAccount.setContentAreaFilled(false);
        btnUserAccount.addActionListener(this::btnUserAccountActionPerformed);

        cbDrama.setForeground(new java.awt.Color(255, 255, 255));
        cbDrama.setText("Drama");
        cbDrama.addActionListener(this::cbDramaActionPerformed);

        cbFantasy.setForeground(new java.awt.Color(255, 255, 255));
        cbFantasy.setText("Fantasy");
        cbFantasy.addActionListener(this::cbFantasyActionPerformed);

        cbMystery.setForeground(new java.awt.Color(255, 255, 255));
        cbMystery.setText("Mystery");
        cbMystery.addActionListener(this::cbMysteryActionPerformed);

        cbRomance.setForeground(new java.awt.Color(255, 255, 255));
        cbRomance.setText("Romance");
        cbRomance.addActionListener(this::cbRomanceActionPerformed);

        javax.swing.GroupLayout kartuLayouttLayout = new javax.swing.GroupLayout(kartuLayoutt);
        kartuLayoutt.setLayout(kartuLayouttLayout);
        kartuLayouttLayout.setHorizontalGroup(
            kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kartuLayouttLayout.createSequentialGroup()
                .addGroup(kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kartuLayouttLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(kartuLayouttLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rbAll, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbOngoing, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jRadioButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(kartuLayouttLayout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(btnApplyFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(0, 28, Short.MAX_VALUE))
            .addGroup(kartuLayouttLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kartuLayouttLayout.createSequentialGroup()
                        .addComponent(jSeparator1)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kartuLayouttLayout.createSequentialGroup()
                        .addGroup(kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbComedy, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbAdventurer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(kartuLayouttLayout.createSequentialGroup()
                        .addComponent(cbAction, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kartuLayouttLayout.createSequentialGroup()
                        .addGroup(kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbRomance, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbMystery, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbFantasy, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbDrama, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbCrime, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, kartuLayouttLayout.createSequentialGroup()
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kartuLayouttLayout.createSequentialGroup()
                        .addComponent(btnUserAccount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kartuLayouttLayout.createSequentialGroup()
                        .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(8, 8, 8))))
        );
        kartuLayouttLayout.setVerticalGroup(
            kartuLayouttLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kartuLayouttLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnUserAccount)
                .addGap(37, 37, 37)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbAction)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbAdventurer)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbComedy)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbCrime)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbDrama)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbFantasy)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbMystery)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbRomance)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbAll)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbOngoing)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnApplyFilters)
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout kartuLayoutLayout = new javax.swing.GroupLayout(kartuLayout);
        kartuLayout.setLayout(kartuLayoutLayout);
        kartuLayoutLayout.setHorizontalGroup(
            kartuLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kartuLayoutLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(kartuLayoutt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CardLayout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );
        kartuLayoutLayout.setVerticalGroup(
            kartuLayoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kartuLayoutLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(kartuLayoutt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kartuLayoutLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(CardLayout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kartuLayout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kartuLayout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
java.awt.Window parentWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
    
    
    if (parentWindow instanceof filmproject.view.DashboardForm) {
        filmproject.view.DashboardForm induk = (filmproject.view.DashboardForm) parentWindow;
        
        
        induk.pindahKeDashboardUtama();
    }
        
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void cbActionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbActionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbActionActionPerformed

    private void cbCrimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbCrimeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbCrimeActionPerformed

    private void rbOngoingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbOngoingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbOngoingActionPerformed

    private void jRadioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton3ActionPerformed

    private void btnApplyFiltersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplyFiltersActionPerformed
         // TODO add your handling code here:
    }//GEN-LAST:event_btnApplyFiltersActionPerformed

    private void btnUserAccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserAccountActionPerformed
      
        btnDashboard.setBackground(new java.awt.Color(34, 34, 34));
        btnUserAccount.setBackground(new java.awt.Color(234, 32, 39)); 

        if (kartuLayout != null && kartuLayout.getLayout() instanceof java.awt.CardLayout) {
            ((java.awt.CardLayout) kartuLayout.getLayout()).show(kartuLayout, "cardUserAccount");
        }
        
        muatDataAccount();
    }//GEN-LAST:event_btnUserAccountActionPerformed

    private void cbDramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbDramaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbDramaActionPerformed

    private void cbFantasyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFantasyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbFantasyActionPerformed

    private void cbMysteryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMysteryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbMysteryActionPerformed

    private void cbRomanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbRomanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbRomanceActionPerformed

    private void btnTambahUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTambahUserActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel CardLayout;
    private javax.swing.JButton btnApplyFilters;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnTambahUser;
    private javax.swing.JButton btnUserAccount;
    private javax.swing.JCheckBox cbAction;
    private javax.swing.JCheckBox cbAdventurer;
    private javax.swing.JCheckBox cbComedy;
    private javax.swing.JCheckBox cbCrime;
    private javax.swing.JCheckBox cbDrama;
    private javax.swing.JCheckBox cbFantasy;
    private javax.swing.JCheckBox cbMystery;
    private javax.swing.JCheckBox cbRomance;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JPanel kartuLayout;
    private javax.swing.JPanel kartuLayoutt;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JRadioButton rbAll;
    private javax.swing.JRadioButton rbOngoing;
    private javax.swing.JScrollPane scrollPaneUser;
    private javax.swing.JTable tblUser;
    // End of variables declaration//GEN-END:variables
}
