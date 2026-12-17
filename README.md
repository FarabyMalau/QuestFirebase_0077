# QuestFirebase_0077 - Aplikasi Data Siswa (Firebase Firestore + Jetpack Compose)

## Identitas Mahasiswa
- **Nama:** [Isi Nama Anda]
- **NIM:** [Isi NIM Anda]
- **Kelas:** [Isi Kelas Anda]

---

## Deskripsi Proyek
Aplikasi Android berbasis **Kotlin Jetpack Compose** yang terintegrasi dengan **Firebase Firestore** untuk mengelola data siswa (CRUD: Create, Read, Update, Delete).

### Fitur Utama:
1. **Halaman Utama (Home):** Menampilkan daftar siswa dari Firebase Firestore dalam bentuk Card.
2. **Halaman Entry:** Form pendaftaran siswa baru (Nama, Alamat, No Telepon).
3. **Halaman Detail:** Menampilkan detail siswa pilihan dan opsi hapus data dengan konfirmasi dialog.
4. **Halaman Edit:** Mengubah data siswa yang sudah tersimpan di Firestore.

---

## Dokumentasi Hasil Running (Screenshots)

### 1. Halaman Home (Daftar Siswa)
<!-- Tambahkan screenshot Halaman Home di folder screenshots/ -->
![Halaman Home](screenshots/home.png)

### 2. Halaman Entry (Tambah Siswa)
<!-- Tambahkan screenshot Halaman Entry di folder screenshots/ -->
![Halaman Entry](screenshots/entry.png)

### 3. Halaman Detail Siswa
<!-- Tambahkan screenshot Halaman Detail di folder screenshots/ -->
![Halaman Detail](screenshots/detail.png)

### 4. Halaman Edit Siswa
<!-- Tambahkan screenshot Halaman Edit di folder screenshots/ -->
![Halaman Edit](screenshots/edit.png)

### 5. Dialog Konfirmasi Hapus Data
<!-- Tambahkan screenshot Dialog Hapus di folder screenshots/ -->
![Dialog Hapus](screenshots/delete_dialog.png)

### 6. Firebase Firestore Console (Database)
<!-- Tambahkan screenshot Firestore Console di folder screenshots/ -->
![Firestore Console](screenshots/firestore_console.png)

---

## Catatan Konfigurasi Firebase
Aplikasi ini membutuhkan file `google-services.json` dari Firebase Console.
Langkah-langkah penyiapan:
1. Buat proyek baru di [Firebase Console](https://console.firebase.google.com/).
2. Daftarkan aplikasi Android dengan Package Name `com.example.questfirebase_0077`.
3. Unduh file `google-services.json` dan letakkan di folder `app/google-services.json`.
4. Aktifkan **Cloud Firestore** pada mode *Test Mode* / atur security rules sesuai kebutuhan.
5. Jalankan aplikasi di Emulator / Device Android.
