package week_05;

import java.security.cert.X509Certificate;
import javax.swing.JOptionPane;

/**
 * X.509 Certificate - giao diện viết bằng code (thay cho GUI Builder của
 * NetBeans).
 */
public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("X.509 Certificate");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 640, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("CN (tên miền):");
        jLabel2.setBounds(20, 58, 100, 22);
        getContentPane().add(jLabel2);

        txt_cn = new javax.swing.JTextField("lab5.local");
        txt_cn.setBounds(120, 55, 200, 28);
        getContentPane().add(txt_cn);

        jLabel3 = new javax.swing.JLabel("O (tổ chức):");
        jLabel3.setBounds(340, 58, 90, 22);
        getContentPane().add(jLabel3);

        txt_o = new javax.swing.JTextField("Truong Dai hoc");
        txt_o.setBounds(430, 55, 230, 28);
        getContentPane().add(txt_o);

        jLabel4 = new javax.swing.JLabel("OU (đơn vị):");
        jLabel4.setBounds(20, 95, 100, 22);
        getContentPane().add(jLabel4);

        txt_ou = new javax.swing.JTextField("Khoa CNTT");
        txt_ou.setBounds(120, 92, 200, 28);
        getContentPane().add(txt_ou);

        jLabel5 = new javax.swing.JLabel("L (thành phố):");
        jLabel5.setBounds(340, 95, 90, 22);
        getContentPane().add(jLabel5);

        txt_l = new javax.swing.JTextField("Ho Chi Minh");
        txt_l.setBounds(430, 92, 230, 28);
        getContentPane().add(txt_l);

        jLabel6 = new javax.swing.JLabel("ST (tỉnh):");
        jLabel6.setBounds(20, 132, 100, 22);
        getContentPane().add(jLabel6);

        txt_st = new javax.swing.JTextField("Ho Chi Minh");
        txt_st.setBounds(120, 129, 200, 28);
        getContentPane().add(txt_st);

        jLabel7 = new javax.swing.JLabel("C (quốc gia):");
        jLabel7.setBounds(340, 132, 90, 22);
        getContentPane().add(jLabel7);

        txt_c = new javax.swing.JTextField("VN");
        txt_c.setBounds(430, 129, 60, 28);
        getContentPane().add(txt_c);

        btn_generate = new javax.swing.JButton("Generate Certificate");
        btn_generate.setBounds(120, 170, 180, 30);
        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        getContentPane().add(btn_generate);

        btn_save = new javax.swing.JButton("Save Certificate");
        btn_save.setBounds(310, 170, 160, 30);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        getContentPane().add(btn_save);

        jLabel8 = new javax.swing.JLabel("Thông tin:");
        jLabel8.setBounds(20, 213, 100, 22);
        getContentPane().add(jLabel8);

        txt_info = new javax.swing.JTextArea();
        txt_info.setLineWrap(true);
        txt_info.setRows(6);
        txt_info.setEditable(false);
        txt_info.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane1 = new javax.swing.JScrollPane(txt_info);
        jScrollPane1.setBounds(120, 210, 540, 110);
        getContentPane().add(jScrollPane1);

        jLabel9 = new javax.swing.JLabel("PEM:");
        jLabel9.setBounds(20, 333, 100, 22);
        getContentPane().add(jLabel9);

        txt_certificate = new javax.swing.JTextArea();
        txt_certificate.setLineWrap(false);
        txt_certificate.setRows(8);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        jScrollPane2 = new javax.swing.JScrollPane(txt_certificate);
        jScrollPane2.setBounds(120, 330, 540, 150);
        getContentPane().add(jScrollPane2);

        lbl_status = new javax.swing.JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setBounds(120, 490, 540, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 540));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_cn;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txt_o;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txt_ou;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txt_l;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txt_st;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField txt_c;
    private javax.swing.JButton btn_generate;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_info;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txt_certificate;
    private javax.swing.JLabel lbl_status;
}