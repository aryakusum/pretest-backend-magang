package com.tabeldata.magang.tokoonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "barang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Barang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String kodeBarang;

    @Column(nullable = false)
    private String namaBarang;

    @Column(nullable = false)
    private Double harga;

    private Integer stok;

    @Column(length = 1000)
    private String deskripsi;

    private String gambarUrl;
}
