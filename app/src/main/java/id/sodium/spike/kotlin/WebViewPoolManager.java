// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.webkit.WebViewCompat;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PoolManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\u0006J\u0010\u0010-\u001a\u0004\u0018\u00010\u001d2\u0006\u0010.\u001a\u00020\tJ\u0016\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\t2\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020)2\u0006\u00100\u001a\u000201J\u0010\u00103\u001a\u00020)2\u0006\u0010.\u001a\u00020\tH\u0002J\b\u00104\u001a\u00020)H\u0002J\u0018\u00105\u001a\u00020)2\u0006\u0010.\u001a\u00020\t2\u0006\u00106\u001a\u00020\tH\u0002J\u0010\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u0014H\u0003J\u0018\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\tH\u0002J\u000e\u0010=\u001a\u00020)2\u0006\u0010.\u001a\u00020\tJ\u000e\u0010>\u001a\u00020)2\u0006\u0010.\u001a\u00020\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0010\u001a\n \u0011*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lid/sodium/spike/kotlin/WebViewPoolManager;", "", "context", "Landroid/content/Context;", "aliveLimit", "Lkotlin/Function0;", "", "isPinned", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getAliveLimit", "()Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function1;", "appContext", "kotlin.jvm.PlatformType", "runtimes", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Lid/sodium/spike/kotlin/ServiceRuntime;", "getRuntimes", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "events", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "getEvents", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "webViews", "", "Landroid/webkit/WebView;", "mru", "", "value", "currentServiceId", "getCurrentServiceId", "()Ljava/lang/String;", "timeFmt", "Ljava/text/SimpleDateFormat;", "unreadRegex", "Lkotlin/text/Regex;", "log", "", "tag", "message", "aliveCount", "webViewOf", "serviceId", "show", "container", "Landroid/view/ViewGroup;", "detachCurrent", "touch", "evictIfNeeded", "evict", "reason", "createWebView", "rt", "isInitialUrl", "def", "Lid/sodium/spike/kotlin/ServiceDef;", "url", "plantMarker", "checkMarker", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebViewPoolManager {
    public static final int $stable = 8;
    private final Function0<Integer> aliveLimit;
    private final Context appContext;
    private String currentServiceId;
    private final SnapshotStateList<String> events;
    private final Function1<String, Boolean> isPinned;
    private final List<String> mru;
    private final SnapshotStateMap<String, ServiceRuntime> runtimes;
    private final SimpleDateFormat timeFmt;
    // FIX S9: pola badge unread — hanya "(N) " di AWAL judul dengan N
    // 1-4 digit (<= 9999). Pola lama "\((\d+)\)" cocok di mana saja di judul
    // ("Lagu (2024)" terbaca 2024 pesan) dan tanpa batas (overflow
    // menghapus badge). Dipakai juga oleh stripUnreadPrefix() di bawah.
    private static final String UNREAD_PREFIX_PATTERN = "^\\((\\d{1,4})\\)(\\s|$)";
    private final Regex unreadRegex;
    private final Map<String, WebView> webViews;

    /* JADX WARN: Multi-variable type inference failed */
    public WebViewPoolManager(Context context, Function0<Integer> aliveLimit, Function1<? super String, Boolean> isPinned) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aliveLimit, "aliveLimit");
        Intrinsics.checkNotNullParameter(isPinned, "isPinned");
        this.aliveLimit = aliveLimit;
        this.isPinned = (Function1<String, Boolean>) isPinned;
        this.appContext = context.getApplicationContext();
        this.runtimes = SnapshotStateKt.mutableStateMapOf();
        this.events = SnapshotStateKt.mutableStateListOf();
        this.webViews = new LinkedHashMap();
        this.mru = new ArrayList();
        this.timeFmt = new SimpleDateFormat("HH:mm:ss", Locale.US);
        this.unreadRegex = new Regex(UNREAD_PREFIX_PATTERN);
        for (ServiceDef serviceDef : ServiceCatalog.INSTANCE.getServices()) {
            this.runtimes.put(serviceDef.getId(), new ServiceRuntime(serviceDef));
        }
        log("pool", "PoolManager dibuat; batas hidup=" + this.aliveLimit.invoke());
    }

    public final Function0<Integer> getAliveLimit() {
        return this.aliveLimit;
    }

    public final Function1<String, Boolean> isPinned() {
        return this.isPinned;
    }

    public final SnapshotStateMap<String, ServiceRuntime> getRuntimes() {
        return this.runtimes;
    }

    public final SnapshotStateList<String> getEvents() {
        return this.events;
    }

    public final String getCurrentServiceId() {
        return this.currentServiceId;
    }

    public final void log(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.events.add(0, this.timeFmt.format(new Date()) + " [" + tag + "] " + message);
        while (this.events.size() > 300) {
            SnapshotStateList<String> snapshotStateList = this.events;
            snapshotStateList.remove(CollectionsKt.getLastIndex(snapshotStateList));
        }
    }

    // FIX I2: jangan catat URL lengkap di log Diagnostics — hanya skema
    // + host yang dicatat, path/query/fragment disamarkan supaya token
    // sesi atau ID percakapan tidak bocor ke log yang bisa dibagikan
    // pengguna saat melaporkan masalah. Skema non-hierarkis (tel:,
    // mailto:) tidak punya host — dicatat skemanya saja.
    private static String maskUrlForLog(String url) {
        if (url == null) {
            return "<kosong>";
        }
        try {
            Uri parsed = Uri.parse(url);
            String scheme = parsed.getScheme();
            if (scheme == null) {
                return "<disamarkan>";
            }
            String host = parsed.getHost();
            if (host == null) {
                return scheme + "://<disamarkan>";
            }
            return scheme + "://" + host;
        } catch (Exception e) {
            return "<disamarkan>";
        }
    }

    public final int aliveCount() {
        return this.webViews.size();
    }

    // FIX S7: teruskan lifecycle Activity ke semua WebView di pool. Tanpa
    // ini halaman web (audio/video, timer, jaringan) terus berjalan saat
    // aplikasi di latar belakang, dan WebView tidak pernah di-destroy saat
    // Activity selesai. Dipanggil dari MainActivity onPause/onResume/
    // onDestroy (selalu di thread UI, sesuai kontrak lifecycle Activity).
    public final void pauseAll() {
        for (WebView webView : this.webViews.values()) {
            if (webView != null) {
                webView.onPause();
            }
        }
    }

    public final void resumeAll() {
        for (WebView webView : this.webViews.values()) {
            if (webView != null) {
                webView.onResume();
            }
        }
    }

    public final void destroyAll() {
        // Pakai evict() per layanan: lepas dari parent, destroy, set state
        // EVICTED, dan catat di log — sama seperti evict karena batas hidup.
        for (String serviceId : new ArrayList<>(this.webViews.keySet())) {
            evict(serviceId, "activity selesai");
        }
        this.currentServiceId = null;
    }

    public final WebView webViewOf(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return this.webViews.get(serviceId);
    }

    public final boolean show(String serviceId, ViewGroup container) {
        boolean z;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(container, "container");
        // FIX R7: getValue melempar NoSuchElementException bila ID tidak ada
        // (mis. ID basi saat katalog berubah di tengah recomposisi) — pakai
        // get() + null-check supaya gagal-aman, bukan crash.
        ServiceRuntime serviceRuntime = (ServiceRuntime) this.runtimes.get(serviceId);
        if (serviceRuntime == null) {
            log("pool", "show dibatalkan: runtime tidak ditemukan untuk " + serviceId);
            return false;
        }
        // FIX R5: jangan tampilkan layanan nonaktif — mis. layanan aktif
        // yang baru dinonaktifkan lewat Kelola, atau last_service lama yang
        // menunjuk layanan yang sudah nonaktif.
        if (!serviceRuntime.getDef().getEnabled()) {
            log("pool", serviceRuntime.getDef().getName() + ": tidak ditampilkan — layanan nonaktif");
            return false;
        }
        detachCurrent(container);
        WebView webViewCreateWebView = this.webViews.get(serviceId);
        if (webViewCreateWebView == null) {
            webViewCreateWebView = createWebView(serviceRuntime);
            this.webViews.put(serviceId, webViewCreateWebView);
            serviceRuntime.setState(AliveState.ALIVE);
            z = true;
        } else {
            z = false;
        }
        container.addView(webViewCreateWebView, new ViewGroup.LayoutParams(-1, -1));
        webViewCreateWebView.setVisibility(0);
        this.currentServiceId = serviceId;
        touch(serviceId);
        if (z) {
            // FIX S5: muat URL terakhir layanan bila ada dan masih se-host
            // dengan URL awal layanan — navigasi di dalam situs yang sama
            // dipulihkan, baik setelah evict maupun setelah proses dibunuh
            // OS (URL disiapkan di onCreate dari sesi tersimpan). Bila URL
            // tersimpan beda host (mis. URL layanan diubah di Kelola),
            // pakai URL awal layanan — URL sesi sudah kedaluwarsa.
            String startUrl = serviceRuntime.getCurrentUrl();
            if (startUrl == null || !SessionState.sameHost(startUrl, serviceRuntime.getDef().getUrl())) {
                startUrl = serviceRuntime.getDef().getUrl();
            }
            log("pool", "show " + serviceRuntime.getDef().getName() + ": WebView BARU dibuat → memuat " + maskUrlForLog(startUrl));
            webViewCreateWebView.loadUrl(startUrl);
        } else {
            log("pool", "show " + serviceRuntime.getDef().getName() + ": WebView lama ditampilkan lagi TANPA load ulang");
        }
        evictIfNeeded();
        return z;
    }

    public final void detachCurrent(ViewGroup container) {
        WebView webView;
        Intrinsics.checkNotNullParameter(container, "container");
        String str = this.currentServiceId;
        if (str == null || (webView = this.webViews.get(str)) == null) {
            return;
        }
        if (webView.getParent() == container) {
            container.removeView(webView);
            ServiceRuntime runtime = (ServiceRuntime) this.runtimes.get(str);
            if (runtime != null) {
                log("pool", "hide " + runtime.getDef().getName() + ": dilepas dari layar, tetap hidup (tidak ditutup)");
            }
        }
        this.currentServiceId = null;
    }

    private final void touch(String serviceId) {
        this.mru.remove(serviceId);
        this.mru.add(serviceId);
    }

    private final void evictIfNeeded() {
        Object next;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.aliveLimit.invoke().intValue(), 1);
        while (this.webViews.size() > iCoerceAtLeast) {
            Iterator<String> it = this.mru.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = (String) next;
                if (!Intrinsics.areEqual(str, this.currentServiceId) && !this.isPinned.invoke(str).booleanValue() && this.webViews.containsKey(str)) {
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 == null) {
                return;
            } else {
                evict(str2, "melewati batas hidup (" + iCoerceAtLeast + ")");
            }
        }
    }

    // FIX R6: tegakkan batas hidup segera — evictIfNeeded() sebelumnya
    // hanya dipanggil dari show(), sehingga menurunkan batas tidak
    // berpengaruh sampai layanan lain dibuka.
    public final void enforceAliveLimit() {
        evictIfNeeded();
    }

    private final void evict(String serviceId, String reason) {
        WebView webViewRemove = this.webViews.remove(serviceId);
        if (webViewRemove == null) {
            return;
        }
        this.mru.remove(serviceId);
        ViewParent parent = webViewRemove.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webViewRemove);
        }
        webViewRemove.destroy();
        // FIX R7: lihat show() — runtime bisa sudah tidak ada.
        ServiceRuntime serviceRuntime = (ServiceRuntime) this.runtimes.get(serviceId);
        if (serviceRuntime != null) {
            serviceRuntime.setState(AliveState.EVICTED);
            log("evict", serviceRuntime.getDef().getName() + " ditutup (" + reason + "). Storage/sesi TIDAK dihapus.");
        }
    }

    // FIX R5: evict WebView layanan yang dinonaktifkan — tanpa ini WebView
    // layanan yang dimatikan pengguna tetap hidup di pool dan terus
    // berjalan. Berbeda dengan removeService() (R4, dipakai saat hapus),
    // runtime dipertahankan supaya layanan bisa diaktifkan lagi tanpa
    // membangun ulang pool; state jadi EVICTED dan WebView dibuat ulang
    // saat layanan diaktifkan lagi lalu dibuka.
    public final void evictService(String serviceId, String reason) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        evict(serviceId, reason);
        if (Intrinsics.areEqual(serviceId, this.currentServiceId)) {
            this.currentServiceId = null;
        }
    }

    // FIX R4: hapus layanan dari pool sepenuhnya — cerminan evict() (hapus
    // dari webViews, lepas dari parent, destroy()) DITAMBAH runtimes.remove
    // dan mru.remove, plus kosongkan currentServiceId bila itu layanan yang
    // dihapus. Dipakai deleteService() supaya rebuildPool() tidak lagi
    // men-destroy WebView yang sama untuk kedua kalinya. Berbeda dengan
    // evict(), runtime diambil lewat get() (null-aman), bukan getValue()
    // yang melempar bila runtime sudah tidak ada.
    public final void removeService(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        ServiceRuntime runtime = (ServiceRuntime) this.runtimes.get(serviceId);
        WebView webView = this.webViews.remove(serviceId);
        this.mru.remove(serviceId);
        this.runtimes.remove(serviceId);
        if (Intrinsics.areEqual(serviceId, this.currentServiceId)) {
            this.currentServiceId = null;
        }
        if (webView == null) {
            return;
        }
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.destroy();
        if (runtime != null) {
            runtime.setState(AliveState.EVICTED);
            log("evict", runtime.getDef().getName() + " ditutup (layanan dihapus). Storage/sesi TIDAK dihapus.");
        }
    }

    // FIX T2: kaitkan WebView baru ke profil layanan itu sendiri — isolasi
    // sesi sungguhan. Dipanggil tepat setelah new WebView(...), sebelum
    // WebView memuat konten apa pun (setProfile melempar bila dipanggil
    // setelah load). Profil baru mulai kosong: sesi lama ada di profil
    // default dan tidak pindah — pengguna harus login ulang sekali ke
    // tiap layanan setelah update ini (dicatat di log bila profil baru
    // dibuat). Bila MULTI_PROFILE tidak didukung atau gagal, WebView
    // memakai profil default bersama dan itu dicatat jujur di log —
    // tidak pernah diklaim terisolasi bila tidak terjadi.
    private final void applyServiceProfile(WebView webView, ServiceDef def) {
        String profileName = ServiceProfilePolicy.profileNameFor(def.getId());
        if (profileName == null) {
            log("profil", def.getName() + ": ID layanan tidak valid — memakai profil default bersama, sesi TIDAK terisolasi.");
            return;
        }
        if (!ServiceProfilePolicy.isMultiProfileSupported()) {
            log("profil", def.getName() + ": MULTI_PROFILE tidak didukung perangkat ini — memakai profil default bersama, sesi TIDAK terisolasi.");
            return;
        }
        try {
            boolean isNew = ServiceProfilePolicy.getProfileFor(def.getId()) == null;
            ServiceProfilePolicy.getOrCreateProfileFor(def.getId());
            WebViewCompat.setProfile(webView, profileName);
            if (isNew) {
                log("profil", def.getName() + ": profil terisolasi baru \"" + profileName + "\" dibuat — sesi lama ada di profil default, login ulang diperlukan sekali.");
            } else {
                log("profil", def.getName() + ": memakai profil terisolasi \"" + profileName + "\" — cookie/storage terpisah dari layanan lain.");
            }
        } catch (Throwable t) {
            log("profil", def.getName() + ": isolasi profil GAGAL (" + t.getClass().getSimpleName() + ") — memakai profil default bersama, sesi TIDAK terisolasi.");
        }
    }

    private final WebView createWebView(final ServiceRuntime rt) {
        final ServiceDef def = rt.getDef();
        WebView webView = new WebView(this.appContext);
        applyServiceProfile(webView, def);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        // FIX I3: matikan akses file lokal — halaman web layanan tidak
        // pernah butuh membaca file://, dan file:// yang dimuat dari
        // halaman web bisa membaca file lain di perangkat. Akses konten
        // (content://) dan mixed content dibiarkan default supaya
        // pemilih file/upload dari layanan tetap jalan dan halaman
        // layanan tidak rusak.
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setLoadWithOverviewMode(def.getDesktopUa());
        settings.setUseWideViewPort(def.getDesktopUa());
        if (def.getDesktopUa()) {
            settings.setUserAgentString(ServiceCatalog.DESKTOP_UA);
        }
        webView.setWebViewClient(new WebViewClient() { // from class: id.sodium.spike.kotlin.WebViewPoolManager.createWebView.2
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                ServiceRuntime serviceRuntime = rt;
                serviceRuntime.setPageStartedCount(serviceRuntime.getPageStartedCount() + 1);
                if (url != null && WebViewPoolManager.this.isInitialUrl(def, url)) {
                    ServiceRuntime serviceRuntime2 = rt;
                    serviceRuntime2.setInitialLoadCount(serviceRuntime2.getInitialLoadCount() + 1);
                    WebViewPoolManager.this.log("load", def.getName() + ": onPageStarted URL awal ke-" + rt.getInitialLoadCount() + " (" + maskUrlForLog(url) + ")");
                } else {
                    WebViewPoolManager.this.log("load", def.getName() + ": onPageStarted (" + maskUrlForLog(url) + ")");
                }
                rt.setCurrentUrl(url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                WebViewPoolManager.this.log("load", def.getName() + ": onPageFinished (" + maskUrlForLog(url) + ")");
                rt.setCurrentUrl(url);
            }

            // FIX S6: allowlist origin. Sebelumnya tidak ada shouldOverrideUrlLoading
            // sama sekali — tautan apa pun dari dalam layanan (mis. tautan di chat
            // WhatsApp) dimuat di WebView yang sama, dengan cookie sesi layanan
            // aktif. Sekarang: navigasi ke origin layanan + domain autentikasi
            // yang dikenal tetap di WebView; tautan di luar itu dibuka di
            // browser sistem. Subframe (iframe, reCAPTCHA, embed) tidak
            // disentuh — hanya navigasi main frame yang difilter.
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                if (request == null || !request.isForMainFrame()) {
                    return false;
                }
                return WebViewPoolManager.this.handleNavigation(def, request.getUrl());
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return WebViewPoolManager.this.handleNavigation(def, url == null ? null : Uri.parse(url));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                CharSequence description;
                Integer numValueOf;
                if (request == null || !request.isForMainFrame()) {
                    return;
                }
                WebViewPoolManager webViewPoolManager = WebViewPoolManager.this;
                String name = def.getName();
                if (error != null) {
                    description = error.getDescription();
                    numValueOf = Integer.valueOf(error.getErrorCode());
                } else {
                    description = null;
                    numValueOf = null;
                }
                webViewPoolManager.log("error", name + ": " + ((Object) description) + " (" + numValueOf + ") pada " + maskUrlForLog(request.getUrl().toString()));
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                ServiceRuntime serviceRuntime = rt;
                serviceRuntime.setRenderProcessGoneCount(serviceRuntime.getRenderProcessGoneCount() + 1);
                WebViewPoolManager.this.log("error", def.getName() + ": renderer MATI (didCrash=" + (detail != null ? Boolean.valueOf(detail.didCrash()) : null) + "). WebView dibuang; sesi di storage tidak ikut hilang.");
                if (WebViewPoolManager.this.webViews.get(def.getId()) == view) {
                    WebViewPoolManager.this.webViews.remove(def.getId());
                    WebViewPoolManager.this.mru.remove(def.getId());
                    rt.setState(AliveState.NOT_CREATED);
                    if (Intrinsics.areEqual(WebViewPoolManager.this.getCurrentServiceId(), def.getId())) {
                        WebViewPoolManager.this.currentServiceId = null;
                    }
                }
                return true;
            }
        });
        webView.setWebChromeClient(new WebChromeClient() { // from class: id.sodium.spike.kotlin.WebViewPoolManager.createWebView.3
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView view, String title) {
                String string;
                MatchResult matchResultFind$default;
                List<String> groupValues;
                String str;
                // FIX S9: judul tanpa pola "(N) " di awal (mis. "Lagu (2024)")
                // TIDAK mengubah badge — nilai unread terakhir dipertahankan,
                // bukan dihapus. Dulu setUnread(null) di sini menghapus badge
                // begitu saja, dan angka tahun terbaca sebagai jumlah pesan.
                // Pengecualian: bila judul baru sama persis dengan judul lama
                // sesudah prefiks dilepas (mis. "(3) WhatsApp" -> "WhatsApp"),
                // itu berarti pesan sudah dibaca — badge dihapus. Tanpa ini
                // badge tidak pernah hilang setelah dibaca.
                String prevTitle = rt.getTitle();
                rt.setTitle(title);
                ServiceRuntime serviceRuntime = rt;
                Integer intOrNull = null;
                boolean matched = false;
                if (title != null && (matchResultFind$default = Regex.find$default(WebViewPoolManager.this.unreadRegex, title, 0, 2, null)) != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                    intOrNull = StringsKt.toIntOrNull(str);
                    matched = intOrNull != null && intOrNull.intValue() <= 9999;
                }
                if (matched) {
                    serviceRuntime.setUnread(intOrNull);
                } else if (prevTitle != null && title != null && serviceRuntime.getUnread() != null
                        && title.equals(stripUnreadPrefix(prevTitle))) {
                    serviceRuntime.setUnread(null);
                }
                WebViewPoolManager webViewPoolManager = WebViewPoolManager.this;
                String name = def.getName();
                Integer unread = rt.getUnread();
                if (unread == null || (string = unread.toString()) == null) {
                    string = "-";
                }
                webViewPoolManager.log("title", name + ": judul=\"" + title + "\" unread=" + string);
            }
        });
        return webView;
    }

    // FIX S9: lepas prefiks "(N) " di awal judul; bila tidak ada prefiks,
    // kembalikan judul apa adanya. Dipakai onReceivedTitle untuk membedakan
    // "pesan dibaca" (judul kehilangan prefiks) dari "judul tidak pernah
    // punya prefiks" (mis. judul video YouTube).
    private static final String stripUnreadPrefix(String title) {
        if (title == null) {
            return null;
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(UNREAD_PREFIX_PATTERN).matcher(title);
        return matcher.find() ? title.substring(matcher.end()) : title;
    }

    private static final String isInitialUrl$host(String str) {
        String host = Uri.parse(str).getHost();
        return host == null ? "" : host;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInitialUrl(ServiceDef def, String url) {
        return Intrinsics.areEqual(isInitialUrl$host(url), isInitialUrl$host(def.getUrl()));
    }

    // FIX S6: penentu navigasi. Mengembalikan true bila navigasi SUDAH ditangani
    // (dibuka di luar WebView / ditelan dengan sengaja), false bila WebView
    // boleh memuatnya. Aturan skema:
    //   - http/https -> cek allowlist per layanan (ServiceOriginPolicy).
    //   - blob/about/data/javascript -> konstruksi internal WebView, bukan
    //     navigasi ke situs luar; biarkan WebView menangani (return false).
    //     blob: dipakai unduhan/media di dalam layanan; data: ber-origin
    //     opaque sehingga tidak bisa membaca cookie/storage layanan.
    //   - sisanya (tel:, mailto:, intent:, market:, ...) -> lempar ke
    //     aplikasi sistem yang bisa menanganinya.
    private final boolean handleNavigation(ServiceDef def, Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            return false;
        }
        String lowerScheme = scheme.toLowerCase(Locale.ROOT);
        if (lowerScheme.equals("blob") || lowerScheme.equals("about")
                || lowerScheme.equals("data") || lowerScheme.equals("javascript")) {
            return false;
        }
        if (!lowerScheme.equals("http") && !lowerScheme.equals("https")) {
            if (openExternal(uri)) {
                log("nav", def.getName() + ": skema " + lowerScheme + " dibuka di aplikasi sistem (" + maskUrlForLog(uri.toString()) + ")");
                return true;
            }
            log("nav", def.getName() + ": tidak ada aplikasi untuk skema " + lowerScheme + " (" + maskUrlForLog(uri.toString()) + ") — tautan tidak dibuka");
            Toast.makeText(this.appContext, "Tidak ada aplikasi untuk membuka tautan ini", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (ServiceOriginPolicy.isAllowedHost(def, uri.getHost())) {
            return false;
        }
        log("nav", def.getName() + ": tautan luar dibuka di browser -> " + maskUrlForLog(uri.toString()));
        Toast.makeText(this.appContext, "Tautan dibuka di browser", Toast.LENGTH_SHORT).show();
        if (openExternal(uri)) {
            return true;
        }
        log("nav", def.getName() + ": browser sistem tidak tersedia — tautan tidak dibuka (" + maskUrlForLog(uri.toString()) + ")");
        Toast.makeText(this.appContext, "Browser sistem tidak tersedia", Toast.LENGTH_SHORT).show();
        return true;
    }

    // FIX S6: buka Uri di aplikasi luar. Mengembalikan true bila intent
    // berhasil dikirim; false bila tidak ada aplikasi yang bisa menangani.
    // Memakai appContext sehingga FLAG_ACTIVITY_NEW_TASK wajib.
    private final boolean openExternal(Uri uri) {
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            if (intent.resolveActivity(this.appContext.getPackageManager()) == null) {
                return false;
            }
            this.appContext.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        } catch (SecurityException e) {
            log("nav", "membuka tautan ditolak sistem (" + maskUrlForLog(uri.toString()) + "): " + e.getMessage());
            return false;
        }
    }

    public final void plantMarker(final String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        WebView webView = this.webViews.get(serviceId);
        // FIX R7: nama diambil null-aman — getValue di sini melempar bila
        // runtime sudah tidak ada (mis. layanan baru dihapus).
        ServiceRuntime runtime = (ServiceRuntime) this.runtimes.get(serviceId);
        String name = runtime != null ? runtime.getDef().getName() : serviceId;
        if (webView == null) {
            log("marker", name + ": tidak ada WebView hidup");
        } else {
            webView.evaluateJavascript("(function(){window.__sodiumMarker='MK-'+Date.now();window.__sodiumSetAt=new Date().toISOString();return window.__sodiumMarker;})()", new ValueCallback() { // from class: id.sodium.spike.kotlin.WebViewPoolManager$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewPoolManager webViewPoolManager = WebViewPoolManager.this;
                    webViewPoolManager.log("marker", name + ": penanda ditanam → " + ((String) obj));
                }
            });
        }
    }

    public final void checkMarker(final String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        WebView webView = this.webViews.get(serviceId);
        // FIX R7: sama seperti plantMarker — nama null-aman.
        ServiceRuntime runtime = (ServiceRuntime) this.runtimes.get(serviceId);
        String name = runtime != null ? runtime.getDef().getName() : serviceId;
        if (webView == null) {
            log("marker", name + ": tidak ada WebView hidup");
        } else {
            webView.evaluateJavascript("(function(){return JSON.stringify({marker:window.__sodiumMarker||null,setAt:window.__sodiumSetAt||null,title:document.title,url:location.href,scrollY:Math.round(window.scrollY)});})()", new ValueCallback() { // from class: id.sodium.spike.kotlin.WebViewPoolManager$$ExternalSyntheticLambda1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewPoolManager webViewPoolManager = WebViewPoolManager.this;
                    webViewPoolManager.log("marker", name + ": cek penanda → " + ((String) obj));
                }
            });
        }
    }
}
