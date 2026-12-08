package week_05;

import javax.swing.JOptionPane;

/** SHA Hash - giao diện viết bằng code (thay cho GUI Builder của NetBeans). */
public class frm_SHA extends javax.swing.JFrame {

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SHA Hash");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 620, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Plaintext:");
        jLabel2.setBounds(20, 55, 100, 22);
        getContentPane().add(jLabel2);

        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(2);
        jScrollPane1 = new javax.swing.JScrollPane(txt_plaintext);
        jScrollPane1.setBounds(120, 55, 520, 60);
        getContentPane().add(jScrollPane1);

        btn_sha = new javax.swing.JButton("SHA Hash");
        btn_sha.setBounds(120, 125, 130, 30);
        btn_sha.addActionListener(evt -> btn_shaActionPerformed(evt));
        getContentPane().add(btn_sha);

        jLabel3 = new javax.swing.JLabel("SHA-1:");
        jLabel3.setBounds(20, 170, 100, 22);
        getContentPane().add(jLabel3);

        txt_sha1 = new javax.swing.JTextArea();
        txt_sha1.setLineWrap(true);
        txt_sha1.setRows(1);
        txt_sha1.setEditable(false);
        txt_sha1.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane2 = new javax.swing.JScrollPane(txt_sha1);
        jScrollPane2.setBounds(120, 165, 520, 40);
        getContentPane().add(jScrollPane2);

        jLabel4 = new javax.swing.JLabel("SHA-256:");
        jLabel4.setBounds(20, 215, 100, 22);
        getContentPane().add(jLabel4);

        txt_sha256 = new javax.swing.JTextArea();
        txt_sha256.setLineWrap(true);
        txt_sha256.setRows(1);
        txt_sha256.setEditable(false);
        txt_sha256.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane3 = new javax.swing.JScrollPane(txt_sha256);
        jScrollPane3.setBounds(120, 210, 520, 40);
        getContentPane().add(jScrollPane3);

        jLabel5 = new javax.swing.JLabel("SHA-512:");
        jLabel5.setBounds(20, 260, 100, 22);
        getContentPane().add(jLabel5);

        txt_sha512 = new javax.swing.JTextArea();
        txt_sha512.setLineWrap(true);
        txt_sha512.setRows(2);
        txt_sha512.setEditable(false);
        txt_sha512.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane4 = new javax.swing.JScrollPane(txt_sha512);
        jScrollPane4.setBounds(120, 255, 520, 60);
        getContentPane().add(jScrollPane4);

        lbl_status = new javax.swing.JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setBounds(120, 325, 520, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(660, 375));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JButton btn_sha;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt_sha1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea txt_sha256;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextArea txt_sha512;
    private javax.swing.JLabel lbl_status;
}