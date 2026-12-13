# CatatanKu

Aplikasi catatan sederhana berbasis Android yang dibuat menggunakan **Kotlin**, **XML**, dan **SQLite** sebagai media penyimpanan data (Data Storage). Aplikasi ini merupakan hasil Project 1 PKL dengan topik **Data Storage**.

## Tentang Aplikasi

CatatanKu memungkinkan pengguna membuat, melihat, mengubah, dan menghapus catatan. Semua catatan disimpan secara permanen di database SQLite lokal (file `catatanku.db`), sehingga data tetap ada walaupun aplikasi ditutup atau perangkat dimatikan.

## Fitur (CRUD)

| Fitur | Keterangan |
|-------|------------|
| Create | Menambah catatan baru berisi judul dan isi |
| Read | Menampilkan daftar catatan pada halaman utama |
| Update | Mengubah judul dan isi catatan yang sudah ada |
| Delete | Menghapus catatan dengan dialog konfirmasi |

## Teknologi yang Digunakan

- **Bahasa pemrograman:** Kotlin
- **Antarmuka:** XML Layout (Material Design 3)
- **Penyimpanan data:** SQLite (`SQLiteOpenHelper`)
- **Komponen:** RecyclerView, CardView, TextInputLayout
- **Build system:** Gradle (Kotlin DSL)
- **Minimal Android:** API 24 (Android 7.0)

## Struktur Database

Database: `catatanku.db`

Tabel: `catatan`

| Kolom | Tipe | Keterangan |
|-------|------|------------|
| id | INTEGER | Primary key, auto increment |
| judul | TEXT | Judul catatan (wajib) |
| isi | TEXT | Isi catatan (wajib) |

Operasi database (CRUD) dijalankan melalui kelas `DatabaseHelper`:

- `tambahCatatan()` — INSERT
- `ambilSemuaCatatan()` — SELECT
- `updateCatatan()` — UPDATE
- `hapusCatatan()` — DELETE

## Struktur Proyek

```
CatatanKu/
├── app/
│   └── src/main/
│       ├── java/com/example/catatanku/
│       │   ├── MainActivity.kt
│       │   ├── AddEditActivity.kt
│       │   ├── adapter/CatatanAdapter.kt
│       │   └── data/
│       │       ├── Catatan.kt
│       │       └── DatabaseHelper.kt
│       ├── res/
│       │   ├── layout/
│       │   ├── drawable/
│       │   └── values/
│       └── AndroidManifest.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## Cara Menjalankan Proyek

1. Buka folder proyek ini menggunakan **Android Studio**.
2. Tunggu proses Gradle Sync selesai.
3. Hubungkan perangkat Android atau jalankan Emulator.
4. Klik tombol **Run** (▶).

## Cara Build APK

Melalui Android Studio:
- Menu **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

Atau melalui terminal:
```bash
./gradlew assembleDebug
```

File APK akan tersedia di `app/build/outputs/apk/debug/`.

## Catatan

- File `local.properties` tidak disertakan karena berisi konfigurasi lokal (path SDK) yang berbeda di setiap komputer.
- Folder `build/`, `.gradle/`, dan `.idea/` tidak disertakan karena merupakan file hasil build dan pengaturan IDE.

## Penulis

**Satrio Wibowo** — XII PPLG A, SMKN 2 Surakarta
