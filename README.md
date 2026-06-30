# SiKobarLabs — Sikobar Matriks (Android App)

Aplikasi Android pembungkus (WebView shell) dari kalkulator brewing kopi **Sikobar Matriks**.
Seluruh logika kalkulasi (database dripper, grinder, rasio air, suhu, timeline penyeduhan) tetap
100% JavaScript murni di `app/src/main/assets/index.html` — tidak ada yang diubah dari versi web aslinya.

## ⚠️ Catatan jujur sebelum mulai

Project ini disusun **manual tanpa Android SDK lokal** (lingkungan pembuatannya tidak punya akses ke
server Google/Maven), jadi APK-nya **belum pernah benar-benar di-build dan diuji install di HP**.
Semua source code, XML, dan konfigurasi Gradle sudah divalidasi sintaksnya (compile test, XML
validator, audit referensi silang nama file/ID), tapi proses build sungguhan baru akan terjadi
pertama kali saat GitHub Actions jalan. Kemungkinan ada 1-2 hal kecil yang perlu diperbaiki di
percobaan pertama (paling rawan: versi Android Gradle Plugin / Gradle yang kurang cocok) — itu wajar
untuk project yang dibuat tanpa pernah dicoba build sekali pun di mesin asli.

## Cara pakai (build APK lewat GitHub Actions)

### 1. Buat repo GitHub baru
- Buka github.com → tombol **New repository**
- Beri nama bebas, misalnya `sikobar-matriks-app`
- Pilih **Public** atau **Private** (keduanya gratis dipakai GitHub Actions)
- Jangan centang "Add README" (supaya tidak konflik dengan file dari folder ini)

### 2. Upload seluruh isi folder ini ke repo tersebut
Paling gampang lewat git command line di laptop Anda:
```bash
cd sikobar-app          # folder hasil extract zip ini
git init
git add .
git commit -m "Initial commit: SiKobarLabs Android app"
git branch -M main
git remote add origin https://github.com/USERNAME_ANDA/NAMA_REPO_ANDA.git
git push -u origin main
```
Ganti `USERNAME_ANDA` dan `NAMA_REPO_ANDA` sesuai repo yang baru dibuat.

Alternatif tanpa command line: di halaman repo GitHub, klik **Add file → Upload files**,
lalu drag-drop semua isi folder ini (termasuk folder `.github` yang formatnya tersembunyi —
pastikan terlihat di file manager Anda sebelum upload).

### 3. Tunggu build otomatis jalan
- Buka tab **Actions** di repo GitHub Anda
- Akan muncul workflow run bernama "Build APK Debug — SiKobarLabs" yang otomatis jalan
- Proses build memakan waktu sekitar 2-5 menit
- Kalau muncul tanda ✅ hijau → build sukses
- Kalau muncul tanda ❌ merah → klik run itu, lihat log step mana yang gagal (paling sering soal versi Gradle/AGP — kirim log errornya kalau perlu bantuan perbaikan)

### 4. Download APK
- Di halaman run workflow yang sukses (✅), scroll ke bagian **Artifacts**
- Klik `SiKobarLabs-debug-apk` untuk download (berupa file .zip berisi `app-debug.apk`)
- Extract zip itu, lalu pindahkan `app-debug.apk` ke HP Android (lewat USB, share link, dll)

### 5. Install di HP
- Buka file `app-debug.apk` di HP
- Kalau muncul peringatan "blokir instalasi dari sumber tidak dikenal", izinkan untuk APK ini
  (ini normal untuk APK debug yang tidak lewat Play Store)
- Install seperti biasa

## Struktur project

```
sikobar-app/
├── .github/workflows/build-apk.yml   # Workflow GitHub Actions (build otomatis)
├── app/
│   ├── build.gradle                  # Konfigurasi module: applicationId, minSdk, dependency
│   └── src/main/
│       ├── AndroidManifest.xml       # Permission, ikon, label aplikasi
│       ├── assets/index.html         # Sumber asli kalkulator (TIDAK diubah)
│       ├── java/.../MainActivity.java # WebView loader
│       └── res/                      # Layout, ikon (mipmap), warna, tema
├── build.gradle                      # Konfigurasi root: versi Android Gradle Plugin
└── settings.gradle
```

## Detail teknis yang sudah disesuaikan

- **Nama aplikasi**: SiKobarLabs (label di launcher HP)
- **Package**: `com.sikobarlabs.matriks`
- **Ikon**: di-crop dari logo "SIKOBAR — Sinau Kopi Bareng" yang diupload, fokus pada simbol jabat
  tangan oval (elemen paling ikonik dan persegi-friendly), dibersihkan dari noise lewat deteksi
  connected-component, disediakan untuk semua densitas layar + adaptive icon (Android 8+)
- **minSdk 24** (Android 7.0+): dipilih karena `index.html` memakai banyak fitur JavaScript ES6
  (arrow function, template literal, const/let) dan CSS Grid yang tidak didukung WebView Android
  5-6 yang sudah sangat lawas. Android 7+ mencakup hampir semua device aktif saat ini.
- **Permission INTERNET**: dibutuhkan karena halaman memuat Google Fonts (Fraunces, JetBrains Mono,
  Inter) lewat `<link>`. Tanpa koneksi, semua kalkulasi tetap jalan normal (100% lokal), hanya
  tampilan font jatuh ke font sistem.
- **localStorage**: sudah diaktifkan (`setDomStorageEnabled`) supaya fitur "ingat preferensi
  terakhir" di kalkulator (gramasi, dripper, grinder, dst.) tetap berfungsi.
- **Tombol back**: dikonfigurasi untuk navigasi riwayat WebView dulu sebelum keluar aplikasi.

## Build sendiri lewat Android Studio (alternatif)

Kalau punya Android Studio terinstal di laptop, bisa langsung buka folder `sikobar-app` ini
sebagai project (**Open** → pilih folder ini), lalu **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
Tidak perlu repo GitHub sama sekali untuk jalur ini.
