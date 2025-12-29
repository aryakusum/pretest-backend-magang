package com.tabeldata.magang.tokoonline.service;

import com.tabeldata.magang.tokoonline.model.Barang;
import com.tabeldata.magang.tokoonline.model.Keranjang;
import com.tabeldata.magang.tokoonline.repository.BarangRepository;
import com.tabeldata.magang.tokoonline.repository.KeranjangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KeranjangService {

    @Autowired
    private KeranjangRepository keranjangRepository;

    @Autowired
    private BarangRepository barangRepository;

    public List<Keranjang> lihatKeranjang(String userId) {
        return keranjangRepository.findByUserId(userId);
    }

    /**
     * Tambah barang ke keranjang dengan validasi stok
     */
    public Keranjang tambahKeKeranjang(String userId, Long barangId, Integer jumlah) {
        Optional<Barang> barangOpt = barangRepository.findById(barangId);
        if (barangOpt.isEmpty()) {
            throw new RuntimeException("Barang tidak ditemukan!");
        }

        Barang barang = barangOpt.get();

        // Validasi stok sebelum tambah ke keranjang
        if (barang.getStok() < jumlah) {
            throw new RuntimeException("Stok tidak cukup! Stok tersedia: " + barang.getStok());
        }

        Keranjang keranjang = new Keranjang();
        keranjang.setUserId(userId);
        keranjang.setBarang(barang);
        keranjang.setJumlah(jumlah);

        return keranjangRepository.save(keranjang);
    }

    public void hapusDariKeranjang(Long keranjangId) {
        keranjangRepository.deleteById(keranjangId);
    }

    public void kosongkanKeranjang(String userId) {
        keranjangRepository.deleteByUserId(userId);
    }

    // Hitung total harga semua item di keranjang
    public Double hitungTotalKeranjang(String userId) {
        List<Keranjang> items = keranjangRepository.findByUserId(userId);
        double total = 0;
        for (Keranjang item : items) {
            total += item.getBarang().getHarga() * item.getJumlah();
        }
        return total;
    }
}
