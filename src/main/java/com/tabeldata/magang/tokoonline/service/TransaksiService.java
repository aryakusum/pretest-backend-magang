package com.tabeldata.magang.tokoonline.service;

import com.tabeldata.magang.tokoonline.model.*;
import com.tabeldata.magang.tokoonline.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransaksiService {

    @Autowired
    private TransaksiRepository transaksiRepository;

    @Autowired
    private KeranjangRepository keranjangRepository;

    @Autowired
    private BarangRepository barangRepository;

    public List<Transaksi> lihatSemuaTransaksi(String userId) {
        return transaksiRepository.findByUserId(userId);
    }

    public Optional<Transaksi> lihatDetailTransaksi(Long id) {
        return transaksiRepository.findById(id);
    }

    /**
     * Proses checkout: konversi keranjang menjadi transaksi
     * - Validasi stok barang
     * - Kurangi stok setelah checkout
     * - Hapus keranjang setelah checkout berhasil
     */
    @Transactional
    public Transaksi checkout(String userId) {
        List<Keranjang> itemKeranjang = keranjangRepository.findByUserId(userId);

        if (itemKeranjang.isEmpty()) {
            throw new RuntimeException("Keranjang kosong! Tidak bisa checkout.");
        }

        // Buat transaksi baru
        Transaksi transaksi = new Transaksi();
        transaksi.setNomorTransaksi(buatNomorTransaksi());
        transaksi.setUserId(userId);
        transaksi.setTanggalTransaksi(LocalDateTime.now());
        transaksi.setStatus("MENUNGGU");

        List<DetailTransaksi> details = new ArrayList<>();
        double totalHarga = 0;

        // Proses setiap item di keranjang
        for (Keranjang item : itemKeranjang) {
            Barang barang = item.getBarang();

            // Validasi stok
            if (barang.getStok() < item.getJumlah()) {
                throw new RuntimeException("Stok " + barang.getNamaBarang() + " tidak cukup!");
            }

            // Kurangi stok barang
            barang.setStok(barang.getStok() - item.getJumlah());
            barangRepository.save(barang);

            // Buat detail transaksi dengan harga saat ini (price snapshot)
            DetailTransaksi detail = new DetailTransaksi();
            detail.setTransaksi(transaksi);
            detail.setBarang(barang);
            detail.setJumlah(item.getJumlah());
            detail.setHargaSaatBeli(barang.getHarga());
            detail.setSubtotal(barang.getHarga() * item.getJumlah());

            details.add(detail);
            totalHarga += detail.getSubtotal();
        }

        transaksi.setDetailTransaksi(details);
        transaksi.setTotalHarga(totalHarga);

        // Simpan transaksi dan hapus keranjang
        Transaksi hasilTransaksi = transaksiRepository.save(transaksi);
        keranjangRepository.deleteByUserId(userId);

        return hasilTransaksi;
    }

    // Generate nomor transaksi unik: TRX-YYYYMMDD-XXXXXXXX
    private String buatNomorTransaksi() {
        String tanggal = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String random = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "TRX-" + tanggal + "-" + random;
    }

    public Transaksi updateStatus(Long id, String statusBaru) {
        Optional<Transaksi> transaksiOpt = transaksiRepository.findById(id);
        if (transaksiOpt.isPresent()) {
            Transaksi transaksi = transaksiOpt.get();
            transaksi.setStatus(statusBaru);
            return transaksiRepository.save(transaksi);
        }
        return null;
    }
}
