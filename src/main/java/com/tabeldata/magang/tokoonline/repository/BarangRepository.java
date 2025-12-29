package com.tabeldata.magang.tokoonline.repository;

import com.tabeldata.magang.tokoonline.model.Barang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BarangRepository extends JpaRepository<Barang, Long> {
    Optional<Barang> findByKodeBarang(String kodeBarang);

    List<Barang> findByNamaBarangContainingIgnoreCase(String nama);
}
