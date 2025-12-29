package com.tabeldata.magang.tokoonline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AplikasiTokoOnline {

    public static void main(String[] args) {
        SpringApplication.run(AplikasiTokoOnline.class, args);
        System.out.println("=================================");
        System.out.println("Aplikasi Toko Online sudah jalan!");
        System.out.println("Buka http://localhost:8080");
        System.out.println("=================================");
    }
}
