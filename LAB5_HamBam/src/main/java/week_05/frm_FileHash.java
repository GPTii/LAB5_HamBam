package week_05;

import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 * File Hash - SHA-256 - giao diện viết bằng code (thay cho GUI Builder của
 * NetBeans).
 */
public class frm_FileHash extends javax.swing.JFrame {

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("File Hash - SHA-256");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 620, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Tệp:");
        jLabel2.setBounds(20, 58, 100, 22);
        getContentPane().add(jLabel2);

        txt_path = new javax.swing.JTextField("");
        txt_path.setBounds(120, 55, 400, 28);
        getContentPane().add(txt_path);

        btn_choose = new javax.swing.JButton("Choose File");
        btn_choose.setBounds(530, 54, 110, 30);
        btn_choose.addActionListener(evt -> btn_chooseActionPerformed(evt));
        getContentPane().add(btn_choose);

        btn_hash = new javax.swing.JButton("File Hash");
        btn_hash.setBounds(120, 95, 110, 30);
        btn_hash.addActionListener(evt -> btn_hashActionPerformed(evt));
        getContentPane().add(btn_hash);

        btn_save = new javax.swing.JButton("Save Hash");
        btn_save.setBounds(240, 95, 110, 30);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        getContentPane().add(btn_save);

        btn_verify = new javax.swing.JButton("Verify Hash");
        btn_verify.setBounds(360, 95, 120, 30);
        btn_verify.addActionListener(evt -> btn_verifyActionPerformed(evt));
        getContentPane().add(btn_verify);

        jLabel3 = new javax.swing.JLabel("SHA-256:");
        jLabel3.setBounds(20, 143, 100, 22);
        getContentPane().add(jLabel3);

        txt_hash = new javax.swing.JTextField("");
        txt_hash.setEditable(false);
        txt_hash.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        txt_hash.setBounds(120, 140, 520, 28);
        getContentPane().add(txt_hash);

        jLabel4 = new javax.swing.JLabel("Kết quả:");
        jLabel4.setBounds(20, 186, 100, 22);
        getContentPane().add(jLabel4);

        lbl_result = new javax.swing.JLabel("");
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        lbl_result.setBounds(120, 178, 300, 41);
        getContentPane().add(lbl_result);

        lbl_status = new javax.swing.JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setBounds(120, 225, 520, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(660, 275));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(
                    ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_path;
    private javax.swing.JButton btn_choose;
    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txt_hash;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lbl_result;
    private javax.swing.JLabel lbl_status;
}