/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import javax.swing.*;
import java.awt.ActiveEvent;
/**
 *
 * @author havyt
 */
public class bai02 extends javax.swing.JFrame { 
    /**
     * Creates new form bai02
     */
    public bai02() {
        initComponents();
        jButton1.addActionListener(e -> dangkyInput());
        jButton2.addActionListener(e -> boquaForm());  
    }
    
    private void dangkyInput(){
        String name= txtNhapTen.getText().trim();
        boolean kynangSelected= knLvn.isSelected() || kngtiep.isSelected() || knthuyettrinh.isSelected();
        boolean sexSelected = gtNam.isSelected() || gtNu.isSelected();
        
        
        String major = boxNganh.getSelectedItem().toString();
        
        
        StringBuilder msg = new StringBuilder();
        if(major.isEmpty()) msg.append("- Vui lòng chọn ngành học! \n");
        if(name.isEmpty()) msg.append("- Vui lòng nhập đầy đủ họ tên! \n");
        if(!kynangSelected) msg.append("- Vui lòng chọn kỹ năng! \n");
        if(!sexSelected) msg.append("- Vui lòng chọn giới tính! \n");
        if(msg.length()>0){
            JOptionPane.showMessageDialog(this,msg.toString(), "Error", JOptionPane.WARNING_MESSAGE);
    }
        else{
            String hobbies = "";
            if(knthuyettrinh.isSelected()) hobbies += "Thuyết trình ";
            if(kngtiep.isSelected()) hobbies += "Giao tiếp ";
            if(knLvn.isSelected()) hobbies += "Làm việc nhóm ";
            hobbies = hobbies.replaceAll(",$", "");
            
            String sex = gtNam.isSelected() ? "Nam" : "Nữ";
             
            JOptionPane.showMessageDialog(this,
                        "Họ và tên: " + name + 
                        "\nGiới tính: " + sex +
                        "\nNgành học: "+ major +
                        "\nKỹ năng:" + hobbies,
                        "Student Info",
                        JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void boquaForm(){
        txtNhapTen.setText("");
        gtNam.setSelected(false);
        gtNu.setSelected(false);
        knLvn.setSelected(false);
        knthuyettrinh.setSelected(false);
        kngtiep.setSelected(false);
        boxNganh.setSelectedIndex(0);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jPanel1 = new javax.swing.JPanel();
        txtHoTen = new javax.swing.JLabel();
        txtGioiTinh = new javax.swing.JLabel();
        txtNganhHoc = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNhapTen = new javax.swing.JTextField();
        gtNam = new javax.swing.JRadioButton();
        gtNu = new javax.swing.JRadioButton();
        boxNganh = new javax.swing.JComboBox<>();
        knLvn = new javax.swing.JCheckBox();
        kngtiep = new javax.swing.JCheckBox();
        knthuyettrinh = new javax.swing.JCheckBox();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtHoTen.setText("Họ và tên: ");

        txtGioiTinh.setText("Giới tính: ");

        txtNganhHoc.setText("Ngành học: ");

        jLabel4.setText("Kĩ năng: ");

        gtNam.setText("Nam");

        gtNu.setText("Nữ");

        boxNganh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Công nghệ thông tin", "Khoa học máy tính", "Thiết kế đồ họa" }));

        knLvn.setText("Làm việc nhóm");

        kngtiep.setText("Giao tiếp");

        knthuyettrinh.setText("Thuyết trình");

        jButton1.setText("Đăng ký");

        jButton2.setText("Bỏ qua");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtGioiTinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNganhHoc, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE))
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(knthuyettrinh)
                            .addComponent(knLvn)
                            .addComponent(boxNganh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(gtNam, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(gtNu, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(kngtiep)
                            .addComponent(txtNhapTen, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jButton1)
                        .addGap(57, 57, 57)
                        .addComponent(jButton2)))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtHoTen)
                    .addComponent(txtNhapTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtGioiTinh)
                    .addComponent(gtNam)
                    .addComponent(gtNu))
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNganhHoc)
                    .addComponent(boxNganh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(knLvn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(kngtiep)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(knthuyettrinh)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new bai02().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxNganh;
    private javax.swing.JRadioButton gtNam;
    private javax.swing.JRadioButton gtNu;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JCheckBox knLvn;
    private javax.swing.JCheckBox kngtiep;
    private javax.swing.JCheckBox knthuyettrinh;
    private javax.swing.JLabel txtGioiTinh;
    private javax.swing.JLabel txtHoTen;
    private javax.swing.JLabel txtNganhHoc;
    private javax.swing.JTextField txtNhapTen;
    // End of variables declaration//GEN-END:variables
}
