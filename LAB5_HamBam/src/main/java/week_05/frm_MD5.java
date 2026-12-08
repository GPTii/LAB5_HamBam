package week_05;

import javax.swing.JOptionPane;

/** MD5 Hash - giao diện viết bằng code (thay cho GUI Builder của NetBeans). */
public class frm_MD5 extends javax.swing.JFrame {

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("MD5 Hash");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("HÀM BĂM MD5");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 620, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Plaintext:");
        jLabel2.setBounds(20, 55, 100, 22);
        getContentPane().add(jLabel2);

        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(3);
        jScrollPane1 = new javax.swing.JScrollPane(txt_plaintext);
        jScrollPane1.setBounds(120, 55, 520, 70);
        getContentPane().add(jScrollPane1);

        btn_md5 = new javax.swing.JButton("MD5 Hash");
        btn_md5.setBounds(120, 135, 130, 30);
        btn_md5.addActionListener(evt -> btn_md5ActionPerformed(evt));
        getContentPane().add(btn_md5);

        jLabel3 = new javax.swing.JLabel("(kết quả: 128 bit = 32 ký tự HEX)");
        jLabel3.setBounds(260, 139, 380, 22);
        getContentPane().add(jLabel3);

        jLabel4 = new javax.swing.JLabel("MD5:");
        jLabel4.setBounds(20, 178, 100, 22);
        getContentPane().add(jLabel4);

        txt_hash = new javax.swing.JTextField("");
        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        txt_hash.setBounds(120, 175, 520, 28);
        getContentPane().add(txt_hash);

        lbl_status = new javax.swing.JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        lbl_status.setBounds(120, 213, 520, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(660, 260));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JButton btn_md5;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JLabel lbl_status;
}