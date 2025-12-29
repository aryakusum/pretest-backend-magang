package com.tabeldata.magang.tokoonline.service;

import com.tabeldata.magang.tokoonline.model.Barang;
import com.tabeldata.magang.tokoonline.repository.BarangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BarangService {

    @Autowired
    private BarangRepository barangRepository;

    public List<Barang> ambilSemuaBarang() {
        return barangRepository.findAll();
    }

    public Optional<Barang> ambilBarangById(Long id) {
        return barangRepository.findById(id);
    }

    public List<Barang> cariBarang(String nama) {
        return barangRepository.findByNamaBarangContainingIgnoreCase(nama);
    }

    public Barang simpanBarang(Barang barang) {
        return barangRepository.save(barang);
    }

    public Barang updateBarang(Long id, Barang barangBaru) {
        Optional<Barang> barangLama = barangRepository.findById(id);
        if (barangLama.isPresent()) {
            Barang b = barangLama.get();
            b.setNamaBarang(barangBaru.getNamaBarang());
            b.setHarga(barangBaru.getHarga());
            b.setStok(barangBaru.getStok());
            b.setDeskripsi(barangBaru.getDeskripsi());
            b.setGambarUrl(barangBaru.getGambarUrl());
            return barangRepository.save(b);
        }
        return null;
    }

    public void hapusBarang(Long id) {
        barangRepository.deleteById(id);
    }
}
