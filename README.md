# Character Manager v0.8
## TP19 – AP26: Event Handling & Analisis MVC

**Nama:** Hendra Lampita Purba  
**NIM:** 253303621272  
**Program Studi:** Sistem Informasi  
**Fakultas:** Sains dan Teknologi  
**Universitas:** Universitas Prima Indonesia  
**Tahun:** 2026

---

## 1. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Aplikasi ini dikembangkan dari Sprint #7 dengan menambahkan fitur Event Handling pada Sprint #8.

Pengembangan berfokus pada penggunaan ActionEvent, MouseEvent, KeyEvent, dan ChangeListener untuk menangani interaksi pengguna. Selain itu, aplikasi juga menerapkan konsep Model-View-Controller (MVC) agar pengelolaan data, tampilan, dan proses interaksi memiliki tanggung jawab masing-masing.

## 2. Fitur Sprint #8

1. **Name Counter:** Menampilkan jumlah karakter yang diketik dengan batas maksimal 20 karakter.
2. **Save Button:** Tombol Simpan dinonaktifkan ketika kolom nama kosong.
3. **ChangeListener:** Memperbarui counter secara otomatis dan menghapus pesan kesalahan ketika pengguna mengetik.
4. **Card Hover:** Tampilan kartu berubah ketika mouse diarahkan ke kartu.
5. **Card Selection:** Kartu dapat dipilih dengan klik satu kali.
6. **Card Deselect:** Kartu yang sedang dipilih dapat dibatalkan dengan klik kembali.
7. **Double Click:** Klik dua kali pada kartu mengisi nama karakter ke kolom Nama dan memindahkan fokus.
8. **Keyboard Escape:** Tombol Escape digunakan untuk mereset form.
9. **Role Filter:** Menampilkan karakter berdasarkan jenis role menggunakan method `findByType()` pada Model.
10. **Delete Character:** Menghapus karakter yang dipilih menggunakan method `removeCharacter()` pada Model.
11. **Custom Feature Ctrl+R:** Menekan Ctrl+R ketika kolom Nama aktif akan mereset form.

## 3. Tabel Pengujian Fitur

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi tampil | Aplikasi berhasil dibuka | Lulus |
| 2 | Mengetik Hendra | Counter menjadi 6/20 | Counter berubah | Lulus |
| 3 | Menyimpan karakter | Karakter masuk daftar | Karakter berhasil disimpan | Lulus |
| 4 | Setelah menyimpan | Form kembali kosong | Form kembali kosong | Lulus |
| 5 | Klik kartu satu kali | Kartu berubah warna | Kartu berubah warna | Lulus |
| 6 | Memilih kartu | Tombol Hapus aktif | Tombol Hapus aktif | Lulus |
| 7 | Double-click kartu | Nama masuk ke form | Nama muncul di form | Lulus |
| 8 | Memilih filter MAGE | Hanya karakter Mage tampil | Merlin muncul | Lulus |
| 9 | Memilih Semua Role | Semua karakter tampil | Belum diverifikasi | Belum diuji |
| 10 | Menghapus karakter | Karakter terhapus | Hendra berhasil dihapus | Lulus |
| 11 | Menekan Escape | Form kembali kosong | Belum diverifikasi | Belum diuji |
| 12 | Menekan Ctrl+R | Form direset | Belum diverifikasi | Belum diuji |
| 13 | Kolom nama kosong | Tombol Simpan nonaktif | Belum diverifikasi | Belum diuji |
| 14 | Mengarahkan mouse ke kartu | Efek hover muncul | Belum diverifikasi | Belum diuji |
| 15 | Klik kembali kartu terpilih | Seleksi dibatalkan | Belum diverifikasi | Belum diuji |

## 4. Handler Map

| Komponen | Event | Registrasi Event | Method |
|---|---|---|---|
| nameField | ActionEvent | FXML `onAction` | `handleSave()` |
| nameField | KeyEvent | FXML `onKeyPressed` | `handleNameKey()` |
| nameField | ChangeListener | `textProperty().addListener()` | `initialize()` |
| filterCombo | ActionEvent | FXML `onAction` | `handleFilter()` |
| saveButton | ActionEvent | FXML `onAction` | `handleSave()` |
| deleteButton | ActionEvent | FXML `onAction` | `handleDelete()` |
| Character Card | MouseEvent | `setOnMouseEntered()` | `createCard()` |
| Character Card | MouseEvent | `setOnMouseExited()` | `createCard()` |
| Character Card | MouseEvent | `setOnMouseClicked()` | `createCard()` |

## 5. Analisis MVC

Aplikasi Character Manager menggunakan pola arsitektur Model-View-Controller (MVC).

### Model

Model bertanggung jawab mengelola data karakter. Pada aplikasi ini, class `CharacterManager` menyediakan method untuk menambahkan, mencari, menghapus, menampilkan seluruh karakter, dan memfilter karakter berdasarkan role.

### View

View bertanggung jawab menampilkan tampilan aplikasi kepada pengguna. Pada project ini, tampilan dibuat menggunakan JavaFX FXML melalui file `CharacterView.fxml`.

### Controller

Controller menghubungkan View dengan Model. Class `CharacterController` menangani event dari pengguna, seperti menyimpan karakter, memilih kartu, menghapus karakter, dan melakukan filter role.

Dengan penerapan MVC, kode program menjadi lebih terstruktur dan lebih mudah dikembangkan.

## 6. Regression Testing Sprint #7

Pengujian regresi dilakukan untuk memastikan fitur yang sudah tersedia pada Sprint #7 tetap dapat digunakan setelah penambahan fitur Sprint #8.

| No. | Fitur Sprint #7 | Hasil Pengujian | Status |
|---|---|---|---|
| 1 | Menampilkan daftar karakter | Daftar karakter tampil | Lulus |
| 2 | Menambahkan karakter | Karakter berhasil ditambahkan | Lulus |
| 3 | Validasi nama | Perlu pengujian ulang | Belum diuji |
| 4 | Pemilihan role | Role dapat dipilih | Lulus |
| 5 | Pengaturan level | Level dapat diatur | Lulus |
| 6 | Menghitung jumlah karakter | Jumlah karakter tampil | Lulus |

## 7. Screenshot Aplikasi

Screenshot berikut merupakan bukti implementasi fitur Sprint #8. Simpan gambar asli dari aplikasi ke folder `screenshots` di dalam folder `CharacterManagerFX`.

### 7.1 Name Counter

![Screenshot Name Counter](01-name-counter.png.png.png)

### 7.2 Card Hover

![Screenshot Card Hover](02-card-hover.png.png)

### 7.3 Card Selection

![Screenshot Card Selection](03-card-selection.png.png)

### 7.4 Role Filter

![Screenshot Role Filter](04-role-filter.png.png)

## 8. Google Docs Analisis TP19

**Link Google Docs:** https://docs.google.com/document/d/1kl9GSGdtgYiEHjGCKy_ZnuJ-yf-BhFfknn1tSqsNdXk/edit?usp=sharing

Dokumen Google Docs berisi enam pembahasan mengenai JavaFX Event Model, FXML dan registrasi event, Capturing dan Bubbling, EventHandler dan ChangeListener, pembagian tanggung jawab MVC, serta alur proses penyimpanan karakter.

## 9. Kesimpulan

Pada Sprint #8, aplikasi Character Manager dikembangkan dengan menambahkan berbagai fitur Event Handling menggunakan ActionEvent, MouseEvent, KeyEvent, dan ChangeListener. Fitur tersebut membuat interaksi pengguna menjadi lebih mudah dan responsif.

Selain itu, penerapan konsep MVC membantu memisahkan pengelolaan data, tampilan, dan proses interaksi. Dengan demikian, aplikasi menjadi lebih terstruktur dan lebih mudah dikembangkan untuk sprint berikutnya.