# Sodium-Android

> **Sodium App 0.7.3 — spike jalur Kotlin untuk Sodium Android.**
> Aplikasi uji (spike), bukan produk final.

Repo ini adalah **rekonstruksi dari APK** — repo aslinya hilang, jadi repo ini
dibangun ulang dari APK `Sodium-App-0.7.3_0_sp5l.apk` yang tersisa di HP Agung.
Repo ini repo baru yang terpisah (bukan branch di repo Sodium desktop):
**https://github.com/aindranto/Sodium-Android**

## Apa itu Sodium App?

Sodium App membuka layanan web favoritmu — WhatsApp, Instagram, situs apa pun —
dari satu tempat, masing-masing dengan WebView dan sesinya sendiri. Ketuk tombol
logo melayang untuk membuka drawer layanan; dari Kelola Layanan kamu bisa
mengurutkan layanan, mengganti ikonnya, mengecualikannya dari eviksi (pin),
dan menonaktifkannya tanpa menghapus data dan sesinya.

## Fitur (dipulihkan dari APK)

- **Layanan web dalam WebView** — template bawaan: WhatsApp Web, Telegram Web,
  Instagram, TikTok, X, Facebook, YouTube, Gmail; plus layanan custom
  (tambah URL sendiri, normalisasi URL otomatis).
- **User-agent desktop** — WhatsApp, Telegram, dan Gmail memakai UA desktop
  `Chrome/131.0.0.0` di Windows 10, supaya WhatsApp Web mau tampil di HP.
- **Pool WebView + eviksi LRU** — batas layanan hidup (default 3, bisa diubah);
  layanan yang dilepas dari layar tetap hidup, yang paling lama tidak dipakai
  di-destroy (kecuali yang di-pin). Sesi/storage TIDAK dihapus saat eviksi.
- **Badge unread dari judul halaman** — regex `\((\d+)\)` pada title WebView.
- **Multi-Profile (AndroidX WebKit)** — sesi per layanan terisolasi lewat
  `ProfileStore`; layar Diagnostik memeriksa dukungan `MULTI_PROFILE` dan
  14 fitur WebView lain di perangkat.
- **Kelola Layanan** — urutkan, ganti ikon (huruf/monogram, teks, gambar dari
  galeri, warna + hue), pin (kecualikan dari eviksi), nonaktifkan tanpa hapus
  sesi; hapus layanan dengan opsi hapus data login asal situsnya (cookie +
  Web Storage per origin).
- **Ikon layanan** — `FaviconFetcher` (ambil favicon situs) + `IconStore`
  (ikon custom tersimpan lokal).
- **Tombol logo melayang** — bisa di-drag ke tepi layar, atur posisi,
  opasitas saat idle, dan mode tampil.
- **Diagnostik** — info perangkat, versi Android, paket System WebView,
  daftar profil Multi-Profile yang ada, dan log event (maks 300 baris).
- **Mode senyap** (tahan notifikasi sampai waktu tertentu) dan layar Tentang.

Penyimpanan lokal: `SharedPreferences` `sodium_kotlin_spike` — layanan
(`user_services_v1`, JSON), `alive_limit`, `pinned`, pengaturan tombol,
dan `coachSeen`. Tidak ada server, tidak ada akun, tidak ada analitik.

## Teknologi (dipulihkan dari APK)

| Komponen | Versi |
|---|---|
| Bahasa | Kotlin 2.2.0 (kode di repo ini berupa **Java hasil decompile JADX** — lihat "Provenance") |
| Build | AGP 9.5.2, Gradle 9.5.0, compileSdk 36, minSdk 26, targetSdk 36 |
| UI | Jetpack Compose 1.9.2, Material 3 1.4.0, material-icons-core 1.7.8 |
| WebView | AndroidX WebKit 1.14.0 |
| Lainnya | activity 1.10.1, lifecycle 2.9.4, core-ktx 1.15.0, coroutines 1.8.1 |

- `applicationId` / package: `id.sodium.spike.kotlin`
- `versionName` 0.7.3, `versionCode` 11
- Satu Activity (`MainActivity`), tanpa Service. Izin: `INTERNET` saja.

## Cara build

```bash
# Butuh JDK 17+ dan Android SDK (API 36 + build-tools 36).
export ANDROID_HOME=$HOME/Android/Sdk   # sesuaikan
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

Rilis (butuh keystore — lihat "Signing" di bawah):

```bash
./gradlew assembleRelease
```

## Provenance — baca dulu sebelum mengedit

Repo ini **bukan source asli**. Repo aslinya hilang; yang tersisa hanya APK
`Sodium-App-0.7.3_0_sp5l.apk` (7,5 MB, SHA-256
`ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c`).

| Bagian | Status |
|---|---|
| 47 file Java di `app/src/main/java/id/sodium/spike/kotlin/` | **Dipulihkan** — output JADX 1.5.7 dari `classes.dex`/`classes2.dex` (430 class, tidak ter-obfuscate). Fungsional, tapi berupa Java hasil decompile: nama variabel generik (`r4`, `z2`), komentar `/* JADX WARN */`, dan logika Compose yang berisik. Tiap file punya header "Dipulihkan dari APK". |
| `AndroidManifest.xml`, `strings.xml` (`app_name`), `styles.xml` (`Theme.SodiumKotlinSpike`), `sodium_icon.png`, `ic_launcher*.png` | **Dipulihkan** dari resources APK. |
| Versi dependensi (`gradle/libs.versions.toml`), AGP 9.5.2, SDK 26/36 | **Dipulihkan** dari `META-INF/*.version` dan `app-metadata.properties` di APK. |
| 3 artefak decompile yang tidak bisa dikompilasi | **Diperbaiki** dan ditandai `RECOVERY-FIX`: `ServiceStore.java` (tipe `?? OptString`), `MainActivityKt.java:4308` (dirty-flag Compose int/boolean), `Diagnostics.collect()` (urutan assignment). Semantik dipertahankan sesuai bukti bytecode. |
| Komentar, nama file `.kt` asli, history git, `mapping.txt` | **Hilang** — tidak ada di APK. Nama file sumber asli diketahui dari info debug DEX (`MainActivity.kt`, `Services.kt`, `PoolManager.kt`, `Diagnostics.kt`, …) tapi isinya hanya hasil decompile. |
| Ikon launcher density selain xxxhdpi | **Hilang** — APK hanya berisi `mipmap-xxxhdpi`. |
| Baseline profile (`assets/dexopt/baseline.prof`) | **Tidak dibawa** — artefak build, akan dibuat ulang oleh R8/baseline-profile bila diaktifkan. |
| Keystore penanda tangan APK asli | **Hilang** bersama repo — lihat "Signing". |

Analisa lengkap (inventaris DEX, fingerprint signer, dependensi, fitur,
catatan keamanan): `~/workspace/your_files/riset-sodium/Review-APK-Sodium-0.7.3-2026-12-07.md`
— atau `analysis/` di workdir recovery (bukan bagian repo ini).

## Signing — PENTING

APK asli ditandatangani **v2 saja** dengan sertifikat self-signed:

- Subject/Issuer: `CN=Sodium Spike, OU=Spike, O=Sodium, L=Jakarta, C=ID`
- SHA-256 sertifikat: `a248f47a563550a0858d83bd879d3867e76303f7937a898b9a3b4bfa826cc308`
- Berlaku: 3 Des 2026 – 20 Apr 2054

**Keystore aslinya HILANG bersama repo dan tidak bisa dipulihkan dari APK**
(APK hanya berisi sertifikat publik, bukan private key).

Konsekuensinya:

1. Build baru dari repo ini **HARUS memakai keystore baru**.
2. APK hasil build baru **TIDAK BISA menimpa** instalasi APK lama 0.7.3 —
   pengguna lama **wajib uninstall dulu** (data dan sesi login di APK lama
   akan hilang), baru install APK baru.
3. Jangan pernah memasukkan keystore / kata sandi ke repo ini.

## Catatan keamanan (dari review APK)

- `WebView.setWebContentsDebuggingEnabled(true)` aktif di `MainActivity.onCreate`
  — WebView bisa di-debug lewat `chrome://inspect` di perangkat yang sama.
  Matikan sebelum rilis publik.
- `usesCleartextTraffic=false`, `allowBackup=true`. Izin hanya `INTERNET`.
- Tidak ditemukan API key / token / secret di dalam APK (pindai string DEX:
  0 temuan pada pola kunci API, token, dan JWT).
- Sesi login tersimpan di storage WebView per profil; hapus layanan dengan
  opsi "hapus data" akan menghapus cookie + Web Storage origin tersebut.

## Status

- [x] Decompile + inventaris (JADX 1.5.7, androguard 4.1.4)
- [x] Rekonstruksi proyek Android Studio (struktur lengkap)
- [ ] Build `assembleDebug` terverifikasi — _lihat bagian di bawah saat
      pertama kali build di mesin baru_
- [ ] Uji di perangkat (login WhatsApp Web, isolasi sesi, eviksi, badge unread)

Repo ini dibuat sebagai recovery; publikasi ke
https://github.com/aindranto/Sodium-Android menunggu review Agung.
