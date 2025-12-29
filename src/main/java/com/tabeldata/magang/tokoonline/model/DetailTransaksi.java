package com.tabeldata.magang.tokoonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "detail_transaksi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailTransaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "transaksi_id", nullable = false)
    private Transaksi transaksi;

    @ManyToOne
    @JoinColumn(name = "barang_id", nullable = false)
    private Barang barang;

    @Column(nullable = false)
    private Integer jumlah;

    // Harga saat beli disimpan terpisah untuk menjaga history jika harga berubah
    @Column(nullable = false)
    private Double hargaSaatBeli;

    @Column(nullable = false)
    private Double subtotal;
}
