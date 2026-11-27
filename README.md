# Bad Performance
Namanya doang yang "bad". Mod optimasi client untuk Minecraft Java **1.21.11** (Fabric).

![logo](src/main/resources/assets/badperformance/icon.png)

## Fitur
| Fitur | Default |
|---|---|
| Culling entity jauh (player & Ender Dragon dikecualikan) | 64 blok |
| Culling block entity jauh: chest, sign, dll. (beacon & end gateway dikecualikan) | 48 blok |
| Pengurang partikel | 50% |
| Batas FPS saat jendela tidak aktif | 15 FPS |
| Penghitung FPS di layar | ON |
| Sembunyikan hujan/salju, awan, langit | OFF |
| Tombol BOOST (juga mengubah Video Settings) | manual |

Setting: **Mod Menu > Bad Performance > ikon config**, atau edit `config/badperformance.json`.

## Build di GitHub
1. Buat repository baru, upload **isi** folder ini (`build.gradle` harus ada di root).
2. Pastikan `.github/workflows/build.yml` ikut ter-upload. Kalau tidak: **Add file > Create new file**,
   ketik nama `.github/workflows/build.yml`, lalu paste isinya.
3. Buka tab **Actions > Build Bad Performance** (jalan otomatis tiap push, atau klik **Run workflow**).
4. Setelah centang hijau, download artifact **bad-performance-jar** dan ekstrak.
5. Pakai jar yang **tanpa** akhiran `-sources`.

## Install
Fabric Loader (0.18.0+) untuk 1.21.11, lalu taruh jar di folder `mods`. Mod Menu opsional
(Mod Menu sendiri butuh Fabric API). Bad Performance tidak butuh Fabric API.

## Catatan
- FPS boost tergantung perangkat dan dunia. Bandingkan dengan F3 sebelum dan sesudah.
- Ini bukan pengganti Sodium. Keduanya bisa dicoba bareng, tapi belum diuji; Sodium punya renderer sendiri,
  jadi opsi awan/cuaca bisa saja berperilaku berbeda.
- Culling entity bisa menyembunyikan mob jauh. Pilih "Vanilla" kalau tidak mau.
