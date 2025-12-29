# Jawaban Pretest Backend Engineer

## Knowledge Base

### 1. Apa yang anda ketahui tentang Rest API?

REST (Representational State Transfer) API adalah gaya arsitektur untuk pengembangan layanan web (web services) yang menggunakan protokol HTTP untuk komunikasi. Karakteristik utamanya meliputi:

- **Stateless**: Setiap request dari client ke server harus berisi semua informasi yang diperlukan untuk memahami request tersebut. Server tidak menyimpan state dari session client.
- **Resources**: Menganggap data sebagai sumber daya (resources) yang dapat diakses melalui URL (Uniform Resource Identifier).
- **HTTP/Verbs**: Menggunakan metode HTTP standar seperti GET (mengambil data), POST (membuat data baru), PUT (memperbarui data secara keseluruhan), PATCH (memperbarui sebagian data), dan DELETE (menghapus data).
- **Format Data**: Biasanya menggunakan JSON atau XML untuk pertukaran data.

### 2. Apa yang anda ketahui tentang Server side and Client side processing?

- **Server Side Processing**: Pemrosesan terjadi di server web. Ini mencakup logika bisnis, interaksi database, autentikasi, dan rendering halaman (jika menggunakan Server-Side Rendering seperti JSP atau PHP). Kelebihannya adalah keamanan (kode tidak terekspos ke client) dan performa awal (mengurangi beban client).
- **Client Side Processing**: Pemrosesan terjadi di browser pengguna (client). Ini biasanya melibatkan JavaScript untuk memanipulasi DOM, membuat tampilan interaktif, dan validasi input sebelum dikirim ke server. Framework modern seperti React, Vue, atau Angular sangat bergantung pada pemrosesan sisi klien.

### 3. Apa yang anda ketahui tentang Monolith dan Microservices, berikan contohnya?

- **Monolith**: Arsitektur di mana seluruh aplikasi dibangun sebagai satu unit tunggal yang terpadu.

  - Kelebihan: Mudah dikembangkan di awal, mudah di-deploy, testing lebih sederhana.
  - Kekurangan: Sulit di-scale secara horizontal untuk fitur tertentu, satu bug bisa menjatuhkan seluruh sistem, basis kode menjadi sangat besar dan sulit dipahami seiring waktu.
  - Contoh: Sebuah aplikasi E-commerce awal di mana fitur User, Produk, Pesanan, dan Pembayaran berada dalam satu project Java (satu file .jar/.war).

- **Microservices**: Arsitektur di mana aplikasi dipecah menjadi layanan-layanan kecil yang independen, masing-masing menjalankan proses sendiri dan berkomunikasi melalui mekanisme ringan (biasanya HTTP API).
  - Kelebihan: Scalable (bisa scale service tertentu saja), fleksibel dalam teknologi (tiap service bisa pakai bahasa beda), deployment independen.
  - Kekurangan: Kompleksitas tinggi dalam deployment dan manajemen, latency jaringan, konsistensi data (distributed transaction).
  - Contoh: Aplikasi E-commerce besar dipecah menjadi: `Service Katalog` (Java), `Service Pembayaran` (Go), `Service Notifikasi` (Node.js), yang masing-masing punya database sendiri.

### 4. Apa yang anda ketahui tentang Design pattern inversion of Control serta Dependency Injection?

- **Inversion of Control (IoC)**: Sebuah prinsip desain di mana kontrol alur program dibalik. Bukan kode kita yang memanggil library, tapi framework (container) yang memanggil kode kita. Ini memisahkan eksekusi dari implementasi.
- **Dependency Injection (DI)**: Merupakan implementasi spesifik dari IoC. DI adalah teknik di mana objek menerima dependensi yang diperlukannya dari luar, bukan membuatnya sendiri.
  - Contoh: Kalau Class A butuh Class B. Tanpa DI, Class A akan melakukan `new ClassB()`. Dengan DI, Class B disuntikkan ke Class A (lewat constructor atau setter) oleh Container (seperti Spring Context), sehingga Class A tidak perlu tahu cara membuat Class B, hanya tahu cara menggunakannya. Ini membuat kode lebih loose coupling dan mudah di-test (testable).

### 5. Apa yang anda ketahui tentang Java programming dan Spring framework khususnya spring-boot?

- **Java**: Bahasa pemrograman berorientasi objek (OOP), strongly typed, dan platform-independent ("Write Once, Run Anywhere") yang berjalan di atas JVM. Sangat populer untuk aplikasi enterprise karena kestabilan dan ekosistemnya yang luas.
- **Spring Framework**: Framework aplikasi yang populer untuk Java. Menyediakan dukungan komprehensif untuk pengembangan aplikasi enterprise, termasuk manajemen dependensi (DI/IoC), transaksi, keamanan, dan akses data.
- **Spring Boot**: Proyek dari Spring yang bertujuan untuk mempermudah pembuatan aplikasi Spring yang stand-alone dan production-ready.
  - Fitur Utama: Auto-configuration (mengkonfigurasi otomatis bean berdasarkan library yang ada di classpath), Embedded Server (Tomcat/Jetty langsung di dalam jar), dan Opinionated Defaults (konvensi di atas konfigurasi). Ini sangat mempercepat pengembangan microservices.

## Design Modules

### Analisa Kebutuhan

Berdasarkan skenario E-commerce (Catalog, Item, Cart, Transaction), berikut adalah desain yang diusulkan.

### Arsitektur: Monorepo Microservices (atau Modular Monolith)

Mengingat ini adalah project pretest, pendekatan **Modular Monolith** adalah yang paling tepat. Kita akan membuat satu aplikasi Spring Boot, tetapi memisahkan domain module secara logis (package separation) agar siap jika nanti dipisah menjadi Microservices.

### Database Design (Schema)

Kita akan menggunakan relasi antar tabel sebagai berikut:

1.  **Users** (Pelanggan)

    - `id` (PK)
    - `username`
    - `email`
    - `password`

2.  **Products** (Katalog/Item)

    - `id` (PK)
    - `code` (Unique)
    - `name`
    - `price`
    - `stock`
    - `description`
    - `image_url`

3.  **Carts** (Keranjang) - _Sementara/Temporary_

    - `id` (PK)
    - `user_id` (FK)
    - `product_id` (FK)
    - `quantity`

4.  **Transactions** (Head Transaksi)

    - `id` (PK)
    - `user_id` (FK)
    - `transaction_date`
    - `total_amount`
    - `status` (PENDING, PAID, CANCELLED)

5.  **TransactionDetails** (Detail Transaksi)
    - `id` (PK)
    - `transaction_id` (FK)
    - `product_id` (FK)
    - `quantity`
    - `price_at_purchase` (Harga saat transaksi, penting disimpan terpisah dari harga produk master)
    - `subtotal`

### Modul (Packages)

Dalam aplikasi Spring Boot, kita akan membagi package berdasarkan fitur:

1.  `com.tabeldata.magang.ecommerce.catalog`: Menangani Product listing dan detail.
2.  `com.tabeldata.magang.ecommerce.cart`: Menangani keranjang belanja.
3.  `com.tabeldata.magang.ecommerce.transaction`: Menangani checkout dan history transaksi.
4.  `com.tabeldata.magang.ecommerce.auth`: (Opsional) Menangani user login.

Alasan Desain: Pemisahan struktur database yang jelas antara Master Data (Product), Transactional Data (Transaction, TransactionDetail), dan Temporary Data (Cart) memastikan integritas data. Menyimpan `price_at_purchase` di TransactionDetail sangat krusial agar perubahan harga produk di masa depan tidak mengubah history nilai transaksi yang sudah terjadi.

---

## Praktek - Implementasi Spring Boot

### Struktur Project

```
src/
└── main/
    ├── java/
    │   └── com/tabeldata/magang/tokoonline/
    │       ├── AplikasiTokoOnline.java     # Main class
    │       ├── config/
    │       │   └── DataAwal.java           # Data awal/seeder
    │       ├── model/
    │       │   ├── Barang.java             # Entity produk
    │       │   ├── Keranjang.java          # Entity cart
    │       │   ├── Transaksi.java          # Entity transaksi
    │       │   └── DetailTransaksi.java    # Entity detail
    │       ├── repository/
    │       │   ├── BarangRepository.java
    │       │   ├── KeranjangRepository.java
    │       │   └── TransaksiRepository.java
    │       ├── service/
    │       │   ├── BarangService.java
    │       │   ├── KeranjangService.java
    │       │   └── TransaksiService.java
    │       └── controller/
    │           ├── BarangController.java
    │           ├── KeranjangController.java
    │           └── TransaksiController.java
    └── resources/
        └── application.properties          # Konfigurasi DB
```

### Cara Menjalankan

1. **Pastikan PostgreSQL sudah jalan** dan buat database:

   ```sql
   CREATE DATABASE toko_online;
   ```

2. **Setting koneksi database** di `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/toko_online
   spring.datasource.username=postgres
   spring.datasource.password=postgres
   ```

3. **Jalankan aplikasi** dengan Maven:

   ```bash
   mvn spring-boot:run
   ```

4. Aplikasi jalan di `http://localhost:8080`

### Endpoint API

| Method | Endpoint                     | Keterangan              |
| ------ | ---------------------------- | ----------------------- |
| GET    | `/api/barang`                | Lihat semua barang      |
| GET    | `/api/barang/{id}`           | Lihat detail barang     |
| GET    | `/api/barang/cari?nama=xxx`  | Cari barang             |
| POST   | `/api/barang`                | Tambah barang baru      |
| PUT    | `/api/barang/{id}`           | Update barang           |
| DELETE | `/api/barang/{id}`           | Hapus barang            |
| GET    | `/api/keranjang?userId=xxx`  | Lihat keranjang         |
| POST   | `/api/keranjang`             | Tambah ke keranjang     |
| DELETE | `/api/keranjang/{id}`        | Hapus dari keranjang    |
| GET    | `/api/transaksi?userId=xxx`  | Lihat transaksi         |
| GET    | `/api/transaksi/{id}`        | Detail transaksi        |
| POST   | `/api/transaksi/checkout`    | Checkout                |
| PUT    | `/api/transaksi/{id}/status` | Update status transaksi |

### Contoh Request

**Tambah barang ke keranjang:**

```json
POST /api/keranjang
{
    "userId": "user123",
    "barangId": 1,
    "jumlah": 2
}
```

**Checkout:**

```json
POST /api/transaksi/checkout
{
    "userId": "user123"
}
```
