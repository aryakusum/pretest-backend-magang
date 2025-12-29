package com.tabeldata.magang.tokoonline.controller;

import com.tabeldata.magang.tokoonline.model.Keranjang;
import com.tabeldata.magang.tokoonline.service.KeranjangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/keranjang")
public class KeranjangController {

    @Autowired
    private KeranjangService keranjangService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> lihatKeranjang(@RequestParam String userId) {
        List<Keranjang> items = keranjangService.lihatKeranjang(userId);
        Double total = keranjangService.hitungTotalKeranjang(userId);

        Map<String, Object> response = new HashMap<>();
        response.put("items", items);
        response.put("totalItem", items.size());
        response.put("totalHarga", total);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<?> tambahKeKeranjang(@RequestBody Map<String, Object> request) {
        try {
            String userId = (String) request.get("userId");
            Long barangId = Long.valueOf(request.get("barangId").toString());
            Integer jumlah = (Integer) request.get("jumlah");

            Keranjang hasil = keranjangService.tambahKeKeranjang(userId, barangId, jumlah);
            return ResponseEntity.ok(hasil);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> hapusDariKeranjang(@PathVariable Long id) {
        keranjangService.hapusDariKeranjang(id);
        return ResponseEntity.ok("Item berhasil dihapus dari keranjang");
    }
}
