// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import androidx.webkit.Profile;
import androidx.webkit.ProfileStore;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Diagnostics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lid/sodium/spike/kotlin/Diagnostics;", "", "<init>", "()V", "FEATURES", "", "", "collect", "Lid/sodium/spike/kotlin/Diagnostics$Report;", "context", "Landroid/content/Context;", "Report", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Diagnostics {
    public static final Diagnostics INSTANCE = new Diagnostics();
    private static final List<String> FEATURES = CollectionsKt.listOf(new String[]{"MULTI_PROFILE", WebViewFeature.DOCUMENT_START_SCRIPT, "WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER", WebViewFeature.PROXY_OVERRIDE, WebViewFeature.MULTI_PROCESS, "OFF_SCREEN_PRERASTER", "VISUAL_STATE_CALLBACK", "SAFE_BROWSING_ENABLE", "GET_VARIATIONS_HEADER", "WEB_AUTHENTICATION", "ALGORITHMIC_DARKENING", "USER_AGENT_METADATA", "REQUESTED_WITH_HEADER_ALLOW_LIST", WebViewFeature.ATTRIBUTION_REGISTRATION_BEHAVIOR});
    public static final int $stable = 8;

    private Diagnostics() {
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b0\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b0\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\""}, d2 = {"Lid/sodium/spike/kotlin/Diagnostics$Report;", "", "deviceLine", "", "androidLine", "webViewPackageLine", "featureResults", "", "Lkotlin/Pair;", "", "profileNames", "profileError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getDeviceLine", "()Ljava/lang/String;", "getAndroidLine", "getWebViewPackageLine", "getFeatureResults", "()Ljava/util/List;", "getProfileNames", "getProfileError", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final String androidLine;
        private final String deviceLine;
        private final List<Pair<String, Boolean>> featureResults;
        private final String profileError;
        private final List<String> profileNames;
        private final String webViewPackageLine;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, String str, String str2, String str3, List list, List list2, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = report.deviceLine;
            }
            if ((i & 2) != 0) {
                str2 = report.androidLine;
            }
            if ((i & 4) != 0) {
                str3 = report.webViewPackageLine;
            }
            if ((i & 8) != 0) {
                list = report.featureResults;
            }
            if ((i & 16) != 0) {
                list2 = report.profileNames;
            }
            if ((i & 32) != 0) {
                str4 = report.profileError;
            }
            List list3 = list2;
            String str5 = str4;
            return report.copy(str, str2, str3, list, list3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceLine() {
            return this.deviceLine;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAndroidLine() {
            return this.androidLine;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWebViewPackageLine() {
            return this.webViewPackageLine;
        }

        public final List<Pair<String, Boolean>> component4() {
            return this.featureResults;
        }

        public final List<String> component5() {
            return this.profileNames;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getProfileError() {
            return this.profileError;
        }

        public final Report copy(String deviceLine, String androidLine, String webViewPackageLine, List<Pair<String, Boolean>> featureResults, List<String> profileNames, String profileError) {
            Intrinsics.checkNotNullParameter(deviceLine, "deviceLine");
            Intrinsics.checkNotNullParameter(androidLine, "androidLine");
            Intrinsics.checkNotNullParameter(webViewPackageLine, "webViewPackageLine");
            Intrinsics.checkNotNullParameter(featureResults, "featureResults");
            return new Report(deviceLine, androidLine, webViewPackageLine, featureResults, profileNames, profileError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return Intrinsics.areEqual(this.deviceLine, report.deviceLine) && Intrinsics.areEqual(this.androidLine, report.androidLine) && Intrinsics.areEqual(this.webViewPackageLine, report.webViewPackageLine) && Intrinsics.areEqual(this.featureResults, report.featureResults) && Intrinsics.areEqual(this.profileNames, report.profileNames) && Intrinsics.areEqual(this.profileError, report.profileError);
        }

        public int hashCode() {
            int iHashCode = ((((((this.deviceLine.hashCode() * 31) + this.androidLine.hashCode()) * 31) + this.webViewPackageLine.hashCode()) * 31) + this.featureResults.hashCode()) * 31;
            List<String> list = this.profileNames;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.profileError;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Report(deviceLine=" + this.deviceLine + ", androidLine=" + this.androidLine + ", webViewPackageLine=" + this.webViewPackageLine + ", featureResults=" + this.featureResults + ", profileNames=" + this.profileNames + ", profileError=" + this.profileError + ")";
        }

        public Report(String deviceLine, String androidLine, String webViewPackageLine, List<Pair<String, Boolean>> featureResults, List<String> list, String str) {
            Intrinsics.checkNotNullParameter(deviceLine, "deviceLine");
            Intrinsics.checkNotNullParameter(androidLine, "androidLine");
            Intrinsics.checkNotNullParameter(webViewPackageLine, "webViewPackageLine");
            Intrinsics.checkNotNullParameter(featureResults, "featureResults");
            this.deviceLine = deviceLine;
            this.androidLine = androidLine;
            this.webViewPackageLine = webViewPackageLine;
            this.featureResults = featureResults;
            this.profileNames = list;
            this.profileError = str;
        }







        public final List<Pair<String, Boolean>> getFeatureResults() {
            return this.featureResults;
        }

        public final List<String> getProfileNames() {
            return this.profileNames;
        }


    }

    public final Report collect(Context context) {
        return collect(context, null);
    }

    // FIX T2: varian dengan pool — daftar profil yang dilaporkan adalah
    // profil yang BENAR-BENAR dipakai tiap layanan (bukan sekadar daftar
    // mentah ProfileStore yang dulu menyesatkan: dukungan MULTI_PROFILE
    // ditampilkan seolah-olah isolasi ada, padahal tidak ada layanan yang
    // memakai profil). Tanpa pool, perilaku lama dipertahankan (daftar
    // mentah store) supaya pemanggil lama tidak berubah.
    public final Report collect(Context context, WebViewPoolManager pool) {
        // RECOVERY-FIX: jadx menaruh loop pengecekan fitur SEBELUM arrayList/it
        // di-assign (definite-assignment error di javac). Ditulis ulang dengan
        // urutan benar; semantik sama: cek tiap fitur, cari MULTI_PROFILE,
        // baca ProfileStore bila didukung.
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo currentWebViewPackage;
        try {
            currentWebViewPackage = WebViewCompat.getCurrentWebViewPackage(context);
        } catch (Throwable unused) {
            currentWebViewPackage = null;
        }
        List<Pair<String, Boolean>> featureResults = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(FEATURES, 10));
        for (String feature : FEATURES) {
            boolean supported = false;
            try {
                supported = WebViewFeature.isFeatureSupported(feature);
            } catch (Throwable unused) {
            }
            featureResults.add(TuplesKt.to(feature, Boolean.valueOf(supported)));
        }
        Boolean multiProfileSupported = null;
        for (Pair<String, Boolean> pair : featureResults) {
            if (Intrinsics.areEqual(pair.getFirst(), "MULTI_PROFILE")) {
                multiProfileSupported = pair.getSecond();
                break;
            }
        }
        List<String> profileNames = null;
        String profileError = null;
        if (pool != null) {
            profileNames = serviceProfileLines(pool, multiProfileSupported);
        } else if (multiProfileSupported != null && multiProfileSupported.booleanValue()) {
            try {
                List<String> allProfileNames = ProfileStore.getInstance().getAllProfileNames();
                Intrinsics.checkNotNullExpressionValue(allProfileNames, "getAllProfileNames(...)");
                profileNames = CollectionsKt.toList(allProfileNames);
            } catch (Throwable th) {
                String message = th.getMessage();
                profileError = message == null ? th.getClass().getSimpleName() : message;
            }
        }
        String deviceLine = Build.MANUFACTURER + " " + Build.MODEL;
        String androidLine = "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")";
        String webViewPackageLine = currentWebViewPackage != null
                ? currentWebViewPackage.packageName + " versi " + currentWebViewPackage.versionName
                : "tidak diketahui";
        return new Report(deviceLine, androidLine, webViewPackageLine, featureResults, profileNames, profileError);
    }

    // FIX T2: satu baris per layanan: "<nama> → <profil>" — profil yang
    // benar-benar dipakai (dibaca dari WebView hidup bila ada) atau yang
    // akan dipakai (nama dari kebijakan, ditandai "(belum dibuat)" bila
    // belum ada di store). Bila MULTI_PROFILE tidak didukung, semua
    // layanan berbagi profil default — ditulis jujur, bukan disembunyikan.
    // Profil di store yang tidak dipakai layanan mana pun (mis. sisa
    // layanan yang dihapus dan profilnya gagal dihapus) ikut dicantumkan.
    private static List<String> serviceProfileLines(WebViewPoolManager pool, Boolean multiProfileSupported) {
        ArrayList<String> lines = new ArrayList<>();
        if (multiProfileSupported == null || !multiProfileSupported.booleanValue()) {
            for (ServiceRuntime rt : pool.getRuntimes().values()) {
                lines.add(rt.getDef().getName() + " → profil default (tidak terisolasi)");
            }
            return lines;
        }
        List<String> storeNames = null;
        try {
            storeNames = ProfileStore.getInstance().getAllProfileNames();
        } catch (Throwable unused) {
            storeNames = null;
        }
        for (ServiceRuntime rt : pool.getRuntimes().values()) {
            ServiceDef def = rt.getDef();
            String profileName = ServiceProfilePolicy.profileNameFor(def.getId());
            if (profileName == null) {
                lines.add(def.getName() + " → profil default (ID tidak valid)");
                continue;
            }
            // WebView hidup: baca profil yang benar-benar dipakai.
            String actual = null;
            try {
                WebView webView = pool.webViewOf(def.getId());
                if (webView != null) {
                    Profile profile = WebViewCompat.getProfile(webView);
                    if (profile != null) {
                        actual = profile.getName();
                    }
                }
            } catch (Throwable unused) {
                actual = null;
            }
            String shown = actual != null ? actual : profileName;
            String suffix = "";
            if (actual == null && (storeNames == null || !storeNames.contains(profileName))) {
                suffix = " (belum dibuat)";
            }
            lines.add(def.getName() + " → " + shown + suffix);
        }
        if (storeNames != null) {
            for (String name : storeNames) {
                if (Profile.DEFAULT_PROFILE_NAME.equals(name)) {
                    continue;
                }
                boolean used = false;
                for (ServiceRuntime rt : pool.getRuntimes().values()) {
                    if (name.equals(ServiceProfilePolicy.profileNameFor(rt.getDef().getId()))) {
                        used = true;
                        break;
                    }
                }
                if (!used) {
                    lines.add(name + " (tidak dipakai layanan mana pun)");
                }
            }
        }
        return lines;
    }
}
