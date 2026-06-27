package view;

public class LecturerForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LecturerForm.class.getName());
    
    controller.LecturerController controller = new controller.LecturerController();
    private int selectedLecturerID = -1;
    private java.util.List<model.Lecturer> currentList;
    
    public LecturerForm() {
    initComponents();
    loadLecturerData();

    btnSimpan.addActionListener(e -> btnSimpanActionPerformed());
    btnBatal.addActionListener(e -> btnBatalActionPerformed());
    btnHapus.addActionListener(e -> btnHapusActionPerformed());
    btnPrev.addActionListener(e -> btnPrevActionPerformed());
    btnNext.addActionListener(e -> btnNextActionPerformed());

    tableLecturers.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = tableLecturers.getSelectedRow();
        if (row == -1) return;
        javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
        selectedLecturerID = (int) mdl.getValueAt(row, 0);
        txtName.setText((String) mdl.getValueAt(row, 1));
        txtNik.setText((String) mdl.getValueAt(row, 2));
        txtNidn.setText((String) mdl.getValueAt(row, 3));
        txtExpertise.setText((String) mdl.getValueAt(row, 4)); 
        }
    });
}
    // </editor-fold>

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        jLabelName = new javax.swing.JLabel();
        jLabelNik = new javax.swing.JLabel();
        jLabelNidn = new javax.swing.JLabel();
        jLabelExpertise = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtNik = new javax.swing.JTextField();
        txtNidn = new javax.swing.JTextField();
        txtExpertise = new javax.swing.JTextField();
        btnBatal = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableLecturers = new javax.swing.JTable();
        btnPrev = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelTitle.setText("MASTER DOSEN");

        jLabelName.setText("Nama");

        jLabelNik.setText("NIK");

        jLabelNidn.setText("NIDN");

        jLabelExpertise.setText("Keahlian");

        btnBatal.setText("Batal");

        btnHapus.setText("Delate");

        btnSimpan.setText("Simpan");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnBatal)
                        .addGap(46, 46, 46))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelExpertise)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabelNik, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabelName, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabelNidn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(75, 75, 75)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtName)
                    .addComponent(txtNik)
                    .addComponent(txtNidn)
                    .addComponent(txtExpertise, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(btnHapus)))
                .addGap(32, 32, 32)
                .addComponent(btnSimpan)
                .addContainerGap(42, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabelTitle)
                .addGap(161, 161, 161))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabelTitle)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabelName)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jLabelNik)))
                        .addGap(18, 18, 18)
                        .addComponent(jLabelNidn))
                    .addComponent(txtNidn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtExpertise, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelExpertise))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnHapus)
                    .addComponent(btnSimpan))
                .addContainerGap(41, Short.MAX_VALUE))
        );

        txtCari.setText("Pencarian");

        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        tableLecturers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama", "NIK", "NIDN", "Keahlian"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableLecturers);

        btnPrev.setText("<< Prev ");

        btnNext.setText("Next >>");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(99, 99, 99)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(btnCari))
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(313, 313, 313)
                        .addComponent(btnPrev)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                        .addComponent(btnNext)))
                .addContainerGap(464, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrev)
                    .addComponent(btnNext))
                .addContainerGap(103, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        String keyword = txtCari.getText().trim().toLowerCase();
        java.util.List<model.Lecturer> all = controller.getLecturers();
        java.util.List<model.Lecturer> filtered = new java.util.ArrayList<>();

        for (model.Lecturer l : all) {
            if (l.getName().toLowerCase().contains(keyword)
                || l.getNidn().toLowerCase().contains(keyword)) {
            filtered.add(l);
            }
        }

        currentList = filtered;
        javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
        mdl.setRowCount(0);
        for (model.Lecturer l : filtered) {
        mdl.addRow(new Object[]{
            l.getLecturerID(), l.getName(), l.getNik(), l.getNidn(), l.getBidangKeahlian()
            });
        }
    
    }//GEN-LAST:event_btnCariActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        java.awt.EventQueue.invokeLater(() -> new LecturerForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabelExpertise;
    private javax.swing.JLabel jLabelName;
    private javax.swing.JLabel jLabelNidn;
    private javax.swing.JLabel jLabelNik;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableLecturers;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtExpertise;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNidn;
    private javax.swing.JTextField txtNik;
    // End of variables declaration//GEN-END:variables

    private void loadLecturerData() {
    java.util.List<model.Lecturer> list = controller.getLecturers();
    currentList = list;

    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
    mdl.setRowCount(0);
    for (model.Lecturer l : list) {
        mdl.addRow(new Object[]{
            l.getLecturerID(), l.getName(), l.getNik(), l.getNidn(), l.getBidangKeahlian()
        });
    }
}

    private void btnSimpanActionPerformed() {
    String name = txtName.getText().trim();
    String nik = txtNik.getText().trim();
    String nidn = txtNidn.getText().trim();
    String expertise = txtExpertise.getText().trim();

    int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
        "Data yang akan disimpan:\n" +
        "Nama     : " + name + "\n" +
        "NIK      : " + nik + "\n" +
        "NIDN     : " + nidn + "\n" +
        "Keahlian : " + expertise + "\n\n" +
        "Apakah data sudah benar?",
        "Konfirmasi Simpan",
        javax.swing.JOptionPane.YES_NO_OPTION);

    if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
        if (selectedLecturerID == -1) {
            model.Lecturer l = new model.Lecturer(nik, nidn, name);
            l.setBidangKeahlian(expertise);
            int result = controller.addLecturer(l);
            if (result == 1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                loadLecturerData();
                clearForm();
            } else if (result == -1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Data tidak lengkap! Nama, NIK, dan NIDN wajib diisi.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            } else if (result == -2) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "NIDN sudah terdaftar! Gunakan NIDN yang berbeda.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        } else {
            model.Lecturer l = new model.Lecturer(selectedLecturerID, nik, nidn, name);
            l.setBidangKeahlian(expertise);
            int result = controller.updateLecturer(l);
            if (result == 1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
                loadLecturerData();
                clearForm();
                selectedLecturerID = -1;
            } else if (result == -1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Data tidak lengkap! Nama, NIK, dan NIDN wajib diisi.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}


    private void btnBatalActionPerformed() {
        clearForm();
        selectedLecturerID = -1;
    }

    private void btnPrevActionPerformed() {
    System.out.println("Prev clicked");
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableLecturers.getSelectedRow();
    if (index == -1) index = 0;
    else if (index > 0) index--;
    else index = currentList.size() - 1;
    
    tableLecturers.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
    selectedLecturerID = (int) mdl.getValueAt(index, 0);
    txtName.setText((String) mdl.getValueAt(index, 1));
    txtNik.setText((String) mdl.getValueAt(index, 2));
    txtNidn.setText((String) mdl.getValueAt(index, 3));
    txtExpertise.setText((String) mdl.getValueAt(index, 4));
}

    private void btnCariActionPerformed() {
    String keyword = txtCari.getText().trim().toLowerCase();
    java.util.List<model.Lecturer> all = controller.getLecturers();
    java.util.List<model.Lecturer> filtered = new java.util.ArrayList<>();

    for (model.Lecturer l : all) {
        if (l.getName().toLowerCase().contains(keyword)
                || l.getNidn().toLowerCase().contains(keyword)) {
            filtered.add(l);
        }
    }

    currentList = filtered;
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
    mdl.setRowCount(0);
    for (model.Lecturer l : filtered) {
        mdl.addRow(new Object[]{
            l.getLecturerID(), l.getName(), l.getNik(), l.getNidn(), l.getBidangKeahlian()
        });
    }
}

    private void btnNextActionPerformed() {
    System.out.println("Next clicked");
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableLecturers.getSelectedRow();
    if (index == -1) index = 0;
    else if (index < tableLecturers.getRowCount() - 1) index++;
    else index = 0;
    
    tableLecturers.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableLecturers.getModel();
    selectedLecturerID = (int) mdl.getValueAt(index, 0);
    txtName.setText((String) mdl.getValueAt(index, 1));
    txtNik.setText((String) mdl.getValueAt(index, 2));
    txtNidn.setText((String) mdl.getValueAt(index, 3));
    txtExpertise.setText((String) mdl.getValueAt(index, 4));
     
}


    private void btnHapusActionPerformed() {
            if (selectedLecturerID == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
        return;
    }

    int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
        "Yakin ingin menghapus data ini?", "Konfirmasi Hapus",
        javax.swing.JOptionPane.YES_NO_OPTION);

    if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
        controller.deleteLecturer(selectedLecturerID);
        loadLecturerData();
        clearForm();
        selectedLecturerID = -1;
    }
}

    private void clearForm() {
    txtName.setText("");
    txtNik.setText("");
    txtNidn.setText("");
    txtExpertise.setText("");
    }

}
