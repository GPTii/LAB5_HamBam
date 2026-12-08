package week_05;

/**
 * LAB 5 - Hàm băm - giao diện viết bằng code (thay cho GUI Builder của
 * NetBeans).
 */
public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 5 - Hàm băm");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        jLabel1.setBounds(20, 10, 640, 38);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Chọn bài để mở form tương ứng:");
        jLabel2.setBounds(20, 50, 640, 22);
        getContentPane().add(jLabel2);

        btn_md5 = new javax.swing.JButton("5.1 MD5");
        btn_md5.setBounds(20, 80, 200, 30);
        btn_md5.addActionListener(evt -> btn_md5ActionPerformed(evt));
        getContentPane().add(btn_md5);

        btn_sha = new javax.swing.JButton("5.2 SHA");
        btn_sha.setBounds(235, 80, 200, 30);
        btn_sha.addActionListener(evt -> btn_shaActionPerformed(evt));
        getContentPane().add(btn_sha);

        btn_file = new javax.swing.JButton("5.3 File Hash");
        btn_file.setBounds(450, 80, 200, 30);
        btn_file.addActionListener(evt -> btn_fileActionPerformed(evt));
        getContentPane().add(btn_file);

        btn_ssl = new javax.swing.JButton("5.4 Chứng chỉ X.509");
        btn_ssl.setBounds(20, 125, 200, 30);
        btn_ssl.addActionListener(evt -> btn_sslActionPerformed(evt));
        getContentPane().add(btn_ssl);

        btn_bcrypt = new javax.swing.JButton("5.5 BCrypt");
        btn_bcrypt.setBounds(235, 125, 200, 30);
        btn_bcrypt.addActionListener(evt -> btn_bcryptActionPerformed(evt));
        getContentPane().add(btn_bcrypt);

        btn_sql = new javax.swing.JButton("Kết nối PostgreSQL");
        btn_sql.setBounds(450, 125, 200, 30);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        getContentPane().add(btn_sql);

        btn_history = new javax.swing.JButton("Xem lịch sử băm");
        btn_history.setBounds(20, 170, 200, 30);
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        getContentPane().add(btn_history);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 220));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton btn_md5;
    private javax.swing.JButton btn_sha;
    private javax.swing.JButton btn_file;
    private javax.swing.JButton btn_ssl;
    private javax.swing.JButton btn_bcrypt;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
}