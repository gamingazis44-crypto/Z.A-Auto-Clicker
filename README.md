# Z.A Auto Clicker v2.0

Fitur: bubble mengambang yang bisa dipindah, panel kontrol mengambang, pilih lokasi tap langsung di layar, tambah beberapa titik, Mulai, Stop, dan hapus semua titik.

## Build via GitHub Actions
Unggah isi folder proyek ini ke repository GitHub. Buka Actions, pilih Build Z.A Auto Clicker APK, lalu Run workflow. Unduh artifact `ZA-Auto-Clicker-v2-debug`.

## Penggunaan
1. Buka aplikasi dan aktifkan Accessibility Service.
2. Izinkan tampil di atas aplikasi lain.
3. Tampilkan jendela mengambang.
4. Ketuk bubble Z.A untuk membuka panel.
5. Pilih/Tambah Titik, lalu ketuk lokasi layar yang ingin dijadikan target.
6. Ulangi untuk titik lain, lalu tekan MULAI atau STOP.

Pemilih titik menutupi layar sementara saat koordinat dipilih, sehingga ketukan pemilihan tidak diteruskan ke aplikasi di bawahnya. Ketukan otomatis hanya dikirim setelah tombol MULAI ditekan. Interval awal 100 ms.

Ini adalah source project, belum dikompilasi atau diuji pada perangkat fisik. Gunakan otomatisasi hanya pada aplikasi yang mengizinkannya; beberapa game melarang auto-clicker.
