# Real AMOLED Dark

A lightweight, single-purpose LSPosed / Vector (Xposed) module that replaces grayish and brownish dark-mode backgrounds on Android 12–17 with **true AMOLED Pitch Black (`#000000`)**.

## Features

- **System-Wide Material You / Monet AMOLED Black (`com.android.systemui`)**
  - Overrides `system_background_dark`, `system_surface_dark`, `system_surface_container*_dark`, `system_surface_tint_dark`, and `system_neutral1/2_800–900` to pure `#000000` and clean neutral dark tones.
  - Eliminates warm/brownish wallpaper tinting on dark surfaces without changing your wallpaper.
  - Leaves Light Mode completely untouched.
- **Surgical Per-App AMOLED Black (Any App Added to Scope)**
  - Targets apps that ignore Material You and hardcode dark-gray backgrounds (e.g., **Google Play Store**, **Google App / Discover**, **Google Maps**, **WhatsApp**, **Instagram**, **YouTube**, **Brave**, etc.).
  - Active **only in Dark Mode**; converts low-saturation dark backgrounds (`#131314`, `#222429`, `#0B141A`, `#111B21`, `#121212`, etc.) to `#000000` and elevated bars/chips (`#1E1F20`, `#2C2E34`, etc.) to `#0B0B0B` / `#0D0D0D`.
  - Never touches text, icons, accent buttons, photos, or Light Mode.

## Requirements

- Rooted Android 12–17 device (KernelSU / KernelSU Next / APatch / Magisk)
- **LSPosed** or **Vector** (for Android 17)

## Installation

1. Download **`RealAmoledDark_v1.0_by_Darkozof.apk`** from the [Releases](../../releases) page and install it.
2. Open **LSPosed / Vector** → **Modules** → enable **Real AMOLED Dark**.
3. Configure **Scope**:
   - Check **System UI (`com.android.systemui`)** for system-wide Material You / Monet apps (Gmail, Drive, Settings, Gemini, etc.).
   - Optionally check any 3rd-party apps with hardcoded dark gray backgrounds (e.g., **Google Play Store**, **Google**, **Maps**, **WhatsApp**, **Instagram**, **YouTube**).
4. Reboot your device (or restart System UI and the selected apps).

## Disclaimer

- Tested on POCO F8 Pro running HyperOS 4 (Android 17) with KernelSU + ReZygisk + Vector.
- Purely systemless Xposed module — does not modify system partitions and can be disabled or uninstalled anytime.

## Author

Created by **Darkozof** — MIT License.
