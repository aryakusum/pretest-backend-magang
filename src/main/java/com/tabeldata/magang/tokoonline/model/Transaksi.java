package com.tabeldata.magang.tokoonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "transaksi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nomorTransaksi;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private LocalDateTime tanggalTransaksi;

    @Column(nullable = false)
    private Double totalHarga;

    @Column(nullable = false)
    private String status;

    @OneToMany(mappedBy = "transaksi", cascade = CascadeType.ALL)
    private List<DetailTransaksi> detailTransaksi;
}
