// FIX S6 + S8: kebijakan origin per layanan — satu tabel yang dipakai dua tempat:
//   - S6: allowlist navigasi WebView (tautan di luar allowlist dibuka di browser sistem).
//   - S8: daftar origin yang datanya dihapus saat layanan dihapus dengan wipe.
// Tabel ini ditulis dari URL layanan yang ada di ServiceTemplates/ServiceStore
// dan alur login masing-masing layanan yang bisa dipastikan dari kode + perilaku
// web yang umum. Alur login yang butuh uji perangkat ditandai di bawah.
//
// Batasan yang disadari:
//   - registrableDomain() mengambil dua label terakhir host. Itu benar untuk
//     semua domain bawaan (semua .com/.org/.me/.be satu label TLD), tetapi SALAH
//     untuk public suffix multi-label (mis. example.co.uk -> "co.uk"). Karena
//     itu registrableDomain() HANYA dipakai untuk layanan bawaan (id yang ada
//     di tabel); layanan kustom memakai aturan ketat "host layanan persis atau
//     subdomainnya" sehingga tidak ada jebakan co.uk.
//   - Domain autentikasi yang diizinkan adalah yang memang dipakai alur login
//     layanan itu (lihat komentar per layanan). Domain lain dari perusahaan
//     yang sama yang bukan jalur login TIDAK diizinkan.
package id.sodium.spike.kotlin;

import android.net.Uri;
import java.util.Locale;

public final class ServiceOriginPolicy {
    private ServiceOriginPolicy() {
    }

    // Registrable domain yang boleh dinavigasi di dalam WebView layanan.
    // Mengembalikan null untuk layanan kustom (tidak ada di tabel) — pemanggil
    // lalu memakai aturan ketat host-layanan-atau-subdomainnya.
    public static String[] allowedDomainsFor(String serviceId) {
        if (serviceId == null) {
            return null;
        }
        switch (serviceId) {
            case "whatsapp":
                // Login QR tetap di web.whatsapp.com; wa.me adalah domain
                // tautan resmi WhatsApp (sering muncul di dalam chat).
                return new String[]{"whatsapp.com", "wa.me"};
            case "telegram":
                // Login tetap di web.telegram.org (termasuk oauth.telegram.org);
                // t.me adalah domain tautan resmi Telegram (sering di dalam chat).
                return new String[]{"telegram.org", "t.me"};
            case "instagram":
                // Login bisa lewat Facebook ("Login with Facebook") — jalur
                // autentikasi resmi, bukan sekadar tautan keluar.
                return new String[]{"instagram.com", "facebook.com", "fb.com", "fb.watch"};
            case "tiktok":
                return new String[]{"tiktok.com"};
            case "x":
                // twitter.com masih dipakai redirect lama + api login X.
                return new String[]{"x.com", "twitter.com"};
            case "facebook":
                // fb.com / fb.watch adalah domain tautan resmi Facebook.
                return new String[]{"facebook.com", "fb.com", "fb.watch"};
            case "youtube":
                // Login YouTube lewat accounts.google.com; youtu.be adalah
                // domain tautan pendek resmi YouTube.
                return new String[]{"youtube.com", "google.com", "youtu.be"};
            case "gmail":
                // Gmail adalah keluarga Google SSO: mail + accounts + drive
                // (lampiran) semuanya di bawah google.com. Sesi Google memang
                // dibagi antar subdomain Google — itu sifat SSO Google sendiri,
                // bukan celah yang dibuka aplikasi ini.
                return new String[]{"google.com"};
            default:
                return null;
        }
    }

    // Origin https yang datanya dihapus saat layanan dihapus dengan wipe (S8).
    // Selalu diawali origin layanan itu sendiri, ditambah origin autentikasi
    // yang memang menyimpan sesi layanan itu (mis. accounts.google.com untuk
    // Gmail/YouTube — sesi Google tidak tinggal di mail.google.com saja).
    public static String[] wipeOriginsFor(ServiceDef def) {
        String host = hostOf(def.getUrl());
        if (host == null) {
            return new String[0];
        }
        String scheme = "https";
        try {
            String s = Uri.parse(def.getUrl()).getScheme();
            if ("http".equals(s) || "https".equals(s)) {
                scheme = s;
            }
        } catch (Exception e) {
            // Pakai default https.
        }
        String serviceOrigin = scheme + "://" + host;
        switch (def.getId()) {
            case "gmail":
            case "youtube":
                return new String[]{serviceOrigin, "https://accounts.google.com"};
            case "instagram":
                return new String[]{serviceOrigin, "https://www.facebook.com"};
            case "x":
                return new String[]{serviceOrigin, "https://twitter.com"};
            default:
                return new String[]{serviceOrigin};
        }
    }

    // Apakah navigasi ke host ini boleh dimuat di WebView layanan ini?
    public static boolean isAllowedHost(ServiceDef def, String host) {
        if (def == null || host == null) {
            return false;
        }
        String h = host.toLowerCase(Locale.ROOT);
        String[] allowed = allowedDomainsFor(def.getId());
        if (allowed != null) {
            String reg = registrableDomain(h);
            for (String d : allowed) {
                if (d.equals(reg)) {
                    return true;
                }
            }
            return false;
        }
        // Layanan kustom (uji-a, uji-b, buatan pengguna): hanya host layanan
        // persis atau subdomainnya — tanpa tebakan registrable domain.
        String serviceHost = hostOf(def.getUrl());
        if (serviceHost == null) {
            // URL layanan rusak — tidak ada yang bisa dijaga; biarkan WebView
            // menangani (layanan itu memang sudah tidak bisa dimuat).
            return true;
        }
        String sh = serviceHost.toLowerCase(Locale.ROOT);
        return h.equals(sh) || h.endsWith("." + sh);
    }

    // Host dari sebuah URL, atau null bila URL tidak valid / tanpa host.
    public static String hostOf(String url) {
        if (url == null) {
            return null;
        }
        try {
            return Uri.parse(url).getHost();
        } catch (Exception e) {
            return null;
        }
    }

    // Dua label terakhir host ("web.whatsapp.com" -> "whatsapp.com").
    // HANYA benar untuk TLD satu label — lihat batasan di atas.
    public static String registrableDomain(String host) {
        if (host == null) {
            return null;
        }
        String h = host.toLowerCase(Locale.ROOT);
        while (h.endsWith(".")) {
            h = h.substring(0, h.length() - 1);
        }
        String[] parts = h.split("\\.");
        if (parts.length < 2) {
            return h;
        }
        return parts[parts.length - 2] + "." + parts[parts.length - 1];
    }
}
