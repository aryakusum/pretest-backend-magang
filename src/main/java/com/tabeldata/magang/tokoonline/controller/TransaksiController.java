package com.tabeldata.magang.tokoonline.controller;

import com.tabeldata.magang.tokoonline.model.Transaksi;
import com.tabeldata.magang.tokoonline.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    @GetMapping
    public List<Transaksi> lihatSemuaTransaksi(@RequestParam String userId) {
        return transaksiService.lihatSemuaTransaksi(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaksi> lihatDetailTransaksi(@PathVariable Long id) {
        return transaksiService.lihatDetailTransaksi(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody Map<String, String> request) {
        try {
            String userId = request.get("userId");
            Transaksi transaksi = transaksiService.checkout(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Checkout berhasil!");
            response.put("transaksi", transaksi);

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String statusBaru = request.get("status");
        Transaksi hasil = transaksiService.updateStatus(id, statusBaru);
        if (hasil != null) {
            return ResponseEntity.ok(hasil);
        }
        return ResponseEntity.notFound().build();
    }
}
