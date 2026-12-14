/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package app_uas;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import koneksi.koneksi;

/**
 *
 * @author lenov
 */
public class MenuUtama extends javax.swing.JFrame {

    /**
     * Creates new form MenuUtama
     */
    private formInput frmInput;
    
    public MenuUtama(String user) {
        initComponents();
        susunLayout();
        setSize(1000, 650);
        setLocationRelativeTo(null);
        lblWelcome.setText("Selamat datang, " + user);
        muatStatistik();
        mulaiJam();
    }
    
    void muatStatistik() {
        try (Connection c = koneksi.getKoneksi();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT COUNT(*), COALESCE(SUM(stok),0), COALESCE(SUM(stok<=10),0), "
               + "COALESCE(SUM(tgl_kadaluarsa<=DATE_ADD(CURDATE(), INTERVAL 90 DAY)),0) FROM tb_obat")) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lblJmlItem.setText(String.valueOf(rs.getInt(1)));
                lblJmlStok.setText(String.valueOf(rs.getInt(2)));
                lblStokMenipis.setText(String.valueOf(rs.getInt(3)));
                lblHampirExp.setText(String.valueOf(rs.getInt(4)));
            }
        } catch (Exception e) {
            lblJmlItem.setText("-");
            lblJmlStok.setText("-");
            lblStokMenipis.setText("-");
            lblHampirExp.setText("-");
        }
    }

    private void mulaiJam() {
        javax.swing.Timer t = new javax.swing.Timer(1000, e -> lblWaktu.setText(
            new java.text.SimpleDateFormat("EEEE, dd MMMM yyyy  HH:mm:ss", new java.util.Locale("id", "ID"))
                .format(new java.util.Date())));
        t.setInitialDelay(0);
        t.start();
    }
    
    private void isiKartu(javax.swing.JPanel kartu, javax.swing.JLabel angka, javax.swing.JLabel caption) {
        kartu.removeAll();
        kartu.setLayout(new java.awt.GridLayout(2, 1));
        angka.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        angka.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        caption.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        caption.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        caption.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        kartu.add(angka);
        kartu.add(caption);
    }

    private void susunLayout() {
        int tengah = javax.swing.SwingConstants.CENTER;

        // Header: lblJudul adalah JPanel, isinya jLabel1 (judul) dan jLabel2 (tagline)
        lblJudul.removeAll();
        lblJudul.setLayout(new java.awt.GridLayout(2, 1));
        lblJudul.setPreferredSize(new java.awt.Dimension(100, 120));
        jLabel1.setHorizontalAlignment(tengah);
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 30));
        jLabel2.setHorizontalAlignment(tengah);
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
        lblJudul.add(jLabel1);
        lblJudul.add(jLabel2);

        // Footer: jPanel3 (ganti teks dengan nama dan NIM aslimu)
        jPanel3.removeAll();
        jPanel3.setLayout(new java.awt.GridLayout(1, 1));
        jPanel3.setPreferredSize(new java.awt.Dimension(100, 50));
        javax.swing.JLabel lblNama = new javax.swing.JLabel("Aryani - 241011750111", tengah);
        lblNama.setForeground(java.awt.Color.WHITE);
        lblNama.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jPanel3.add(lblNama);

        // Kartu statistik
        isiKartu(pnlKartu1, lblJmlItem, jLabel3);
        isiKartu(pnlKartu2, lblJmlStok, jLabel4);
        isiKartu(pnlKartu3, lblStokMenipis, jLabel5);
        isiKartu(pnlKartu4, lblHampirExp, jLabel6);
        javax.swing.JPanel kartuWrap = new javax.swing.JPanel(new java.awt.GridLayout(1, 4, 20, 0));
        kartuWrap.setOpaque(false);
        kartuWrap.setPreferredSize(new java.awt.Dimension(100, 150));
        kartuWrap.add(pnlKartu1);
        kartuWrap.add(pnlKartu2);
        kartuWrap.add(pnlKartu3);
        kartuWrap.add(pnlKartu4);

        // Tombol
        javax.swing.JPanel tombolWrap = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 20, 0));
        tombolWrap.setOpaque(false);
        tombolWrap.setPreferredSize(new java.awt.Dimension(100, 80));
        tombolWrap.add(btnDataObat);
        tombolWrap.add(btnLogout);

        javax.swing.JPanel tengahWrap = new javax.swing.JPanel(new java.awt.BorderLayout(0, 30));
        tengahWrap.setOpaque(false);
        tengahWrap.add(kartuWrap, java.awt.BorderLayout.NORTH);
        tengahWrap.add(tombolWrap, java.awt.BorderLayout.SOUTH);

        javax.swing.JPanel pusat = new javax.swing.JPanel(new java.awt.GridBagLayout());
        pusat.setOpaque(false);
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.weightx = 1;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        pusat.add(tengahWrap, gbc);

        // Sambutan dan jam
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblWelcome.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        lblWelcome.setForeground(new java.awt.Color(11, 93, 82));
        lblWaktu.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblWaktu.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        javax.swing.JPanel sambutan = new javax.swing.JPanel(new java.awt.GridLayout(2, 1));
        sambutan.setOpaque(false);
        sambutan.setPreferredSize(new java.awt.Dimension(100, 55));
        sambutan.add(lblWelcome);
        sambutan.add(lblWaktu);

        javax.swing.JPanel isi = new javax.swing.JPanel(new java.awt.BorderLayout());
        isi.setBackground(new java.awt.Color(232, 246, 243));
        isi.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 40, 20, 40));
        isi.add(sambutan, java.awt.BorderLayout.NORTH);
        isi.add(pusat, java.awt.BorderLayout.CENTER);

        jPanel1.removeAll();
        jPanel1.setLayout(new java.awt.BorderLayout());
        jPanel1.add(lblJudul, java.awt.BorderLayout.NORTH);
        jPanel1.add(isi, java.awt.BorderLayout.CENTER);
        jPanel1.add(jPanel3, java.awt.BorderLayout.SOUTH);

        getContentPane().removeAll();
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        btnDataObat = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblWaktu = new javax.swing.JLabel();
        pnlKartu2 = new javax.swing.JPanel();
        lblJmlStok = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        pnlKartu3 = new javax.swing.JPanel();
        lblStokMenipis = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        pnlKartu4 = new javax.swing.JPanel();
        lblHampirExp = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        pnlKartu1 = new javax.swing.JPanel();
        lblJmlItem = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(232, 246, 243));

        lblJudul.setBackground(new java.awt.Color(15, 157, 138));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("APOTEK UwU");

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Care with Love, Heal with UwU~");

        javax.swing.GroupLayout lblJudulLayout = new javax.swing.GroupLayout(lblJudul);
        lblJudul.setLayout(lblJudulLayout);
        lblJudulLayout.setHorizontalGroup(
            lblJudulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblJudulLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(384, 384, 384))
            .addGroup(lblJudulLayout.createSequentialGroup()
                .addGap(366, 366, 366)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        lblJudulLayout.setVerticalGroup(
            lblJudulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblJudulLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        lblWelcome.setBackground(new java.awt.Color(255, 255, 255));
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btnDataObat.setBackground(new java.awt.Color(15, 157, 138));
        btnDataObat.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDataObat.setForeground(new java.awt.Color(255, 255, 255));
        btnDataObat.setText("Data Obat & Alat Kesehatan");
        btnDataObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDataObatActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(229, 57, 53));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(11, 93, 82));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 63, Short.MAX_VALUE)
        );

        lblWaktu.setForeground(new java.awt.Color(100, 116, 139));

        pnlKartu2.setBackground(new java.awt.Color(11, 93, 82));
        pnlKartu2.setForeground(new java.awt.Color(255, 255, 255));

        lblJmlStok.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblJmlStok.setForeground(new java.awt.Color(255, 255, 255));
        lblJmlStok.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlStok.setText("0");

        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Total Stok");

        javax.swing.GroupLayout pnlKartu2Layout = new javax.swing.GroupLayout(pnlKartu2);
        pnlKartu2.setLayout(pnlKartu2Layout);
        pnlKartu2Layout.setHorizontalGroup(
            pnlKartu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu2Layout.createSequentialGroup()
                .addGroup(pnlKartu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlKartu2Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jLabel4))
                    .addGroup(pnlKartu2Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(lblJmlStok)))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        pnlKartu2Layout.setVerticalGroup(
            pnlKartu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblJmlStok)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(30, 30, 30))
        );

        pnlKartu3.setBackground(new java.awt.Color(245, 158, 11));
        pnlKartu3.setForeground(new java.awt.Color(255, 255, 255));

        lblStokMenipis.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblStokMenipis.setForeground(new java.awt.Color(255, 255, 255));
        lblStokMenipis.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStokMenipis.setText("0");

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Stok Menipis (≤10)");

        javax.swing.GroupLayout pnlKartu3Layout = new javax.swing.GroupLayout(pnlKartu3);
        pnlKartu3.setLayout(pnlKartu3Layout);
        pnlKartu3Layout.setHorizontalGroup(
            pnlKartu3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu3Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(pnlKartu3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu3Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(20, 20, 20))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu3Layout.createSequentialGroup()
                        .addComponent(lblStokMenipis)
                        .addGap(63, 63, 63))))
        );
        pnlKartu3Layout.setVerticalGroup(
            pnlKartu3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblStokMenipis)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlKartu4.setBackground(new java.awt.Color(229, 57, 53));
        pnlKartu4.setForeground(new java.awt.Color(255, 255, 255));

        lblHampirExp.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblHampirExp.setForeground(new java.awt.Color(255, 255, 255));
        lblHampirExp.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHampirExp.setText("0");

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Kadaluarsa < 90 hari");

        javax.swing.GroupLayout pnlKartu4Layout = new javax.swing.GroupLayout(pnlKartu4);
        pnlKartu4.setLayout(pnlKartu4Layout);
        pnlKartu4Layout.setHorizontalGroup(
            pnlKartu4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu4Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addGroup(pnlKartu4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu4Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu4Layout.createSequentialGroup()
                        .addComponent(lblHampirExp)
                        .addGap(60, 60, 60))))
        );
        pnlKartu4Layout.setVerticalGroup(
            pnlKartu4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblHampirExp)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlKartu1.setBackground(new java.awt.Color(15, 157, 138));
        pnlKartu1.setForeground(new java.awt.Color(255, 255, 255));

        lblJmlItem.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblJmlItem.setForeground(new java.awt.Color(255, 255, 255));
        lblJmlItem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJmlItem.setText("0");

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Total Item");

        javax.swing.GroupLayout pnlKartu1Layout = new javax.swing.GroupLayout(pnlKartu1);
        pnlKartu1.setLayout(pnlKartu1Layout);
        pnlKartu1Layout.setHorizontalGroup(
            pnlKartu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu1Layout.createSequentialGroup()
                .addContainerGap(47, Short.MAX_VALUE)
                .addGroup(pnlKartu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(45, 45, 45))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlKartu1Layout.createSequentialGroup()
                        .addComponent(lblJmlItem)
                        .addGap(64, 64, 64))))
        );
        pnlKartu1Layout.setVerticalGroup(
            pnlKartu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKartu1Layout.createSequentialGroup()
                .addContainerGap(13, Short.MAX_VALUE)
                .addComponent(lblJmlItem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblWelcome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblWaktu, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                .addGap(217, 574, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(pnlKartu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(pnlKartu2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64)
                .addComponent(pnlKartu3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlKartu4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addComponent(btnDataObat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblWaktu, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlKartu3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlKartu2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlKartu4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlKartu1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(242, 242, 242)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDataObat, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(139, 139, 139))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDataObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataObatActionPerformed
        // TODO add your handling code here:
        if (frmInput == null || !frmInput.isDisplayable()) {
            frmInput = new formInput(this);
            frmInput.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_btnDataObatActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        if (JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (frmInput != null) frmInput.dispose();
            new formLogin().setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuUtama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuUtama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuUtama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuUtama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuUtama("admin").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDataObat;
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblHampirExp;
    private javax.swing.JLabel lblJmlItem;
    private javax.swing.JLabel lblJmlStok;
    private javax.swing.JPanel lblJudul;
    private javax.swing.JLabel lblStokMenipis;
    private javax.swing.JLabel lblWaktu;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlKartu1;
    private javax.swing.JPanel pnlKartu2;
    private javax.swing.JPanel pnlKartu3;
    private javax.swing.JPanel pnlKartu4;
    // End of variables declaration//GEN-END:variables
}
