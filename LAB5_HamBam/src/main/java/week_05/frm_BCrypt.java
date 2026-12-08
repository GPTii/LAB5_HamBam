package week_05;

import javax.swing.JOptionPane;

/**
 * BCrypt Password - giao diện viết bằng code (thay cho GUI Builder của
 * NetBeans).
 */
public class frm_BCrypt extends javax.swing.JFrame {

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BCrypt Password");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 620, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Username:");
        jLabel2.setBounds(20, 58, 100, 22);
        getContentPane().add(jLabel2);

        txt_user = new javax.swing.JTextField("sinhvien01");
        txt_user.setBounds(120, 55, 250, 28);
        getContentPane().add(txt_user);

        jLabel3 = new javax.swing.JLabel("Password:");
        jLabel3.setBounds(20, 96, 100, 22);
        getContentPane().add(jLabel3);

        txt_password = new javax.swing.JPasswordField();
        txt_password.setBounds(120, 93, 250, 28);
        getContentPane().add(txt_password);

        jLabel4 = new javax.swing.JLabel("(ít nhất 8 ký tự)");
        jLabel4.setBounds(380, 96, 250, 22);
        getContentPane().add(jLabel4);

        btn_hash = new javax.swing.JButton("Hash Password");
        btn_hash.setBounds(120, 131, 140, 30);
        btn_hash.addActionListener(evt -> btn_hashActionPerformed(evt));
        getContentPane().add(btn_hash);

        btn_verify = new javax.swing.JButton("Verify Password");
        btn_verify.setBounds(270, 131, 150, 30);
        btn_verify.addActionListener(evt -> btn_verifyActionPerformed(evt));
        getContentPane().add(btn_verify);

        jLabel5 = new javax.swing.JLabel("BCrypt hash:");
        jLabel5.setBounds(20, 175, 100, 22);
        getContentPane().add(jLabel5);

        txt_hash = new javax.swing.JTextArea();
        txt_hash.setLineWrap(true);
        txt_hash.setRows(2);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane1 = new javax.swing.JScrollPane(txt_hash);
        jScrollPane1.setBounds(120, 172, 520, 46);
        getContentPane().add(jScrollPane1);

        btn_register = new javax.swing.JButton("Register SQL");
        btn_register.setBounds(120, 228, 140, 30);
        btn_register.addActionListener(evt -> btn_registerActionPerformed(evt));
        getContentPane().add(btn_register);

        btn_login = new javax.swing.JButton("Login SQL");
        btn_login.setBounds(270, 228, 150, 30);
        btn_login.addActionListener(evt -> btn_loginActionPerformed(evt));
        getContentPane().add(btn_login);

        jLabel6 = new javax.swing.JLabel("Kết quả:");
        jLabel6.setBounds(20, 276, 100, 22);
        getContentPane().add(jLabel6);

        lbl_result = new javax.swing.JLabel("");
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        lbl_result.setBounds(120, 268, 380, 38);
        getContentPane().add(lbl_result);

        lbl_status = new javax.swing.JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setBounds(120, 312, 520, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(660, 360));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText(
                    "Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (PostgreSQL chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi PostgreSQL: " + ex.getMessage(),
                    "Lỗi PostgreSQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi PostgreSQL: " + ex.getMessage(),
                    "Lỗi PostgreSQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_user;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_hash;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_login;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
}