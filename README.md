# Real AMOLED Dark

[English](#english) | [Türkçe](#t%C3%BCrk%C3%A7e)

---

## English

A lightweight, single-purpose LSPosed / Vector (Xposed) module that replaces grayish and brownish dark-mode backgrounds on Android 12–17 with **true AMOLED Pitch Black (`#000000`)**.

### Features

- **System-Wide Material You / Monet AMOLED Black (`com.android.systemui`)**
  - Overrides `system_background_dark`, `system_surface_dark`, `system_surface_container*_dark`, `system_surface_tint_dark`, and `system_neutral1/2_800–900` to pure `#000000` and clean neutral dark tones.
  - Eliminates warm/brownish wallpaper tinting on dark surfaces without changing your wallpaper.
  - Leaves Light Mode completely untouched.
- **Surgical Per-App AMOLED Black (Any App Added to Scope)**
  - Targets apps that ignore Material You and hardcode dark-gray backgrounds (e.g., **Google Play Store**, **Google App / Discover**, **Google Maps**, **WhatsApp**, **Instagram**, **YouTube**, **Brave**, etc.).
  - Active **only in Dark Mode**; converts low-saturation dark backgrounds (`#131314`, `#222429`, `#0B141A`, `#111B21`, `#121212`, etc.) to `#000000` and elevated bars/chips (`#1E1F20`, `#2C2E34`, etc.) to `#0B0B0B` / `#0D0D0D`.
  - Never touches text, icons, accent buttons, photos, or Light Mode.

### Requirements

- Rooted Android 12–17 device (KernelSU / KernelSU Next / APatch / Magisk)
- **LSPosed** or **Vector** (for Android 17)

### Installation

1. Download **`RealAmoledDark_v1.0_by_Darkozof.apk`** from the [Releases](../../releases) page and install it.
2. Open **LSPosed / Vector** → **Modules** → enable **Real AMOLED Dark**.
3. Configure **Scope**:
   - Check **System UI (`com.android.systemui`)** for system-wide Material You / Monet apps (Gmail, Drive, Settings, Gemini, etc.).
   - Optionally check any 3rd-party apps with hardcoded dark gray backgrounds (e.g., **Google Play Store**, **Google**, **Maps**, **WhatsApp**, **Instagram**, **YouTube**).
4. Reboot your device (or restart System UI and the selected apps).

### Disclaimer

- Tested on POCO F8 Pro running HyperOS 4 (Android 17) with KernelSU + ReZygisk + Vector.
- Purely systemless Xposed module — does not modify system partitions and can be disabled or uninstalled anytime.

---

## Türkçe

Android 12–17 cihazlarda koyu moddaki gri ve kahverengi arka plan tonlarını **gerçek AMOLED saf siyaha (`#000000`)** dönüştüren hafif, tek amaçlı LSPosed / Vector (Xposed) modülü.

### Özellikler

- **Sistem Geneli Material You / Monet AMOLED Siyah (`com.android.systemui`)**
  - `system_background_dark`, `system_surface_dark`, `system_surface_container*_dark`, `system_surface_tint_dark` ve `system_neutral1/2_800–900` renklerini saf `#000000` ve temiz nötr koyu tonlara çevirir.
  - Duvar kağıdınızı değiştirmeden koyu yüzeylerdeki sıcak/kahverengi tonlamayı ortadan kaldırır.
  - Açık moda (Light Mode) kesinlikle dokunmaz.
- **Uygulama Bazlı Cerrahi AMOLED Siyah (Kapsama Eklenen Tüm Uygulamalar)**
  - Material You kullanmayıp kendi sabit koyu gri zeminini çizen uygulamaları (**Google Play Store**, **Google / Discover**, **Haritalar**, **WhatsApp**, **Instagram**, **YouTube**, **Brave** vb.) hedefler.
  - **Yalnızca koyu modda** çalışır; düşük doygunluklu koyu arka planları (`#131314`, `#222429`, `#0B141A`, `#111B21`, `#121212` vb.) `#000000`, arama çubuğu/alt menü/çipleri (`#1E1F20`, `#2C2E34` vb.) `#0B0B0B` / `#0D0D0D` yapar.
  - Yazılara, ikonlara, vurgu butonlarına, fotoğraflara ve açık moda hiç dokunmaz.

### Gereksinimler

- Root yetkili Android 12–17 cihaz (KernelSU / KernelSU Next / APatch / Magisk)
- **LSPosed** veya **Vector** (Android 17 için)

### Kurulum

1. [Releases (Sürümler)](../../releases) sayfasından **`RealAmoledDark_v1.0_by_Darkozof.apk`** dosyasını indirip kurun.
2. **LSPosed / Vector** → **Modüller** bölümünden **Real AMOLED Dark**'ı etkinleştirin.
3. **Kapsam (Scope)** ayarını yapın:
   - Sistem geneli Material You / Monet uygulamaları (Gmail, Drive, Ayarlar, Gemini vb.) için **`Sistem Arayüzü` (`com.android.systemui`)** işaretleyin.
   - Kendi sabit koyu grisi olan uygulamalar için istediğiniz uygulamaları (**Google Play Store**, **Google**, **Haritalar**, **WhatsApp**, **Instagram**, **YouTube** vb.) kapsamda işaretleyin.
4. Cihazı yeniden başlatın (veya Sistem Arayüzü ile seçtiğiniz uygulamaları yeniden başlatın).

### Notlar

- POCO F8 Pro üzerinde HyperOS 4 (Android 17), KernelSU + ReZygisk + Vector ile test edilmiştir.
- Tamamen systemless Xposed modülüdür; sistem dosyalarına dokunmaz, istediğiniz an kapatılabilir veya kaldırılabilir.

---

## Author / Geliştirici

Created by **Darkozof** — MIT License.
