# Z.A Auto Clicker v2.2

## Update v2.2
- Menu panel berwarna dengan aksen biru, ungu, dan hijau.
- Kecepatan klik dapat dipilih dari panel: 50, 100, 250, 500, atau 1000 ms.
- Setiap titik ditampilkan sebagai crosshair bernomor.
- Tombol `PINDAH` pada daftar titik memungkinkan satu titik dipindahkan ke lokasi baru tanpa menghapus titik lainnya.
- Tombol `×` menghapus satu titik saja.
- Tombol hapus semua tetap tersedia.
- Tampilan utama aplikasi disederhanakan dan diberi logo Z.A baru.
- Versi aplikasi dinaikkan menjadi 2.2.

## Build APK dengan GitHub Actions
1. Ekstrak ZIP ini.
2. Unggah seluruh isi folder proyek ke repositori GitHub (termasuk folder tersembunyi `.github/workflows`).
3. Commit perubahan ke branch `main`.
4. Buka tab **Actions** lalu jalankan workflow **Build Z.A Auto Clicker APK**.
5. Jika build berhasil, unduh artifact `ZA-Auto-Clicker-v2-debug`.
6. Ekstrak artifact dan instal `app-debug.apk` di Android.

## Cara memakai
1. Aktifkan layanan Z.A Auto Clicker di pengaturan Aksesibilitas.
2. Izinkan aplikasi tampil di atas aplikasi lain.
3. Jalankan jendela mengambang dan ketuk gelembung `Z.A`.
4. Pilih **TAMBAH TITIK**, lalu ketuk lokasi yang ingin dipilih.
5. Untuk memindahkan titik, buka daftar titik dan tekan **PINDAH** pada titik yang diinginkan, lalu ketuk lokasi barunya.
6. Atur **KECEPATAN KLIK** dengan mengetuk tombol interval di panel.
7. Tekan **MULAI** atau **STOP** sesuai kebutuhan.

Catatan: ZIP ini berisi source code, bukan APK yang sudah jadi. Proyek ini belum dikompilasi atau diuji pada perangkat fisik Redmi 10C. Gunakan fitur otomatisasi hanya pada aplikasi dan aktivitas yang mengizinkannya.
