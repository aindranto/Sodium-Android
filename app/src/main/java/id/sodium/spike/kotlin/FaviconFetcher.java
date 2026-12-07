// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IconStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lid/sodium/spike/kotlin/FaviconFetcher;", "", "<init>", "()V", "TIMEOUT_MS", "", "MAX_BYTES", "fetch", "Landroid/graphics/Bitmap;", "pageUrl", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchBlocking", "iconCandidates", "", "html", "base", "open", "Ljava/net/HttpURLConnection;", "url", "downloadBytes", "", "downloadText", "downloadBitmap", "decodeIconBytes", "bytes", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FaviconFetcher {
    public static final int $stable = 0;
    public static final FaviconFetcher INSTANCE = new FaviconFetcher();
    private static final int MAX_BYTES = 2097152;
    private static final int TIMEOUT_MS = 8000;

    private FaviconFetcher() {
    }

    /* JADX INFO: renamed from: id.sodium.spike.kotlin.FaviconFetcher$fetch$2, reason: invalid class name */
    /* JADX INFO: compiled from: IconStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "id.sodium.spike.kotlin.FaviconFetcher$fetch$2", f = "IconStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $pageUrl;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, (Continuation) continuation);
            this.$pageUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$pageUrl, (Continuation) continuation);
            anonymousClass2.L$0 = obj;
            return (Continuation<Unit>) (Object) anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) (Object) create(coroutineScope, (Continuation) continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$pageUrl;
            try {
                return FaviconFetcher.INSTANCE.fetchBlocking(str);
            } catch (Throwable th) {
                return null;
            }
        }
    }

    public final Object fetch(String str, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap fetchBlocking(String pageUrl) {
        URL url;
        String host;
        try {
            url = new URL(pageUrl);
        } catch (Throwable th) {
            url = null;
        }
        if (url == null || (host = url.getHost()) == null) {
            return null;
        }
        // RECOVERY-FIX: konstruktor URL(String,String,int,String) melempar MalformedURLException (checked) di Java; di Kotlin asli tidak ada checked exception.
        String string;
        try {
            string = new URL(url.getProtocol(), host, url.getPort(), "").toString();
        } catch (Throwable thUrl) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strTrimEnd = StringsKt.trimEnd(string, '/');
        String strDownloadText = downloadText(pageUrl);
        if (strDownloadText != null) {
            Iterator<String> it = iconCandidates(strDownloadText, pageUrl).iterator();
            while (it.hasNext()) {
                Bitmap bitmapDownloadBitmap = downloadBitmap(it.next());
                if (bitmapDownloadBitmap != null) {
                    return bitmapDownloadBitmap;
                }
            }
        }
        return downloadBitmap(strTrimEnd + "/favicon.ico");
    }

    /* JADX INFO: compiled from: IconStore.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"id/sodium/spike/kotlin/FaviconFetcher$iconCandidates$Cand", "", "url", "", "score", "", "<init>", "(Ljava/lang/String;I)V", "getUrl", "()Ljava/lang/String;", "getScore", "()I", "component1", "component2", "copy", "(Ljava/lang/String;I)Lid/sodium/spike/kotlin/FaviconFetcher$iconCandidates$Cand;", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Cand {
        private final int score;
        private final String url;

        public static /* synthetic */ Cand copy$default(Cand cand, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = cand.url;
            }
            if ((i2 & 2) != 0) {
                i = cand.score;
            }
            return cand.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        public final Cand copy(String url, int score) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Cand(url, score);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cand)) {
                return false;
            }
            Cand cand = (Cand) other;
            return Intrinsics.areEqual(this.url, cand.url) && this.score == cand.score;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + Integer.hashCode(this.score);
        }

        public String toString() {
            return "Cand(url=" + this.url + ", score=" + this.score + ")";
        }

        public Cand(String url, int i) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.score = i;
        }




    }

    private final List<String> iconCandidates(String html, String base) {
        String value;
        String value2 = null; // RECOVERY-FIX: jadx menghilangkan inisialisasi null; javac menuntut definite assignment.
        Regex regex = new Regex("<link[^>]*>", RegexOption.IGNORE_CASE);
        Regex regex2 = new Regex("(rel|href|sizes)\\s*=\\s*\"([^\"]*)\"|(rel|href|sizes)\\s*=\\s*'([^']*)'", RegexOption.IGNORE_CASE);
        ArrayList arrayList = new ArrayList();
        Iterator it = Regex.findAll$default(regex, html, 0, 2, null).iterator();
        while (it.hasNext()) {
            String str = "";
            String lowerCase = "";
            String str2 = lowerCase;
            Iterator<MatchResult> itInner = Regex.findAll$default(regex2, ((MatchResult) it.next()).getValue(), 0, 2, null).iterator();
            // RECOVERY-FIX: for-each Java tidak berlaku atas Sequence Kotlin; ditulis sebagai while atas iterator.
            while (itInner.hasNext()) {
                MatchResult matchResult = itInner.next();
                MatchGroup matchGroup = matchResult.getGroups().get(1);
                if (matchGroup == null || (value = matchGroup.getValue()) == null) {
                    MatchGroup matchGroup2 = matchResult.getGroups().get(3);
                    value = matchGroup2 != null ? matchGroup2.getValue() : null;
                }
                if (value != null) {
                    String lowerCase2 = value.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null) {
                        MatchGroup matchGroup3 = matchResult.getGroups().get(2);
                        if (matchGroup3 == null || (value2 = matchGroup3.getValue()) == null) {
                            MatchGroup matchGroup4 = matchResult.getGroups().get(4);
                            if (matchGroup4 != null) {
                                value2 = matchGroup4.getValue();
                            }
                        }
                        int iHashCode = lowerCase2.hashCode();
                        if (iHashCode != 112793) {
                            if (iHashCode != 3211051) {
                                if (iHashCode == 109453458 && lowerCase2.equals("sizes")) {
                                    str2 = value2;
                                }
                            } else if (lowerCase2.equals("href")) {
                                str = value2;
                            }
                        } else if (lowerCase2.equals("rel")) {
                            lowerCase = value2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        }
                    }
                }
            }
            if (!StringsKt.isBlank(str)) {
                String str3 = lowerCase;
                if (StringsKt.contains$default((CharSequence) str3, (CharSequence) "icon", false, 2, (Object) null)) {
                    int i = StringsKt.contains$default((CharSequence) str3, (CharSequence) "apple-touch-icon", false, 2, (Object) null) ? 10000 : 0;
                    MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\d+)x(\\d+)"), str2, 0, 2, null);
                    if (matchResultFind$default != null) {
                        // FIX I7: hitung luas dengan long lalu clamp — w*h
                        // dalam int bisa overflow (mis. 100000x100000 =
                        // 10.000.000.000 > Integer.MAX_VALUE) sehingga skor
                        // jadi negatif dan favicon besar malah kalah dari
                        // yang kecil. Batas 2.147.000.000 + bonus maks
                        // 10.100 tetap di bawah Integer.MAX_VALUE. Angka
                        // yang terlalu besar untuk parseInt diabaikan
                        // (luas 0) supaya halaman jahat tidak bisa
                        // menjatuhkan perhitungan skor.
                        long area = 0L;
                        try {
                            area = ((long) Integer.parseInt(matchResultFind$default.getGroupValues().get(1))) * ((long) Integer.parseInt(matchResultFind$default.getGroupValues().get(2)));
                        } catch (NumberFormatException e) {
                            area = 0L;
                        }
                        i += (int) Math.min(area, 2147000000L);
                    }
                    String lowerCase3 = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (StringsKt.endsWith$default(lowerCase3, ".png", false, 2, (Object) null)) {
                        i += 100;
                    }
                    int i2 = i;
                    String str4;
                    try {
                        str4 = new URL(new URL(base), str).toString();
                    } catch (Throwable th) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        arrayList.add(new Cand(str4, i2));
                    }
                }
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: id.sodium.spike.kotlin.FaviconFetcher$iconCandidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) { // RECOVERY-FIX: Comparator mentah, T tak terdefinisi {
                return ComparisonsKt.compareValues(Integer.valueOf(((FaviconFetcher.Cand) t2).getScore()), Integer.valueOf(((FaviconFetcher.Cand) t).getScore()));
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Cand) it2.next()).getUrl());
        }
        return arrayList2;
    }

    private final HttpURLConnection open(String url) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(TIMEOUT_MS);
        httpURLConnection.setReadTimeout(TIMEOUT_MS);
        // FIX R1: redirect TIDAK lagi diikuti otomatis — downloadBytes()
        // mengikutinya manual dengan pemeriksaan host/skema (lihat di bawah).
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", ServiceCatalog.DESKTOP_UA);
        httpURLConnection.setRequestProperty("Accept", "*/*");
        return httpURLConnection;
    }

    // FIX R1: redirect favicon diikuti manual maks. 5 hop — hanya bila host
    // target sama dengan host saat ini (case-insensitive) ATAU skema target
    // https. Skema lain (ftp:, file:, javascript:, data:, dsb.) dan hop
    // ke-6 ditolak (return null). Koneksi perantara di-disconnect() sebelum
    // membuka berikutnya. Batasan lama (2 MB, timeout 8 dtk, tanpa cookie,
    // cleartext diblokir) tidak berubah.
    private static final int MAX_REDIRECTS = 5;

    private final byte[] downloadBytes(String url) {
        // RECOVERY-FIX: runCatching (kotlin.Result) ditulis ulang sebagai try/catch biasa
        // (null bila gagal). Decompile menampilkan `disconnect(); throw th;` di dalam loop
        // baca dengan variabel `th` yang tidak terdefinisi (artefak JADX); abort saat
        // ukuran melewati 2 MB direkonstruksi sebagai return null.
        String current = url;
        try {
            for (int hop = 0; hop <= MAX_REDIRECTS; hop++) {
                HttpURLConnection httpURLConnectionOpen = open(current);
                try {
                    int responseCode = httpURLConnectionOpen.getResponseCode();
                    if (200 <= responseCode && responseCode < 300) {
                        InputStream inputStream = httpURLConnectionOpen.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[16384];
                            int i = 0;
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 < 0) {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    CloseableKt.closeFinally(inputStream, null);
                                    httpURLConnectionOpen.disconnect();
                                    return byteArray;
                                }
                                i += i2;
                                if (i > 2097152) {
                                    CloseableKt.closeFinally(inputStream, null);
                                    httpURLConnectionOpen.disconnect();
                                    return null;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(inputStream, th);
                                throw th2;
                            }
                        }
                    }
                    if ((responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308) && hop < MAX_REDIRECTS) {
                        String location = httpURLConnectionOpen.getHeaderField("Location");
                        httpURLConnectionOpen.disconnect();
                        if (location == null || location.length() == 0) {
                            return null;
                        }
                        URL next;
                        String currentHost;
                        try {
                            next = new URL(new URL(current), location);
                            currentHost = new URL(current).getHost();
                        } catch (MalformedURLException e) {
                            return null;
                        }
                        String scheme = next.getProtocol();
                        if (!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme)) {
                            return null;
                        }
                        String nextHost = next.getHost();
                        if (nextHost == null || currentHost == null) {
                            return null;
                        }
                        if (!"https".equalsIgnoreCase(scheme) && !nextHost.equalsIgnoreCase(currentHost)) {
                            return null;
                        }
                        current = next.toString();
                        continue;
                    }
                    httpURLConnectionOpen.disconnect();
                    return null;
                } catch (Throwable th3) {
                    httpURLConnectionOpen.disconnect();
                    throw th3;
                }
            }
            return null;
        } catch (Throwable th4) {
            return null;
        }
    }

    private final String downloadText(String url) {
        byte[] bArrDownloadBytes = downloadBytes(url);
        if (bArrDownloadBytes == null) {
            return null;
        }
        try {
            return new String(bArrDownloadBytes, Charsets.UTF_8);
        } catch (Throwable th) {
            return null;
        }
    }

    private final Bitmap downloadBitmap(String url) {
        byte[] bArrDownloadBytes = downloadBytes(url);
        if (bArrDownloadBytes == null) {
            return null;
        }
        return decodeIconBytes(bArrDownloadBytes);
    }

    // FIX S10: batas dimensi decode ikon — PNG 2 MB yang sangat lebar bisa
    // mengembang menjadi ratusan MB bitmap sebelum dinormalisasi ke 256 px.
    private static final int MAX_DECODE_DIM_PX = 1024;

    /** Decode byte array dengan batas dimensi: baca dimensi dulu tanpa
     * alokasi (inJustDecodeBounds), lalu downsample agar sisi terpanjang
     * <= MAX_DECODE_DIM_PX sebelum decode penuh. */
    private static final Bitmap decodeBounded(byte[] bytes, int offset, int length) {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, offset, length, bounds);
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            return null;
        }
        int sampleSize = 1;
        while (Math.max(bounds.outWidth, bounds.outHeight) / sampleSize > MAX_DECODE_DIM_PX) {
            sampleSize *= 2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize;
        return BitmapFactory.decodeByteArray(bytes, offset, length, options);
    }

    private final Bitmap decodeIconBytes(byte[] bytes) {
        Bitmap bitmapDecodeByteArray;
        int i;
        Bitmap bitmapDecodeByteArray2 = decodeBounded(bytes, 0, bytes.length);
        if (bitmapDecodeByteArray2 != null) {
            return bitmapDecodeByteArray2;
        }
        Bitmap bitmap = null;
        if (bytes.length < 6) {
            return null;
        }
        if (bytes[0] == 0 && bytes[1] == 0 && bytes[2] == 1 && bytes[3] == 0) {
            int iDecodeIconBytes$le16 = decodeIconBytes$le16(bytes, 4);
            int i2 = -1;
            for (int i3 = 0; i3 < iDecodeIconBytes$le16; i3++) {
                int i4 = i3 << 4;
                int i5 = i4 + 6;
                if (i4 + 22 > bytes.length) {
                    break;
                }
                int i6 = bytes[i5] & UByte.MAX_VALUE;
                int i7 = bytes[i4 + 7] & UByte.MAX_VALUE;
                if (i6 == 0) {
                    i6 = 256;
                }
                if (i7 == 0) {
                    i7 = 256;
                }
                int iDecodeIconBytes$le32 = decodeIconBytes$le32(bytes, i4 + 14);
                int iDecodeIconBytes$le33 = decodeIconBytes$le32(bytes, i4 + 18);
                if (iDecodeIconBytes$le32 > 4 && iDecodeIconBytes$le33 >= 0 && iDecodeIconBytes$le33 + iDecodeIconBytes$le32 <= bytes.length && bytes[iDecodeIconBytes$le33] == -119 && bytes[iDecodeIconBytes$le33 + 1] == 80 && bytes[iDecodeIconBytes$le33 + 2] == 78 && bytes[iDecodeIconBytes$le33 + 3] == 71 && (bitmapDecodeByteArray = decodeBounded(bytes, iDecodeIconBytes$le33, iDecodeIconBytes$le32)) != null && (i = i6 * i7) > i2) {
                    bitmap = bitmapDecodeByteArray;
                    i2 = i;
                }
            }
        }
        return bitmap;
    }

    private static final int decodeIconBytes$le16(byte[] bArr, int i) {
        return (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8);
    }

    private static final int decodeIconBytes$le32(byte[] bArr, int i) {
        return decodeIconBytes$le16(bArr, i) | (decodeIconBytes$le16(bArr, i + 2) << 16);
    }
}
