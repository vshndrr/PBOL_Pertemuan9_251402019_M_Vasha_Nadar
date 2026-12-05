# Galeri Hewan — Praktikum PBOL Pertemuan 9

Aplikasi desktop berbasis Java Swing (`JFrame`) yang menampilkan galeri tiga hewan (**Anjing**, **Kucing**, dan **Hamster**) beserta interaksi menu bar, mouse event, tombol sapaan, dan dialog konfirmasi keluar.

## Fitur Utama
- **Pengaturan Frame**: `JFrame` berjudul `"Galeri Hewan"` berukuran `750 × 480` piksel, tampil di tengah layar, menggunakan `BorderLayout`, dan *Look and Feel* bawaan sistem operasi.
- **Menu Bar & Shortcut**:
  - `File` → `Sapa Semua Hewan` (`Ctrl+S`), separator, dan `Keluar` (`Ctrl+Q`).
  - `Bantuan` → `Cara Interaksi` (`F1`).
- **Kartu Hewan (`190 × 190` px)**:
  - Dibuat menggunakan satu method (`buatKartuHewan`) untuk `dog.jpg`, `cat.jpg`, dan `hamster.jpg`.
  - Dilengkapi fallback otomatis berlatar abu-abu apabila file gambar tidak ditemukan.
- **Interaksi Mouse & Popup Klik Kanan**:
  - *Hover*: border biru pada gambar, teks suara menjadi biru dengan tambahan `!`, serta sorotan latar kartu.
  - *Klik kiri*: dialog sapaan unik untuk masing-masing hewan.
  - *Klik kanan*: popup menu konteks untuk menyapa hewan terpilih, semua hewan, atau membuka petunjuk.
- **Tombol Sapa & Konfirmasi Keluar**:
  - Tombol `"Sapa Mereka!"` menampilkan dialog `"Sapaan Terkirim"`.
  - Tombol `X` dan menu `Keluar` memanggil method `konfirmasiKeluar()` yang sama.

## Struktur File
- `Main.java` — Titik masuk program dan pengaturan *Look and Feel*.
- `GaleriHewan.java` — Jendela utama (`JFrame`), menu bar, tombol sapa, dan dialog konfirmasi keluar.
- `KartuHewanPanel.java` — Komponen kartu hewan (`JPanel`) beserta interaksi mouse dan popup klik kanan.
- `Hewan.java` — Kelas model data hewan (nama, file gambar, suara, sapaan).
- `ImageUtil.java` — Utilitas pemuatan & penskalaan gambar (`190 × 190`) serta ikon aplikasi.

## Cara Menjalankan
```bash
javac -encoding UTF-8 *.java
java Main
```

## Push ke GitHub
Buat repository **public** di GitHub dengan format nama `PBOL_Pertemuan9_NIM_Nama` (contoh: `PBOL_Pertemuan9_2401001_Budi`), lalu jalankan:
```bash
git remote add origin https://github.com/<username>/PBOL_Pertemuan9_<NIM>_<Nama>.git
git branch -M main
git push -u origin main
```
