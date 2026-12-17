# QuestFirebase_0077

Aplikasi Android manajemen data siswa menggunakan **Kotlin**, **Jetpack Compose (Material 3)**, arsitektur **MVVM**, dan **Firebase Cloud Firestore** dengan operasi CRUD lengkap.

## Identitas

- **Nama:** Faraby Muzakki Malau
- **NIM:** 20240140077
- **Kelas:** B
- **Repositori:** https://github.com/FarabyMalau/QuestFirebase_0077

## Fitur

- **Create:** Menambahkan data siswa (`nama`, `alamat`, `telpon`) melalui form Entry dengan validasi input wajib diisi.
- **Read:** Menampilkan daftar seluruh siswa dari koleksi `siswa` di Cloud Firestore beserta halaman Detail Siswa.
- **Update:** Mengubah data siswa yang sudah ada dan memperbarui dokumen yang sama di Firestore.
- **Delete:** Menghapus data siswa dengan dialog konfirmasi sebelum data dihapus dari Firestore.

## Struktur Proyek

```text
app/src/main/
├── AndroidManifest.xml
├── res/
│   ├── drawable/
│   │   ├── ic_launcher_background.xml
│   │   ├── ic_launcher_foreground.xml
│   │   └── loading_img.xml
│   └── values/
│       ├── dimens.xml
│       └── strings.xml
└── java/com/example/questfirebase_0077/
    ├── MainActivity.kt
    ├── modeldata/
    │   └── Siswa.kt
    ├── repositori/
    │   ├── ContainerApp.kt
    │   └── RepositorySiswa.kt
    ├── ui/theme/
    ├── view/
    │   ├── controllNavigasi/
    │   │   └── PetaNavigasi.kt
    │   ├── route/
    │   │   ├── DestinasiDetail.kt
    │   │   ├── DestinasiEdit.kt
    │   │   ├── DestinasiEntry.kt
    │   │   ├── DestinasiHome.kt
    │   │   └── DestinasiNavigasi.kt
    │   ├── HalamanDetail.kt
    │   ├── HalamanEdit.kt
    │   ├── HalamanEntry.kt
    │   ├── HalamanHome.kt
    │   └── SiswaTopAppBar.kt
    └── viewmodel/
        ├── DetailViewModel.kt
        ├── EditViewModel.kt
        ├── EntryViewModel.kt
        ├── HomeViewModel.kt
        └── PenyediaViewModel.kt
```

## Hasil Running dan Operasi

Tangkapan layar di bawah diambil dari perangkat fisik/emulator dan Firebase Console, diurutkan sesuai alur pengujian.

### 1. Kondisi awal (database kosong)

Aplikasi pertama kali dibuka, belum ada data siswa.

<img width="341" height="750" alt="image" src="https://github.com/user-attachments/assets/3c53ff5f-d137-4128-90b9-1cb32f3e75e3" />

Koleksi di Firestore juga masih kosong.

<img width="1600" height="858" alt="image" src="https://github.com/user-attachments/assets/bf839794-2aab-4111-a0c6-20c4110932e3" />

### 2. Create: menambah data

Data siswa ditambahkan lewat tombol **+** (halaman Entry Siswa).

<img width="343" height="701" alt="image" src="https://github.com/user-attachments/assets/df05597d-94ef-4d3b-806a-5e8e079a2f70" />

Setelah disimpan, data tampil di halaman Home.

<img width="356" height="773" alt="image" src="https://github.com/user-attachments/assets/08daeaa9-6117-4313-8bf6-b1d8c7d1b22a" />

Dokumen baru muncul di koleksi `siswa` pada Firestore.

<img width="1917" height="977" alt="image" src="https://github.com/user-attachments/assets/6cb5b7b3-9cae-4a79-8037-7e2d41f6ad7c" />

### 3. Read: melihat detail

Klik salah satu item di Home untuk membuka halaman Detail Siswa.

<img width="371" height="787" alt="image" src="https://github.com/user-attachments/assets/d7856ed5-3e75-4a46-aaca-d8c42877fe6e" />

### 4. Update: mengubah data

Tombol edit (ikon pensil) membuka halaman Edit Siswa dengan data yang sudah terisi.

<img width="330" height="696" alt="image" src="https://github.com/user-attachments/assets/fd53af24-d4a0-43c7-9507-b2414f21fc6a" />

Setelah disimpan, Home menampilkan data terbaru.

<img width="335" height="701" alt="image" src="https://github.com/user-attachments/assets/8097d442-178e-45cb-924c-c90400b57b26" />

Field di Firestore ikut berubah pada dokumen yang sama.

<img width="1917" height="1025" alt="image" src="https://github.com/user-attachments/assets/21cde5a9-f785-4152-b698-eac6399b83b9" />

### 5. Delete: menghapus data

Tombol **Hapus** menampilkan dialog konfirmasi.

<img width="332" height="701" alt="image" src="https://github.com/user-attachments/assets/599f9d89-4404-4a60-9ac4-d0924f7750b6" />

Setelah memilih **Ya**, daftar di Home kembali kosong.

<img width="328" height="697" alt="image" src="https://github.com/user-attachments/assets/bc29e60a-8f12-4536-9209-c91107679da0" />

Dokumen sudah tidak ada di Firestore.

<img width="1917" height="1023" alt="image" src="https://github.com/user-attachments/assets/3496de56-f43e-4cdb-bf90-bddc9a86d283" />

5. Pastikan **Android SDK Platform 37** sudah terpasang (sesuai `compileSdk` proyek), lalu lakukan **Sync Project with Gradle Files**.
6. Klik **Run** di emulator atau perangkat Android yang terhubung ke internet.
