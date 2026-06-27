package view;

import controller.StudentController;
import java.awt.event.ActionEvent;
import model.Student;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class StudentForm extends javax.swing.JFrame {
    StudentController controller = new StudentController();
    private int currentIndex = -1;
    private int selectedStudentID = -1;    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentForm.class.getName());
    private List<Student> currentList;

    public StudentForm() {
        initComponents();
            cmbProdi.removeAllItems();
            cmbProdi.addItem("Ilmu Komputer");
            cmbProdi.addItem("Teknologi Rekayasa Komputer");
            cmbProdi.addItem("Sistem Informasi");
            cmbProdi.addItem("Informatika");
            cmbProdi.addItem("Ilmu Pendidikan");
            cmbProdi.addItem("Algoritma");
            cmbProdi.addItem("Management");
            cmbProdi.addItem("Hukum");
            cmbProdi.addItem("PTI");
        btnDelate.addActionListener(e -> {
    if (selectedStudentID == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Pilih data yang ingin dihapus terlebih dahulu!");
        return;
    }
    
    int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
        "Yakin ingin menghapus data ini?", "Konfirmasi Hapus",
        javax.swing.JOptionPane.YES_NO_OPTION);
    
    if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
        controller.deleteStudent(selectedStudentID);
        loadStudentData();
        txtName.setText("");
        txtNim.setText("");
        txtNik.setText("");
        cmbProdi.setSelectedIndex(0);
        selectedStudentID = -1;
    }
}   );  
        loadStudentData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        textField1 = new java.awt.TextField();
        pnlInputData = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        jLabelName = new javax.swing.JLabel();
        jLabelNim = new javax.swing.JLabel();
        jLabelNik = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtNim = new javax.swing.JTextField();
        txtNik = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cmbProdi = new javax.swing.JComboBox<>();
        btnBatal = new javax.swing.JButton();
        btnDelate = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableStudents = new javax.swing.JTable();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnPrev = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();

        textField1.setText("textField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelTitle.setText("MASTER STUDENT");

        jLabelName.setText("Name");

        jLabelNim.setText("NIM");

        jLabelNik.setText("NIK");

        txtName.addActionListener(this::txtNameActionPerformed);

        txtNim.addActionListener(this::txtNimActionPerformed);

        txtNik.addActionListener(this::txtNikActionPerformed);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        jLabel1.setText("Prodi");

        cmbProdi.addActionListener(this::cmbProdiActionPerformed);

        btnBatal.setText("Batal");
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        btnDelate.setText("Delate");

        javax.swing.GroupLayout pnlInputDataLayout = new javax.swing.GroupLayout(pnlInputData);
        pnlInputData.setLayout(pnlInputDataLayout);
        pnlInputDataLayout.setHorizontalGroup(
            pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInputDataLayout.createSequentialGroup()
                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlInputDataLayout.createSequentialGroup()
                        .addComponent(btnBatal)
                        .addGap(28, 28, 28)
                        .addComponent(btnDelate)
                        .addGap(35, 35, 35)
                        .addComponent(btnSimpan))
                    .addGroup(pnlInputDataLayout.createSequentialGroup()
                        .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlInputDataLayout.createSequentialGroup()
                                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlInputDataLayout.createSequentialGroup()
                                        .addGap(19, 19, 19)
                                        .addComponent(jLabelName))
                                    .addGroup(pnlInputDataLayout.createSequentialGroup()
                                        .addGap(16, 16, 16)
                                        .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabelNim, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabelNik))))
                                .addGap(81, 81, 81)
                                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNim, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlInputDataLayout.createSequentialGroup()
                                        .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(pnlInputDataLayout.createSequentialGroup()
                                .addGap(236, 236, 236)
                                .addComponent(jLabelTitle)))
                        .addGap(18, 18, 18)
                        .addComponent(cmbProdi, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        pnlInputDataLayout.setVerticalGroup(
            pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInputDataLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabelTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelName)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(cmbProdi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNim)
                    .addComponent(txtNim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNik)
                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlInputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnBatal)
                    .addComponent(btnDelate))
                .addContainerGap(45, Short.MAX_VALUE))
        );

        tableStudents.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "NIM", "NIK", "Studi Program"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableStudents);

        txtCari.setText("Pencarian");
        txtCari.addActionListener(this::txtCariActionPerformed);

        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        btnPrev.setText("Prev");
        btnPrev.addActionListener(this::btnPrevActionPerformed);

        btnNext.setText("Next");
        btnNext.addActionListener(this::btnNextActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlInputData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCari))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnPrev)
                            .addGap(40, 40, 40)
                            .addComponent(btnNext))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 748, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(82, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(pnlInputData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNext)
                    .addComponent(btnPrev))
                .addContainerGap(214, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNimActionPerformed

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    private void txtNikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNikActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
    String cardID = txtNik.getText();
    String nim = txtNim.getText();
    String name = txtName.getText();
    String studiProgram = (String) cmbProdi.getSelectedItem();

    if (selectedStudentID == -1) {
        Student student = new Student(0, cardID, nim, name, studiProgram);
        int result = controller.addStudent(student);
        if (result == 1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            loadStudentData();
            txtName.setText("");
            txtNim.setText("");
            txtNik.setText("");
            cmbProdi.setSelectedIndex(0);
        } else if (result == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Data tidak lengkap! Nama, NIM, dan NIK wajib diisi.", 
                "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        } else if (result == -2) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "NIM sudah terdaftar! Gunakan NIM yang berbeda.", 
                "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
        } else {
        Student student = new Student(selectedStudentID, cardID, nim, name, studiProgram);
        int result = controller.updateStudent(student);
            if (result == 1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
            loadStudentData();
            txtName.setText("");
            txtNim.setText("");
            txtNik.setText("");
            cmbProdi.setSelectedIndex(0);
            selectedStudentID = -1;
        } else if (result == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Data tidak lengkap! Nama, NIM, dan NIK wajib diisi.", 
                "Peringatan", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }

    }//GEN-LAST:event_btnSimpanActionPerformed

    private void cmbProdiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProdiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbProdiActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
    txtName.setText("");
    txtNim.setText("");
    txtNik.setText("");
    cmbProdi.setSelectedIndex(0);
    selectedStudentID = -1;
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        
    String keyword = txtCari.getText().trim().toLowerCase();

    List<Student> all = controller.getStudents();
    List<Student> filtered = new java.util.ArrayList<>();

    for (Student s : all) {
        if (s.getName().toLowerCase().contains(keyword)
                || s.getNim().toLowerCase().contains(keyword)) {
            filtered.add(s);
        }
    }

    currentList = filtered;
    currentIndex = -1;

    DefaultTableModel model = (DefaultTableModel) tableStudents.getModel();
    model.setRowCount(0);
    for (Student s : filtered) {
        Object[] row = {
            s.getStudentID(),
            s.getName(),
            s.getNim(),
            s.getNik(),
            s.getStudiProgram()
        };
        model.addRow(row);
    }
    
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableStudents.getSelectedRow();
    if (index == -1) index = 0;
    else if (index < tableStudents.getRowCount() - 1) index++;
    else index = 0;

    tableStudents.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableStudents.getModel();
    selectedStudentID = (int) mdl.getValueAt(index, 0);
    txtName.setText((String) mdl.getValueAt(index, 1));
    txtNim.setText((String) mdl.getValueAt(index, 2));
    txtNik.setText((String) mdl.getValueAt(index, 3));
    cmbProdi.setSelectedItem((String) mdl.getValueAt(index, 4));

        
    }//GEN-LAST:event_btnNextActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevActionPerformed
    if (currentList == null || currentList.isEmpty()) return;
    int index = tableStudents.getSelectedRow();
    if (index == -1) index = 0;
    else if (index > 0) index--;
    else index = currentList.size() - 1;

    tableStudents.setRowSelectionInterval(index, index);
    javax.swing.table.DefaultTableModel mdl = (javax.swing.table.DefaultTableModel) tableStudents.getModel();
    selectedStudentID = (int) mdl.getValueAt(index, 0);
    txtName.setText((String) mdl.getValueAt(index, 1));
    txtNim.setText((String) mdl.getValueAt(index, 2));
    txtNik.setText((String) mdl.getValueAt(index, 3));
    cmbProdi.setSelectedItem((String) mdl.getValueAt(index, 4));

    }//GEN-LAST:event_btnPrevActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new StudentForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnDelate;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbProdi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelName;
    private javax.swing.JLabel jLabelNik;
    private javax.swing.JLabel jLabelNim;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlInputData;
    private javax.swing.JTable tableStudents;
    private java.awt.TextField textField1;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNik;
    private javax.swing.JTextField txtNim;
    // End of variables declaration//GEN-END:variables

    private void loadStudentData() {
        List<Student> students = controller.getStudents();
        currentList = students;
        currentIndex = -1;

        DefaultTableModel model = (DefaultTableModel) tableStudents.getModel();
        model.setRowCount(0);
        for (Student s : students) {
            Object[] row = {
                s.getStudentID(),
                s.getName(),
                s.getNim(),
                s.getNik(),
                s.getStudiProgram()
            };
            model.addRow(row);
        }
    }

    private void tampilkanStudentDiIndex(int index) {
        Student s = currentList.get(index);
        txtName.setText(s.getName());
        txtNim.setText(s.getNim());
        txtNik.setText(s.getNik());
        cmbProdi.setSelectedItem(s.getStudiProgram());
        selectedStudentID = s.getStudentID();
    }
}
