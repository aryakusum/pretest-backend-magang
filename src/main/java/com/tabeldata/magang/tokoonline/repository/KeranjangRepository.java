package com.tabeldata.magang.tokoonline.repository;

import com.tabeldata.magang.tokoonline.model.Keranjang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KeranjangRepository extends JpaRepository<Keranjang, Long> {
    List<Keranjang> findByUserId(String userId);

    void deleteByUserId(String userId);
}
