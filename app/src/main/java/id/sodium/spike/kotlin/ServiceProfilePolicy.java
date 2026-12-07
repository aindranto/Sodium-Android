// FIX T2: kebijakan profil WebView per layanan — isolasi sesi sungguhan.
// Sebelumnya semua layanan berbagi profil WebView default (cookie, DOM
// storage, cache bersama), sehingga dua akun layanan yang sama saling
// menimpa sesi, padahal Diagnostik menampilkan dukungan MULTI_PROFILE
// seolah-olah isolasi ada. Sekarang tiap layanan memakai profil sendiri
// (ProfileStore + WebViewCompat.setProfile), dibuat saat WebView layanan
// dibuat; nama profil stabil dari ID layanan ("svc-" + ID yang
// disanitasi). Perangkat tanpa MULTI_PROFILE jatuh ke profil default
// DENGAN log jujur — tidak pernah diklaim terisolasi bila tidak terjadi.
//
// Konsekuensi yang disetujui pengguna: sesi lama hidup di profil default
// dan TIDAK pindah ke profil baru — pengguna harus login ulang sekali ke
// tiap layanan setelah update ini.
//
// Batasan yang disadari:
//   - API Profile (androidx.webkit 1.14.0) diverifikasi dari AAR dengan
//     javap: ProfileStore.getOrCreateProfile/getProfile/getAllProfileNames/
//     deleteProfile, WebViewCompat.setProfile(WebView, String) +
//     getProfile(WebView), Profile.getCookieManager/getWebStorage.
//     setProfile melempar UnsupportedOperationException bila MULTI_PROFILE
//     tidak didukung (bytecode terverifikasi) — karena itu semua pemakaian
//     dijaga isMultiProfileSupported() + try/catch.
//   - setProfile hanya boleh dipanggil sebelum WebView memuat konten apa
//     pun; di sini dipanggil tepat setelah new WebView(...) di
//     WebViewPoolManager.createWebView, sebelum loadUrl.
//   - Nama profil harus stabil dan aman: hanya [A-Za-z0-9._-], sisanya
//     diganti "_", diawali "svc-", maks. 64 karakter.
package id.sodium.spike.kotlin;

import androidx.webkit.Profile;
import androidx.webkit.ProfileStore;
import androidx.webkit.WebViewFeature;

public final class ServiceProfilePolicy {
    private ServiceProfilePolicy() {
    }

    public static final String PROFILE_PREFIX = "svc-";

    /** Nama profil stabil untuk layanan, atau null bila ID tidak bisa dipakai. */
    public static String profileNameFor(String serviceId) {
        if (serviceId == null) {
            return null;
        }
        String s = serviceId.trim();
        if (s.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(PROFILE_PREFIX);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-') {
                sb.append(c);
            } else {
                sb.append('_');
            }
        }
        String name = sb.toString();
        if (name.length() > 64) {
            name = name.substring(0, 64);
        }
        return name;
    }

    /** True bila WebView perangkat mendukung multi-profil. */
    public static boolean isMultiProfileSupported() {
        try {
            return WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE);
        } catch (Throwable t) {
            return false;
        }
    }

    /** Profil layanan, dibuat bila belum ada; null bila tidak didukung/gagal. */
    public static Profile getOrCreateProfileFor(String serviceId) {
        String name = profileNameFor(serviceId);
        if (name == null || !isMultiProfileSupported()) {
            return null;
        }
        try {
            return ProfileStore.getInstance().getOrCreateProfile(name);
        } catch (Throwable t) {
            return null;
        }
    }

    /** Profil layanan bila sudah ada; null bila tidak didukung/belum dibuat/gagal. */
    public static Profile getProfileFor(String serviceId) {
        String name = profileNameFor(serviceId);
        if (name == null || !isMultiProfileSupported()) {
            return null;
        }
        try {
            return ProfileStore.getInstance().getProfile(name);
        } catch (Throwable t) {
            return null;
        }
    }

    /** Hapus profil layanan beserta seluruh datanya; false bila tidak didukung/gagal. */
    public static boolean deleteProfileFor(String serviceId) {
        String name = profileNameFor(serviceId);
        if (name == null || !isMultiProfileSupported()) {
            return false;
        }
        try {
            return ProfileStore.getInstance().deleteProfile(name);
        } catch (Throwable t) {
            return false;
        }
    }
}
