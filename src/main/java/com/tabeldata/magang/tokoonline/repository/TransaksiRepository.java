package com.tabeldata.magang.tokoonline.repository;

import com.tabeldata.magang.tokoonline.model.Transaksi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransaksiRepository extends JpaRepository<Transaksi, Long> {
    Optional<Transaksi> findByNomorTransaksi(String nomorTransaksi);

    List<Transaksi> findByUserId(String userId);

    List<Transaksi> findByUserIdAndStatus(String userId, String status);
}
