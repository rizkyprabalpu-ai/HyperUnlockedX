# HyperUnlocked X

Modul ShizuPosed/Xposed (Classic API) yang meniru HyperUnlocked (ukriu, GPLv3):
- hook `android.os.SystemProperties` -> nilai dari all.prop (basic + blur + high-end)
- hook `miui.util.FeatureParser` -> fitur dari xml.sh (kamera, galeri, display, AOD, dll)

Build: push ke GitHub, buka tab Actions, unduh artifact APK.
Scope: lihat app/src/main/res/values/arrays.xml.

Lisensi: GPLv3 (turunan dari HyperUnlocked).
