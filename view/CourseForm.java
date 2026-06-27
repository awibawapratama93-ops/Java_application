package view;

public class CourseForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CourseForm.class.getName());
    
    controller.CourseController controller = new controller.CourseController();
    private int currentIndex = -1;
    private int selectedCourseID = -1;
    private java.util.List<model.Course> currentList;
    
    public CourseForm() {
    initComponents();
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    loadCourseData();

    btnSimpan.addActionListener(e -> btnSimpanActionPerformed());
    btnBatal.addActionListener(e -> btnBatalActionPerformed());
    btnHapus.addActionListener(e -> btnHapusActionPerformed());
    btnPrev.addActionListener(e -> btnPrevActionPerformed());
    btnNext.addActionListener(e -> btnNextActionPerformed());
    btnCari.addActionListener(e -> btnCariActionPerformed());
    
    txtCari.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusGained(java.awt.event.FocusEvent e) {
        if (txtCari.getText().equals("Pencarian")) {
            txtCari.setText("");
        }
    }
    @Override
    public void focusLost(java.awt.event.FocusEvent e) {
        if (txtCari.getText().isEmpty()) {
            txtCari.setText("Pencarian");
        }
    }
});
    
    tableCourses.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        int row = tableCourses.getSelectedRow();
        if (row == -1) return;
        currentIndex = row;
        javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
        selectedCourseID = (int) mdl.getValueAt(row, 0);
        txtCode.setText((String) mdl.getValueAt(row, 1));
        txtName.setText((String) mdl.getValueAt(row, 2));
        txtSks.setText(String.valueOf(mdl.getValueAt(row, 3)));
        txtSemester.setText((String) mdl.getValueAt(row, 4));
    }
});
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCode = new javax.swing.JTextField();
        jLabelName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabelSks = new javax.swing.JLabel();
        jLabelSemester = new javax.swing.JLabel();
        txtSks = new javax.swing.JTextField();
        txtSemester = new javax.swing.JTextField();
        btnBatal = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCourses = new javax.swing.JTable();
        btnPrev = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("MASTER MATAKULIAH");

        jLabel2.setText("Kode");

        jLabelName.setText("Nama");

        jLabelSks.setText("SKS");

        jLabelSemester.setText("Semester");

        btnBatal.setText("Batal");

        btnHapus.setText("Hapus");

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabelName, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelSks, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelSemester))
                        .addGap(58, 58, 58)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtCode)
                            .addComponent(txtName)
                            .addComponent(txtSks)
                            .addComponent(txtSemester)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(btnBatal)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus)
                        .addGap(18, 18, 18)
                        .addComponent(btnSimpan)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelName)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSks)
                    .addComponent(txtSks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSemester)
                    .addComponent(txtSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal)
                    .addComponent(btnHapus)
                    .addComponent(btnSimpan))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        txtCari.setText("Pencarian");

        btnCari.setText("Cari");

        tableCourses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Kode", "Nama", "SKS", "Semester"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tableCourses);

        btnPrev.setText("<< Prev");

        btnNext.setText("Next >>");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnCari))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(276, 276, 276)
                        .addComponent(btnPrev)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNext)))
                .addContainerGap(430, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addGap(26, 26, 26)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrev)
                    .addComponent(btnNext))
                .addContainerGap(231, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
    String keyword = txtCari.getText().trim().toLowerCase();
    if (keyword.isEmpty() || keyword.equals("pencarian")) {
        loadCourseData();
        return;
    }

    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
    mdl.setRowCount(0);

    for (model.Course c : currentList) {
        if (c.getCode().toLowerCase().contains(keyword) ||
            c.getCourseName().toLowerCase().contains(keyword) ||
            c.getSemester().toLowerCase().contains(keyword)) {
            mdl.addRow(new Object[]{
                c.getCourseID(),
                c.getCode(),
                c.getCourseName(),
                c.getSKS(),
                c.getSemester()
            });
        }
    }

    if (mdl.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Data tidak ditemukan.", "Pencarian",
            javax.swing.JOptionPane.INFORMATION_MESSAGE);
        loadCourseData();
    }
    
    }//GEN-LAST:event_btnSimpanActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new CourseForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelName;
    private javax.swing.JLabel jLabelSemester;
    private javax.swing.JLabel jLabelSks;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tableCourses;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtCode;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSemester;
    private javax.swing.JTextField txtSks;
    // End of variables declaration//GEN-END:variables

    private void loadCourseData() {
        currentList = controller.getCourses();
        javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
        mdl.setRowCount(0);
            for (model.Course c : currentList) {
            mdl.addRow(new Object[]{
            c.getCourseID(),
            c.getCode(),
            c.getCourseName(),
            c.getSKS(),
            c.getSemester()
            });
        }
    }

    private void btnSimpanActionPerformed() {
    String code = txtCode.getText().trim();
    String name = txtName.getText().trim();
    String sksText = txtSks.getText().trim();
    String semester = txtSemester.getText().trim();

    int sks;
    try {
        sks = Integer.parseInt(sksText);
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "SKS harus berupa angka!", "Peringatan",
            javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
        "Data yang akan disimpan:\n" +
        "Kode     : " + code + "\n" +
        "Nama     : " + name + "\n" +
        "SKS      : " + sks + "\n" +
        "Semester : " + semester + "\n\n" +
        "Apakah data sudah benar?",
        "Konfirmasi Simpan",
        javax.swing.JOptionPane.YES_NO_OPTION);

    if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
        if (selectedCourseID == -1) {
            model.Course newCourse = new model.Course(0, code, name, sks, semester);
            int result = controller.addCourse(newCourse);
            if (result == 1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                loadCourseData();
                btnBatalActionPerformed();
            } else if (result == -1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Data tidak lengkap! Kode dan Nama wajib diisi.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            } else if (result == -2) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Kode matakuliah sudah terdaftar! Gunakan kode yang berbeda.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            } else if (result == -3) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "SKS harus lebih dari 0!",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        } else {
            model.Course updatedCourse = new model.Course(selectedCourseID, code, name, sks, semester);
            int result = controller.updateCourse(updatedCourse);
            if (result == 1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
                loadCourseData();
                btnBatalActionPerformed();
            } else if (result == -1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Data tidak lengkap! Kode dan Nama wajib diisi.",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            } else if (result == -3) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "SKS harus lebih dari 0!",
                    "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}   

    private void btnBatalActionPerformed() {
    txtCode.setText("");
    txtName.setText("");
    txtSks.setText("");
    txtSemester.setText("");
    selectedCourseID = -1;
    tableCourses.clearSelection();

    }

    private void btnHapusActionPerformed() {
        if (selectedCourseID == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
            "Pilih data yang ingin dihapus terlebih dahulu.", "Peringatan",
            javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin menghapus data ini?",
            "Konfirmasi Hapus",
            javax.swing.JOptionPane.YES_NO_OPTION);
    if (confirm != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    controller.deleteCourse(selectedCourseID);
    javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
    loadCourseData();
    btnBatalActionPerformed();

    }

    private void btnPrevActionPerformed() {
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableCourses.getSelectedRow();
    if (index == -1) index = 0;
    else if (index > 0) index--;
    else index = currentList.size() - 1;

    tableCourses.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
    selectedCourseID = (int) mdl.getValueAt(index, 0);
    txtCode.setText((String) mdl.getValueAt(index, 1));
    txtName.setText((String) mdl.getValueAt(index, 2));
    txtSks.setText(String.valueOf(mdl.getValueAt(index, 3)));
    txtSemester.setText((String) mdl.getValueAt(index, 4));
    }

    private void btnNextActionPerformed() {
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableCourses.getSelectedRow();
    if (index == -1) index = 0;
    else if (index < tableCourses.getRowCount() - 1) index++;
    else index = 0;

    tableCourses.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
    selectedCourseID = (int) mdl.getValueAt(index, 0);
    txtCode.setText((String) mdl.getValueAt(index, 1));
    txtName.setText((String) mdl.getValueAt(index, 2));
    txtSks.setText(String.valueOf(mdl.getValueAt(index, 3)));
    txtSemester.setText((String) mdl.getValueAt(index, 4));
    }

    private void tampilDataKe(int currentIndex) {
        int idx = 0;
    model.Course c = currentList.get(idx);
    selectedCourseID = c.getCourseID();
    txtCode.setText(c.getCode());
    txtName.setText(c.getCourseName());
    txtSks.setText(String.valueOf(c.getSKS()));
    txtSemester.setText(c.getSemester());
    tableCourses.setRowSelectionInterval(idx, idx);
    }

    private void btnCariActionPerformed() {
    String keyword = txtCari.getText().trim().toLowerCase();
    if (keyword.isEmpty() || keyword.equals("pencarian")) {
        loadCourseData();
        return;
    }

    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableCourses.getModel();
    mdl.setRowCount(0);

    for (model.Course c : currentList) {
        if (c.getCode().toLowerCase().contains(keyword) ||
            c.getCourseName().toLowerCase().contains(keyword) ||
            c.getSemester().toLowerCase().contains(keyword)) {
            mdl.addRow(new Object[]{
                c.getCourseID(),
                c.getCode(),
                c.getCourseName(),
                c.getSKS(),
                c.getSemester()
            });
        }
    }

    if (mdl.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Data tidak ditemukan.", "Pencarian",
            javax.swing.JOptionPane.INFORMATION_MESSAGE);
        loadCourseData();
    }
}

}