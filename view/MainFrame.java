package view;


public class MainFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());

    public MainFrame() {
        initComponents();
        jCheckBoxMenuItemDosen.addActionListener(e -> new view.LecturerForm().setVisible(true));
        jCheckBoxMenuItemMataKuliah.addActionListener(e -> new view.CourseForm().setVisible(true));
    }
    
    


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItemDosen = new javax.swing.JMenu();
        jCheckBoxMenuItemMahasiswa = new javax.swing.JCheckBoxMenuItem();
        jCheckBoxMenuItemDosen = new javax.swing.JCheckBoxMenuItem();
        jCheckBoxMenuItemMataKuliah = new javax.swing.JCheckBoxMenuItem();
        jCheckBoxMenuItemKrs = new javax.swing.JCheckBoxMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenuItemDosen.setText("Data");

        jCheckBoxMenuItemMahasiswa.setSelected(true);
        jCheckBoxMenuItemMahasiswa.setText("Mahasiswa");
        jCheckBoxMenuItemMahasiswa.addActionListener(this::jCheckBoxMenuItemMahasiswaActionPerformed);
        jMenuItemDosen.add(jCheckBoxMenuItemMahasiswa);

        jCheckBoxMenuItemDosen.setSelected(true);
        jCheckBoxMenuItemDosen.setText("Dosen");
        jMenuItemDosen.add(jCheckBoxMenuItemDosen);

        jCheckBoxMenuItemMataKuliah.setSelected(true);
        jCheckBoxMenuItemMataKuliah.setText("Mata Kuliah");
        jMenuItemDosen.add(jCheckBoxMenuItemMataKuliah);

        jCheckBoxMenuItemKrs.setSelected(true);
        jCheckBoxMenuItemKrs.setText("KRS");
        jCheckBoxMenuItemKrs.addActionListener(this::jCheckBoxMenuItemKrsActionPerformed);
        jMenuItemDosen.add(jCheckBoxMenuItemKrs);

        jMenuBar1.add(jMenuItemDosen);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 668, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 249, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jCheckBoxMenuItemMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxMenuItemMahasiswaActionPerformed
          new view.StudentForm().setVisible(true);
    }//GEN-LAST:event_jCheckBoxMenuItemMahasiswaActionPerformed

    private void jCheckBoxMenuItemKrsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxMenuItemKrsActionPerformed
         new InputNilai().setVisible(true);
    }//GEN-LAST:event_jCheckBoxMenuItemKrsActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItemDosen;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItemKrs;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItemMahasiswa;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItemMataKuliah;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuItemDosen;
    // End of variables declaration//GEN-END:variables
}