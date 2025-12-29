package com.tabeldata.magang.tokoonline.config;

import com.tabeldata.magang.tokoonline.model.Barang;
import com.tabeldata.magang.tokoonline.repository.BarangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataAwal implements CommandLineRunner {

    @Autowired
    private BarangRepository barangRepository;

    @Override
    public void run(String... args) throws Exception {
        if (barangRepository.count() == 0) {
            Barang barang1 = new Barang();
            barang1.setKodeBarang("BRG001");
            barang1.setNamaBarang("Laptop ASUS ROG");
            barang1.setHarga(15000000.0);
            barang1.setStok(10);
            barang1.setDeskripsi("Laptop gaming dengan spesifikasi tinggi");
            barangRepository.save(barang1);

            Barang barang2 = new Barang();
            barang2.setKodeBarang("BRG002");
            barang2.setNamaBarang("Mouse Logitech G502");
            barang2.setHarga(899000.0);
            barang2.setStok(50);
            barang2.setDeskripsi("Mouse gaming dengan sensor presisi tinggi");
            barangRepository.save(barang2);

            Barang barang3 = new Barang();
            barang3.setKodeBarang("BRG003");
            barang3.setNamaBarang("Keyboard Mechanical RGB");
            barang3.setHarga(750000.0);
            barang3.setStok(30);
            barang3.setDeskripsi("Keyboard mechanical dengan lampu RGB");
            barangRepository.save(barang3);

            Barang barang4 = new Barang();
            barang4.setKodeBarang("BRG004");
            barang4.setNamaBarang("Monitor Samsung 27 inch");
            barang4.setHarga(3500000.0);
            barang4.setStok(15);
            barang4.setDeskripsi("Monitor LED dengan resolusi Full HD");
            barangRepository.save(barang4);

            Barang barang5 = new Barang();
            barang5.setKodeBarang("BRG005");
            barang5.setNamaBarang("Headset Gaming HyperX");
            barang5.setHarga(1200000.0);
            barang5.setStok(25);
            barang5.setDeskripsi("Headset gaming dengan surround sound");
            barangRepository.save(barang5);
        }
    }
}
