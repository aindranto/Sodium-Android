// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.autofill.HintConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IconStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007J \u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011J\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000RN\u0010\u000e\u001aB\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00110\u0011 \u0010* \u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lid/sodium/spike/kotlin/ServiceIconStore;", "", "<init>", "()V", "MAX_PX", "", "DIR_NAME", "", "dir", "Ljava/io/File;", "context", "Landroid/content/Context;", "file", HintConstants.AUTOFILL_HINT_NAME, "cache", "", "kotlin.jvm.PlatformType", "Landroid/graphics/Bitmap;", "", "load", "persist", "bitmap", "serviceId", "delete", "", "normalize", "src", "decodeFromUri", "uri", "Landroid/net/Uri;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceIconStore {
    private static final String DIR_NAME = "service_icons";
    private static final int MAX_PX = 256;
    // FIX S10: batas dimensi decode (sama seperti FaviconFetcher) — file ikon
    // ditulis aplikasi sendiri, tapi bisa diganti/di-restore dari luar.
    private static final int MAX_DECODE_DIM_PX = 1024;
    public static final ServiceIconStore INSTANCE = new ServiceIconStore();
    private static final Map<String, Bitmap> cache = Collections.synchronizedMap(new HashMap());
    public static final int $stable = 8;

    private ServiceIconStore() {
    }

    private final File dir(Context context) {
        return new File(context.getFilesDir(), DIR_NAME);
    }

    /** FIX R3: nama file ikon yang aman — dipakai file()/load()/delete()
     * dan ServiceStore saat memuat iconImage dari prefs. Nama sah dari
     * persist() ("icon_" + id tersanitasi + "_" + timestamp + ".png")
     * selalu lolos aturan ini. */
    public static boolean isSafeIconName(String name) {
        if (name == null || name.length() == 0) {
            return false;
        }
        if (!name.startsWith("icon_")) {
            return false;
        }
        if (name.contains("/") || name.contains("\\") || name.contains("..") || name.indexOf(0) >= 0) {
            return false;
        }
        return true;
    }

    /** FIX R3: nama tidak aman (traversal) ditolak — mengembalikan null;
     * pemanggil WAJIB null-check. Sebelumnya new File(dir, name) tanpa
     * sanitasi, sehingga iconImage dari prefs yang diutak-atik (mis.
     * "../../databases/...") bisa menunjuk file di luar service_icons/. */
    public final File file(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!isSafeIconName(name)) {
            return null;
        }
        return new File(dir(context), name);
    }

    /** FIX S10: decode file dengan batas dimensi — baca dimensi dulu tanpa
     * alokasi (inJustDecodeBounds), downsample bila sisi terpanjang
     * > MAX_DECODE_DIM_PX, baru decode penuh. */
    private static final Bitmap decodeBoundedFile(File file) {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), bounds);
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            return null;
        }
        int sampleSize = 1;
        while (Math.max(bounds.outWidth, bounds.outHeight) / sampleSize > MAX_DECODE_DIM_PX) {
            sampleSize *= 2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = sampleSize;
        return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
    }

    public final Bitmap load(Context context, String name) {
        Object objM7654constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        // FIX R3: nama tidak aman → null (jatuh ke ikon huruf, perilaku lama).
        File file = file(context, name);
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            return null;
        }
        String str = name + ":" + file.lastModified();
        Bitmap bitmap = cache.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmap2;
        try {
            bitmap2 = decodeBoundedFile(file);
        } catch (Throwable th) {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            return null;
        }
        Map<String, Bitmap> cache2 = cache;
        Intrinsics.checkNotNullExpressionValue(cache2, "cache");
        cache2.put(str, bitmap2);
        return bitmap2;
    }

    public final String persist(Context context, Bitmap bitmap, String serviceId) {
        // RECOVERY-FIX: runCatching (kotlin.Result) ditulis ulang sebagai try/catch biasa.
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        try {
            File fileDir = dir(context);
            if (!fileDir.exists()) {
                fileDir.mkdirs();
            }
            String str = "icon_" + new Regex("[^a-zA-Z0-9_-]").replace(serviceId, "_") + "_" + System.currentTimeMillis() + ".png";
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileDir, str));
            try {
                normalize(bitmap).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            return null;
        }
    }

    /** FIX R3: mengembalikan boolean — true bila tidak ada file atau
     * berhasil dihapus, false bila penghapusan gagal padahal file ada, atau
     * bila nama tidak aman (file tidak dihapus; pemanggil mencatatnya). */
    public final boolean delete(Context context, final String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = name;
        if (str == null || StringsKt.isBlank(str)) {
            return true;
        }
        File target = file(context, name);
        if (target == null) {
            return false;
        }
        boolean deleted;
        try {
            if (!target.exists()) {
                deleted = true;
            } else {
                deleted = target.delete();
            }
        } catch (Throwable th) {
            deleted = false;
        }
        Map<String, Bitmap> cache2 = cache;
        Intrinsics.checkNotNullExpressionValue(cache2, "cache");
        synchronized (cache2) {
            CollectionsKt.removeAll(cache2.keySet(), new Function1() { // from class: id.sodium.spike.kotlin.ServiceIconStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ServiceIconStore.delete$lambda$6$lambda$5(name, (String) obj));
                }
            });
        }
        return deleted;
    }

    static final boolean delete$lambda$6$lambda$5(String str, String str2) {
        Intrinsics.checkNotNull(str2);
        return StringsKt.startsWith$default(str2, str + ":", false, 2, (Object) null);
    }

    public final Bitmap normalize(Bitmap src) {
        Intrinsics.checkNotNullParameter(src, "src");
        int iMin = Math.min(src.getWidth(), src.getHeight());
        if (iMin <= 0) {
            return src;
        }
        if (src.getWidth() != iMin || src.getHeight() != iMin) {
            src = Bitmap.createBitmap(src, (src.getWidth() - iMin) / 2, (src.getHeight() - iMin) / 2, iMin, iMin);
            Intrinsics.checkNotNull(src);
        }
        if (iMin <= 256) {
            return src;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src, 256, 256, true);
        Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }

    public final Bitmap decodeFromUri(Context context, Uri uri) {
        Object objM7654constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        // RECOVERY-FIX: runCatching (kotlin.Result) ditulis ulang sebagai try/catch biasa (null bila gagal).
        try {
            ContentResolver contentResolver = context.getContentResolver();
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    BitmapFactory.decodeStream(inputStream, null, options);
                    CloseableKt.closeFinally(inputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            if (options.outWidth > 0 && options.outHeight > 0) {
                while (true) {
                    int i2 = i << 1;
                    if (Math.max(options.outWidth, options.outHeight) / i2 < 512) {
                        break;
                    }
                    i = i2;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream2 != null) {
                    InputStream inputStream2 = inputStreamOpenInputStream2;
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream2, null, options2);
                        CloseableKt.closeFinally(inputStream2, null);
                        if (bitmapDecodeStream != null) {
                            return normalize(bitmapDecodeStream);
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream2, th3);
                            throw th4;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th5) {
            return null;
        }
    }
}
