package com.tabeldata.magang.tokoonline.controller;

import com.tabeldata.magang.tokoonline.model.Barang;
import com.tabeldata.magang.tokoonline.service.BarangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barang")
public class BarangController {

    @Autowired
    private BarangService barangService;

    @GetMapping
    public List<Barang> lihatSemuaBarang() {
        return barangService.ambilSemuaBarang();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Barang> lihatDetailBarang(@PathVariable Long id) {
        return barangService.ambilBarangById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cari")
    public List<Barang> cariBarang(@RequestParam String nama) {
        return barangService.cariBarang(nama);
    }

    @PostMapping
    public Barang tambahBarang(@RequestBody Barang barang) {
        return barangService.simpanBarang(barang);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Barang> updateBarang(@PathVariable Long id, @RequestBody Barang barang) {
        Barang hasil = barangService.updateBarang(id, barang);
        if (hasil != null) {
            return ResponseEntity.ok(hasil);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> hapusBarang(@PathVariable Long id) {
        barangService.hapusBarang(id);
        return ResponseEntity.ok("Barang berhasil dihapus");
    }
}
