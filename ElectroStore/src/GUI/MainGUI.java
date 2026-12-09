/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import Produk.Produk;
import ProdukAksesoris.Aksesoris;
import ProdukElektronik.Elektronik;
/**
 *
 * @author SPC LIFE 5
 */
public class MainGUI extends JFrame{
    private final ArrayList<Produk> daftarProduk = new ArrayList<>();
    
    private JComboBox<String> cmbKategori;
    private JTextField txKode, txNama, txHarga, txStok, txAtributKhusus;
    private JLabel AtributKhusus;
    
    private JTable tabelProduk;
    private DefaultTableModel tableModel;
    private JTextField txJumlahBeli;
    private JTextArea areaStruk;
    
    private final NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    public MainGUI() {
        setTitle("ElectroStore POS - Sistem Manajemen & Kasir (PBO Java)");
        setSize(950, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        seedDataAwal();
        refreshTabel();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
    
    JPanel panelKiri = new JPanel(new GridBagLayout());
        panelKiri.setBorder(new TitledBorder("Input Data Produk Baru"));
        panelKiri.setPreferredSize(new Dimension(320, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        cmbKategori = new JComboBox<>(new String[]{"Elektronik", "Aksesoris"});
        txKode = new JTextField();
        txNama = new JTextField();
        txHarga = new JTextField();
        txStok = new JTextField();
        txAtributKhusus = new JTextField();
        AtributKhusus = new JLabel("Garansi (Bulan):");
        JButton btnTambah = new JButton("Tambah Produk");
        btnTambah.setBackground(new Color(40, 116, 166));
        btnTambah.setForeground(Color.WHITE);
        
        cmbKategori.addActionListener(e -> {
            if ("Elektronik".equals(cmbKategori.getSelectedItem())) {
                AtributKhusus.setText("Garansi (Bulan):");
            } else {
                AtributKhusus.setText("Kompatibilitas:");
            }
        });
        
        addFormRow(panelKiri, gbc, 0, "Kategori:", cmbKategori);
        addFormRow(panelKiri, gbc, 1, "Kode Produk:", txKode);
        addFormRow(panelKiri, gbc, 2, "Nama Produk:", txNama);
        addFormRow(panelKiri, gbc, 3, "Harga (Rp):", txHarga);
        addFormRow(panelKiri, gbc, 4, "Stok Awal:", txStok);
        addFormRow(panelKiri, gbc, 5, AtributKhusus, txAtributKhusus);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        panelKiri.add(btnTambah, gbc);
        
        gbc.gridy = 7;
        gbc.weighty = 1.0;
        panelKiri.add(new JPanel(), gbc);
        
        btnTambah.addActionListener(e -> aksiTambahProduk());
        
        JPanel panelKanan = new JPanel(new BorderLayout(8, 8));
        
        String[] kolom = {"Kode", "Kategori", "Nama Produk", "Harga Normal", "Diskon", "Harga Akhir", "Stok", "Info Spesifik"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelProduk = new JTable(tableModel);
        tabelProduk.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollTabel = new JScrollPane(tabelProduk);
        scrollTabel.setBorder(new TitledBorder("Daftar Katalog Produk (Klik baris untuk membeli)"));
        
        JPanel panelBawah = new JPanel(new BorderLayout(8, 8));
        JPanel panelBeli = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBeli.setBorder(new TitledBorder("Transaksi Kasir"));

        panelBeli.add(new JLabel("Jumlah Beli:"));
        txJumlahBeli = new JTextField(6);
        panelBeli.add(txJumlahBeli);

        JButton btnBeli = new JButton("Proses Pembelian");
        btnBeli.setBackground(new Color(30, 132, 73));
        btnBeli.setForeground(Color.WHITE);
        panelBeli.add(btnBeli);

        btnBeli.addActionListener(e -> aksiBeliProduk());

        areaStruk = new JTextArea(7, 40);
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollStruk = new JScrollPane(areaStruk);
        scrollStruk.setBorder(new TitledBorder("Output / Struk Transaksi"));

        panelBawah.add(panelBeli, BorderLayout.NORTH);
        panelBawah.add(scrollStruk, BorderLayout.CENTER);

        panelKanan.add(scrollTabel, BorderLayout.CENTER);
        panelKanan.add(panelBawah, BorderLayout.SOUTH);

        mainPanel.add(panelKiri, BorderLayout.WEST);
        mainPanel.add(panelKanan, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComponent field) {
        addFormRow(panel, gbc, row, new JLabel(labelText), field);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, JLabel label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0.35;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        panel.add(field, gbc);
    }

    private void aksiTambahProduk() {
        try {
            String kategori = (String) cmbKategori.getSelectedItem();
            String kode = txKode.getText();
            String nama = txNama.getText();
            double harga = Double.parseDouble(txHarga.getText().trim());
            int stok = Integer.parseInt(txStok.getText().trim());
            String infoKhusus = txAtributKhusus.getText();

            for (Produk p : daftarProduk) {
                if (p.getKodeProduk().equalsIgnoreCase(kode.trim())) {
                    throw new IllegalArgumentException("Kode produk sudah terdaftar!");
                }
            }

            Produk produkBaru;
            if ("Elektronik".equals(kategori)) {
                int garansi = Integer.parseInt(infoKhusus.trim());
                produkBaru = new Elektronik(kode, nama, harga, stok, garansi);
            } else {
                produkBaru = new Aksesoris(kode, nama, harga, stok, infoKhusus);
            }

            daftarProduk.add(produkBaru);
            refreshTabel();
            resetForm();
            JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Pastikan Harga, Stok, atau Garansi diisi angka yang valid!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void aksiBeliProduk() {
        int selectedRow = tabelProduk.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih produk pada tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int jumlah = Integer.parseInt(txJumlahBeli.getText().trim());
          
            Produk produkDipilih = daftarProduk.get(selectedRow);
            
            produkDipilih.kurangiStok(jumlah);
            
            double totalNormal = produkDipilih.getHarga() * jumlah;
            double totalDiskon = produkDipilih.hitungDiskon() * jumlah;
            double totalBayar = produkDipilih.gethargaAkhir() * jumlah;

            tampilkanStruk(produkDipilih, jumlah, totalNormal, totalDiskon, totalBayar);
            refreshTabel();
            txJumlahBeli.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah beli berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Transaksi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void tampilkanStruk(Produk p, int jumlah, double normal, double diskon, double bayar) {
        StringBuilder sb = new StringBuilder();
        sb.append("================ STRUK PEMBELIAN ELECTROSTORE ================\n");
        sb.append(String.format("Produk      : [%s] %s (%s)\n", p.getKodeProduk(), p.getNamaProduk(), p.getKategori()));
        sb.append(String.format("Keterangan  : %s\n", p.getInfoTambahan()));
        sb.append(String.format("Jumlah Beli : %d unit\n", jumlah));
        sb.append(String.format("Subtotal    : %s\n", rupiahFormat.format(normal)));
        sb.append(String.format("Potongan    : -%s\n", rupiahFormat.format(diskon)));
        sb.append(String.format("TOTAL BAYAR : %s\n", rupiahFormat.format(bayar)));
        sb.append("==============================================================\n");
        areaStruk.setText(sb.toString());
    }

    private void refreshTabel() {
        tableModel.setRowCount(0);
        
        for (Produk p : daftarProduk) {
            Object[] row = {
                p.getKodeProduk(),
                p.getKategori(),
                p.getNamaProduk(),
                rupiahFormat.format(p.getHarga()),
                rupiahFormat.format(p.hitungDiskon()),
                rupiahFormat.format(p.gethargaAkhir()),
                p.getStok(),
                p.getInfoTambahan()
            };
            tableModel.addRow(row);
        }
    }

    private void resetForm() {
        txKode.setText("");
        txNama.setText("");
        txHarga.setText("");
        txStok.setText("");
        txAtributKhusus.setText("");
    }

    private void seedDataAwal() {
        daftarProduk.add(new Elektronik("ELK01", "Laptop Asus VivoBook", 8500000, 5, 24));
        daftarProduk.add(new Elektronik("ELK02", "Speaker Bluetooth Mini", 450000, 12, 12));
        daftarProduk.add(new Aksesoris("AKS01", "Mouse Wireless Logitech", 250000, 20, "Windows / macOS"));
        daftarProduk.add(new Aksesoris("AKS02", "Kabel HDMI 2.1 Braided", 120000, 15, "Universal HDMI"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}