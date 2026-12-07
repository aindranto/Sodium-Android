// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.webkit.Profile;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONException;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\nH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020)H\u0002J\u0018\u0010,\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)2\u0006\u0010-\u001a\u00020\u001cH\u0002J\u0010\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u0015H\u0002J\b\u00100\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lid/sodium/spike/kotlin/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "webContainer", "Landroid/widget/FrameLayout;", "poolState", "Landroidx/compose/runtime/MutableState;", "Lid/sodium/spike/kotlin/WebViewPoolManager;", "value", "pool", "getPool", "()Lid/sodium/spike/kotlin/WebViewPoolManager;", "setPool", "(Lid/sodium/spike/kotlin/WebViewPoolManager;)V", "aliveLimitState", "Landroidx/compose/runtime/MutableIntState;", "pinnedState", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "buttonSettingsState", "Lid/sodium/spike/kotlin/ButtonSettings;", "previousServiceState", "silenceUntilState", "Landroidx/compose/runtime/MutableLongState;", "coachSeenState", "", "migratedFromLegacy", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "createPool", "persistServices", "recordServiceOpened", "id", "togglePin", "addService", "def", "Lid/sodium/spike/kotlin/ServiceDef;", "applyEdit", "new", "deleteService", "wipeData", "wipeOriginData", "url", "rebuildPool", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;
    private boolean migratedFromLegacy;
    private SharedPreferences prefs;
    private FrameLayout webContainer;
    private final MutableState<WebViewPoolManager> poolState = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final MutableIntState aliveLimitState = SnapshotIntStateKt.mutableIntStateOf(3);
    private final SnapshotStateList<String> pinnedState = SnapshotStateKt.mutableStateListOf();
    private final MutableState<ButtonSettings> buttonSettingsState = SnapshotStateKt.mutableStateOf$default(new ButtonSettings(0, false, 0, false, false, null, null, WorkQueueKt.MASK, null), null, 2, null);
    private final MutableState<String> previousServiceState = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final MutableLongState silenceUntilState = SnapshotLongStateKt.mutableLongStateOf(0);
    private final MutableState<Boolean> coachSeenState = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private final WebViewPoolManager getPool() {
        WebViewPoolManager value = this.poolState.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    private final void setPool(WebViewPoolManager webViewPoolManager) {
        this.poolState.setValue(webViewPoolManager);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) { // RECOVERY-FIX: override ComponentActivity.onCreate tidak boleh menambah checked exception; badan metode tidak memakai JSON
        boolean z = false; // RECOVERY-FIX: assignment z ada di dalam if (!contains("last_service")); false = tidak ada migrasi.
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        boolean z2 = (getResources().getConfiguration().uiMode & 48) == 32;
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        insetsController.setAppearanceLightStatusBars(!z2);
        insetsController.setAppearanceLightNavigationBars(!z2);
        // FIX T1: debugging WebView hanya untuk build debug. Tanpa guard, sesi login
        // semua layanan bisa diintip dari komputer lewat chrome://inspect via USB.
        // BuildConfig tidak ada di proyek hasil decompile ini, jadi dipakai
        // ApplicationInfo.FLAG_DEBUGGABLE (setara: true hanya di build debug).
        if ((getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        // FIX S2: pref kini terenkripsi (EncryptedSharedPreferences via
        // SecurePrefs); migrasi isi plaintext lama dilakukan sekali di sini,
        // sebelum SharedPreferences dibaca di mana pun.
        SecurePrefs.migrateIfNeeded(this);
        SharedPreferences sharedPreferences = SecurePrefs.get(this);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.webContainer = new FrameLayout(this);
        MutableIntState mutableIntState = this.aliveLimitState;
        SharedPreferences sharedPreferences2 = this.prefs;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences2 = null;
        }
        mutableIntState.setIntValue(sharedPreferences2.getInt("alive_limit", 3));
        if (this.aliveLimitState.getIntValue() == 4) {
            this.aliveLimitState.setIntValue(5);
            SharedPreferences sharedPreferences3 = this.prefs;
            if (sharedPreferences3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences3 = null;
            }
            sharedPreferences3.edit().putInt("alive_limit", 5).apply();
        }
        SnapshotStateList<String> snapshotStateList = this.pinnedState;
        SharedPreferences sharedPreferences4 = this.prefs;
        if (sharedPreferences4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences4 = null;
        }
        Set<String> stringSet = sharedPreferences4.getStringSet("pinned", SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        snapshotStateList.addAll(stringSet);
        MutableState<ButtonSettings> mutableState = this.buttonSettingsState;
        ButtonSettingsStore buttonSettingsStore = ButtonSettingsStore.INSTANCE;
        SharedPreferences sharedPreferences5 = this.prefs;
        if (sharedPreferences5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences5 = null;
        }
        mutableState.setValue(buttonSettingsStore.load(sharedPreferences5));
        MutableState<String> mutableState2 = this.previousServiceState;
        SharedPreferences sharedPreferences6 = this.prefs;
        if (sharedPreferences6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences6 = null;
        }
        mutableState2.setValue(sharedPreferences6.getString("previous_service", null));
        MutableLongState mutableLongState = this.silenceUntilState;
        SharedPreferences sharedPreferences7 = this.prefs;
        if (sharedPreferences7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences7 = null;
        }
        mutableLongState.setLongValue(sharedPreferences7.getLong("silence_until", 0L));
        MutableState<Boolean> mutableState3 = this.coachSeenState;
        SharedPreferences sharedPreferences8 = this.prefs;
        if (sharedPreferences8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences8 = null;
        }
        mutableState3.setValue(Boolean.valueOf(sharedPreferences8.getBoolean("coach_logo_seen", false)));
        ServiceStore serviceStore = ServiceStore.INSTANCE;
        SharedPreferences sharedPreferences9 = this.prefs;
        if (sharedPreferences9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences9 = null;
        }
        // FIX K1: load() kini membedakan "belum ada data" (NO_DATA) dari
        // "data rusak" (CORRUPT) — keduanya dulu sama-sama null, sehingga
        // data rusak disangka instalasi baru lalu ditimpa default.
        ServiceStore.LoadResult loadResult = serviceStore.load(sharedPreferences9);
        String dataNotice = null;
        if (loadResult.status == ServiceStore.LoadResult.Status.NO_DATA) {
            SharedPreferences sharedPreferences10 = this.prefs;
            if (sharedPreferences10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences10 = null;
            }
            if (!sharedPreferences10.contains("last_service")) {
                SharedPreferences sharedPreferences11 = this.prefs;
                if (sharedPreferences11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences11 = null;
                }
                z = sharedPreferences11.contains("alive_limit") || !this.pinnedState.isEmpty();
            }
            List<ServiceDef> listLegacyDefaults = z ? ServiceStore.INSTANCE.legacyDefaults() : CollectionsKt.emptyList();
            ServiceCatalog.INSTANCE.replaceAll(listLegacyDefaults);
            ServiceStore serviceStore2 = ServiceStore.INSTANCE;
            SharedPreferences sharedPreferences12 = this.prefs;
            if (sharedPreferences12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences12 = null;
            }
            // RECOVERY-FIX: Kotlin asli tidak punya checked exception; onCreate sebagai override tidak boleh menambah throws.
            try {
                serviceStore2.save(sharedPreferences12, listLegacyDefaults);
            } catch (JSONException e) {
                // FIX S4: kegagalan simpan hasil migrasi dilaporkan lewat
                // dataNotice (dicatat di log pool + Toast setelah setPool),
                // bukan ditelan diam-diam. Layanan tetap aktif di memori.
                // Mekanisme backup K1 sudah ada dan dipakai save() — tidak
                // dibuat mekanisme backup kedua.
                dataNotice = "Gagal menyimpan layanan bawaan hasil migrasi — layanan tetap aktif di memori, tapi bisa hilang bila aplikasi ditutup sebelum berhasil tersimpan.";
            }
            this.migratedFromLegacy = z;
        } else if (loadResult.status == ServiceStore.LoadResult.Status.OK) {
            ServiceCatalog.INSTANCE.replaceAll(loadResult.services);
            if (loadResult.restoredFromBackup) {
                dataNotice = "Data layanan utama rusak — dipulihkan dari cadangan (" + loadResult.services.size() + " layanan).";
            } else {
                if (loadResult.skippedEntries > 0) {
                    dataNotice = loadResult.skippedEntries + " layanan rusak dilewati; " + loadResult.services.size() + " layanan yang masih valid tetap dipakai.";
                }
                // FIX S3: beri tahu bila ada ID ganda yang diberi ID baru
                // saat load, supaya perubahan ID tidak terjadi diam-diam
                // (pin/layanan-terakhir yang merujuk ID lama jatuh ke
                // layanan pertama yang aktif — perilaku aman yang sudah ada).
                if (loadResult.renamedEntries > 0) {
                    String renameNotice = loadResult.renamedEntries + " layanan punya ID ganda dan diberi ID baru agar tidak tertukar.";
                    dataNotice = dataNotice == null ? renameNotice : dataNotice + " " + renameNotice;
                }
            }
            // FIX R8: beri tahu bila Halaman Uji ikut dibuang saat load
            // (dari data utama maupun cadangan).
            if (loadResult.removedTestPages > 0) {
                String testNotice = loadResult.removedTestPages + " Halaman Uji dihapus dari daftar.";
                dataNotice = dataNotice == null ? testNotice : dataNotice + " " + testNotice;
            }
        } else {
            // FIX K1 (CORRUPT): jangan pernah menimpa prefs saat data rusak.
            // Byte lama dibiarkan apa adanya agar masih bisa dipulihkan;
            // katalog dikosongkan HANYA di memori (tampil layar kosong).
            ServiceCatalog.INSTANCE.replaceAll(CollectionsKt.emptyList());
            dataNotice = "Data layanan rusak dan tidak ada cadangan yang valid — daftar dikosongkan sementara, data tersimpan tidak dihapus.";
        }
        setPool(createPool());
        // FIX S5: pulihkan URL terakhir tiap layanan dari sesi tersimpan
        // (ditulis di onPause/onSaveInstanceState). Runtime tanpa URL
        // tersimpan tetap memakai URL awal layanan (def) saat show().
        Map<String, String> resumeUrls = SessionState.loadSessionUrls(this);
        for (Map.Entry<String, ServiceRuntime> entry : getPool().getRuntimes().entrySet()) {
            String resumeUrl = resumeUrls.get(entry.getKey());
            if (resumeUrl != null) {
                entry.getValue().setCurrentUrl(resumeUrl);
            }
        }
        if (dataNotice != null) {
            getPool().log("layanan", dataNotice);
            showDataNotice(dataNotice);
        }
        if (this.migratedFromLegacy) {
            getPool().log("migrasi", "Layanan bawaan 0.2.0 dikonversi menjadi data pengguna (id sama persis, sesi di storage WebView yang sama — login dipertahankan).");
        }
        // FIX T2: isolasi sesi aktif — tiap layanan memakai profil WebView
        // sendiri. Sesi dari versi lama ada di profil default dan tidak
        // pindah — pengguna harus login ulang sekali ke tiap layanan
        // setelah update ini. Dicatat di log Diagnostik supaya jelas.
        if (ServiceProfilePolicy.isMultiProfileSupported()) {
            getPool().log("profil", "Isolasi sesi aktif: tiap layanan memakai profil sendiri — sesi versi lama ada di profil default, login ulang diperlukan sekali per layanan.");
        } else {
            getPool().log("profil", "Isolasi sesi TIDAK aktif: perangkat ini tidak mendukung MULTI_PROFILE — semua layanan berbagi profil default.");
        }
        ComponentActivityKt.setContent$default(this, null, (Function2) ComposableLambdaKt.composableLambdaInstance(1953408983, true, new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainActivity.onCreate$lambda$22(MainActivity.this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$22(final MainActivity mainActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C511@24332L21,512@24443L2176,512@24407L2212:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1953408983, i, -1, "id.sodium.spike.kotlin.MainActivity.onCreate.<anonymous> (MainActivity.kt:511)");
            }
            MaterialThemeKt.MaterialTheme(DarkThemeKt.isSystemInDarkTheme(composer, 0) ? MainActivityKt.SodiumDarkScheme : MainActivityKt.SodiumLightScheme, null, null, (Function2) ComposableLambdaKt.rememberComposableLambda(-59065941, true, new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$22$lambda$21(mainActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21(final MainActivity mainActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C513@24504L2101,513@24461L2144:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-59065941, i, -1, "id.sodium.spike.kotlin.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:513)");
            }
            SurfaceKt.SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), null, 0L, 0L, 0.0f, 0.0f, null, (Function2) ComposableLambdaKt.rememberComposableLambda(-1768881552, true, new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$22$lambda$21$lambda$20(mainActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0181  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x022f  */
    static final Unit onCreate$lambda$22$lambda$21$lambda$20(final MainActivity mainActivity, Composer composer, int i) {
        FrameLayout frameLayout;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        boolean zChangedInstance3;
        Object objRememberedValue3;
        boolean zChangedInstance4;
        Object objRememberedValue4;
        ComposerKt.sourceInformation(composer, "C518@24744L239,524@25069L23,526@25211L153,531@25462L168,537@25825L33,539@25975L181,543@26197L26,544@26265L25,545@26334L41,546@26421L143,514@24526L2061:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1768881552, i, -1, "id.sodium.spike.kotlin.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:514)");
            }
            WebViewPoolManager value = mainActivity.poolState.getValue();
            Intrinsics.checkNotNull(value);
            WebViewPoolManager webViewPoolManager = value;
            FrameLayout frameLayout2 = mainActivity.webContainer;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webContainer");
                frameLayout2 = null;
            }
            int intValue = mainActivity.aliveLimitState.getIntValue();
            ComposerKt.sourceInformationMarkerStart(composer, 911885663, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance5 = composer.changedInstance(mainActivity);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$1$lambda$0(mainActivity, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function1 function1 = (Function1) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SnapshotStateList<String> snapshotStateList = mainActivity.pinnedState;
            ComposerKt.sourceInformationMarkerStart(composer, 911895847, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(mainActivity);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$3$lambda$2(mainActivity, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            Function1 function2 = (Function1) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSettings value2 = mainActivity.buttonSettingsState.getValue();
            ComposerKt.sourceInformationMarkerStart(composer, 911900521, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance7 = composer.changedInstance(mainActivity);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$5$lambda$4(mainActivity, (ButtonSettings) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            Function1 function3 = (Function1) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean zBooleanValue = mainActivity.coachSeenState.getValue().booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, 911908568, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance8 = composer.changedInstance(mainActivity);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$7$lambda$6(mainActivity);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            Function0 function0 = (Function0) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SharedPreferences sharedPreferences = mainActivity.prefs;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("last_service", null);
            String value3 = mainActivity.previousServiceState.getValue();
            ComposerKt.sourceInformationMarkerStart(composer, 911920049, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance9 = composer.changedInstance(mainActivity);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChangedInstance9 || objRememberedValue9 == Composer.Companion.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$9$lambda$8(mainActivity, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            Function1 function4 = (Function1) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            long longValue = mainActivity.silenceUntilState.getLongValue();
            ComposerKt.sourceInformationMarkerStart(composer, 911924997, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance10 = composer.changedInstance(mainActivity);
            Object objRememberedValue10 = composer.rememberedValue();
            if (zChangedInstance10) {
                frameLayout = frameLayout2;
            } else {
                frameLayout = frameLayout2;
                if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                }
                Function1 function5 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 911931946, "CC(remember):MainActivity.kt#9igjgp");
                zChangedInstance = composer.changedInstance(mainActivity);
                objRememberedValue = composer.rememberedValue();
                if (!zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(mainActivity, (ServiceDef) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function6 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 911934121, "CC(remember):MainActivity.kt#9igjgp");
                zChangedInstance2 = composer.changedInstance(mainActivity);
                objRememberedValue2 = composer.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(mainActivity, (ServiceDef) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function7 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 911936345, "CC(remember):MainActivity.kt#9igjgp");
                zChangedInstance3 = composer.changedInstance(mainActivity);
                objRememberedValue3 = composer.rememberedValue();
                if (!zChangedInstance3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(mainActivity, (ServiceDef) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function2 function8 = (Function2) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 911939231, "CC(remember):MainActivity.kt#9igjgp");
                zChangedInstance4 = composer.changedInstance(mainActivity);
                objRememberedValue4 = composer.rememberedValue();
                if (!zChangedInstance4 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(mainActivity, (List) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MainActivityKt.SpikeApp(webViewPoolManager, frameLayout, intValue, function1, snapshotStateList, function2, value2, function3, zBooleanValue, function0, string, value3, function4, longValue, function5, function6, function7, function8, (Function1) objRememberedValue4, composer, WebViewPoolManager.$stable, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue10 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$11$lambda$10(mainActivity, ((Long) obj).longValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue10);
            Function1 function9 = (Function1) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 911931946, "CC(remember):MainActivity.kt#9igjgp");
            zChangedInstance = composer.changedInstance(mainActivity);
            objRememberedValue = composer.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(mainActivity, (ServiceDef) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(mainActivity, (ServiceDef) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function10 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 911934121, "CC(remember):MainActivity.kt#9igjgp");
            zChangedInstance2 = composer.changedInstance(mainActivity);
            objRememberedValue2 = composer.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue2 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(mainActivity, (ServiceDef) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(mainActivity, (ServiceDef) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function11 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 911936345, "CC(remember):MainActivity.kt#9igjgp");
            zChangedInstance3 = composer.changedInstance(mainActivity);
            objRememberedValue3 = composer.rememberedValue();
            if (!zChangedInstance3) {
                objRememberedValue3 = new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(mainActivity, (ServiceDef) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function2() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(mainActivity, (ServiceDef) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function2 function12 = (Function2) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 911939231, "CC(remember):MainActivity.kt#9igjgp");
            zChangedInstance4 = composer.changedInstance(mainActivity);
            objRememberedValue4 = composer.rememberedValue();
            if (!zChangedInstance4) {
                objRememberedValue4 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(mainActivity, (List) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(mainActivity, (List) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MainActivityKt.SpikeApp(webViewPoolManager, frameLayout, intValue, function1, snapshotStateList, function2, value2, function3, zBooleanValue, function0, string, value3, function4, longValue, function9, function10, function11, function12, (Function1) objRememberedValue4, composer, WebViewPoolManager.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$1$lambda$0(MainActivity mainActivity, int i) {
        mainActivity.aliveLimitState.setIntValue(i);
        SharedPreferences sharedPreferences = mainActivity.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("alive_limit", i).apply();
        mainActivity.getPool().log("setelan", "batas hidup diubah ke " + i);
        // FIX R6: evict kelebihan WebView segera — tanpa ini batas baru
        // baru terasa saat layanan lain dibuka.
        mainActivity.getPool().enforceAliveLimit();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$3$lambda$2(MainActivity mainActivity, String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        mainActivity.togglePin(id2);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$5$lambda$4(MainActivity mainActivity, ButtonSettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        mainActivity.buttonSettingsState.setValue(s);
        ButtonSettingsStore buttonSettingsStore = ButtonSettingsStore.INSTANCE;
        SharedPreferences sharedPreferences = mainActivity.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        // FIX S11: konfirmasi simpan pengaturan (hanya bila commit berhasil).
        // Catatan: handler ini terpanggil di setiap perubahan toggle/slider di
        // layar Pengaturan, jadi Toast muncul tiap kali satu opsi diubah —
        // berisik, tapi sesuai permintaan audit; biarkan Agung menilai di HP.
        if (buttonSettingsStore.saveSync(sharedPreferences, s)) {
            mainActivity.showDataNotice("Pengaturan tombol disimpan");
        } else {
            mainActivity.reportPersistFailure("Pengaturan tombol GAGAL tersimpan — perubahan hanya berlaku sampai aplikasi ditutup.");
        }
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$7$lambda$6(MainActivity mainActivity) {
        mainActivity.coachSeenState.setValue(true);
        SharedPreferences sharedPreferences = mainActivity.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putBoolean("coach_logo_seen", true).apply();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$9$lambda$8(MainActivity mainActivity, String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        mainActivity.recordServiceOpened(id2);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$11$lambda$10(MainActivity mainActivity, long j) {
        mainActivity.silenceUntilState.setLongValue(j);
        SharedPreferences sharedPreferences = mainActivity.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putLong("silence_until", j).apply();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$13$lambda$12(MainActivity mainActivity, ServiceDef def) {
        Intrinsics.checkNotNullParameter(def, "def");
        mainActivity.addService(def);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(MainActivity mainActivity, ServiceDef def) {
        Intrinsics.checkNotNullParameter(def, "def");
        mainActivity.applyEdit(def);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$17$lambda$16(MainActivity mainActivity, ServiceDef def, boolean z) {
        Intrinsics.checkNotNullParameter(def, "def");
        mainActivity.deleteService(def, z);
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(MainActivity mainActivity, List order) {
        Intrinsics.checkNotNullParameter(order, "order");
        ServiceCatalog.INSTANCE.replaceAll(order);
        mainActivity.persistServices();
        return Unit.INSTANCE;
    }

    // FIX S5: proses bisa dibunuh OS kapan saja saat aplikasi di latar
    // belakang — simpan state sesi minimal (URL terakhir tiap layanan)
    // di onPause (selalu dipanggil sebelum aplikasi ke latar) dan di
    // onSaveInstanceState (cadangan untuk jalur recreate sistem).
    // Layanan aktif sudah tersimpan lewat last_service
    // (recordServiceOpened); layar tersimpan lewat efek di SpikeApp.
    // State WebView penuh (scroll/riwayat/form) sengaja tidak disimpan.
    @Override
    protected void onPause() {
        saveSessionState();
        // FIX S7: jeda semua WebView saat aplikasi ke latar — tanpa ini
        // audio/video dan timer halaman terus berjalan di latar belakang.
        WebViewPoolManager pool = this.poolState.getValue();
        if (pool != null) {
            pool.pauseAll();
        }
        super.onPause();
    }

    // FIX S7: lanjutkan lagi WebView saat aplikasi kembali ke depan, dan
    // destroy semuanya saat Activity benar-benar selesai (manifest memakai
    // configChanges sehingga rotasi tidak me-recreate Activity; onDestroy
    // berarti aplikasi ditutup, bukan rotasi).
    @Override
    protected void onResume() {
        super.onResume();
        WebViewPoolManager pool = this.poolState.getValue();
        if (pool != null) {
            pool.resumeAll();
        }
    }

    @Override
    protected void onDestroy() {
        WebViewPoolManager pool = this.poolState.getValue();
        if (pool != null) {
            pool.destroyAll();
        }
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        saveSessionState();
        super.onSaveInstanceState(outState);
    }

    private final void saveSessionState() {
        WebViewPoolManager pool = this.poolState.getValue();
        if (pool == null) {
            return;
        }
        Map<String, String> urls = new LinkedHashMap<>();
        for (Map.Entry<String, ServiceRuntime> entry : pool.getRuntimes().entrySet()) {
            String currentUrl = entry.getValue().getCurrentUrl();
            if (currentUrl != null) {
                urls.put(entry.getKey(), currentUrl);
            }
        }
        SessionState.saveSessionUrls(this, urls);
    }

    private final WebViewPoolManager createPool() {
        return new WebViewPoolManager(this, new Function0() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(MainActivity.this.aliveLimitState.getIntValue());
            }
        }, new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MainActivity.createPool$lambda$24(MainActivity.this, (String) obj));
            }
        });
    }

    static final boolean createPool$lambda$24(MainActivity mainActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mainActivity.pinnedState.contains(it);
    }

    // RECOVERY-FIX: Kotlin asli tidak punya checked exception; JSONException dari ServiceStore.save dibungkus di sini supaya pemanggil (lambda Compose yang tidak boleh throws) bisa kompilasi.
    // FIX S4: kegagalan simpan tidak lagi ditelan diam-diam — dilaporkan
    // lewat reportPersistFailure (log Diagnostik + Toast, kanal yang sama
    // seperti fix K1). Layanan tetap aktif di memori, tapi pengguna tahu
    // perubahannya belum tersimpan di disk.
    private final void persistServices() {
        ServiceStore serviceStore = ServiceStore.INSTANCE;
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        try {
            serviceStore.save(sharedPreferences, ServiceCatalog.INSTANCE.getServices().toList());
        } catch (JSONException e) {
            reportPersistFailure("Gagal menyimpan daftar layanan — perubahan hanya tersimpan di memori dan bisa hilang bila aplikasi ditutup.");
        }
    }

    // FIX S4: laporkan kegagalan simpan lewat kanal yang tersedia. Toast
    // selalu tampil; log pool hanya bila pool sudah dibuat (getPool()
    // melempar bila poolState masih null, jadi dicek dulu). Logcat sebagai
    // jejak terakhir bila penulisan log pool gagal.
    private final void reportPersistFailure(String message) {
        try {
            if (this.poolState.getValue() != null) {
                getPool().log("layanan", message);
            }
        } catch (Throwable unused) {
            android.util.Log.e("Sodium", message);
        }
        showDataNotice(message);
    }

    // FIX S4: simpan sinkron (commit) untuk operasi kritis — setelah hapus
    // layanan. commit() mengembalikan false bila tulis gagal, sehingga
    // kegagalan bisa dideteksi (apply() tidak memberi tahu). Mengembalikan
    // true bila daftar berhasil tersimpan di disk; false bila serialisasi
    // gagal atau commit gagal — pelaporan dilakukan pemanggil supaya pesan
    // tidak tampil dua kali.
    private final boolean persistServicesSync() {
        ServiceStore serviceStore = ServiceStore.INSTANCE;
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        try {
            return serviceStore.saveSync(sharedPreferences, ServiceCatalog.INSTANCE.getServices().toList());
        } catch (JSONException e) {
            return false;
        }
    }

    // FIX K1: pesan yang terlihat pengguna saat data layanan bermasalah.
    // Toast dipilih supaya tidak menyentuh MainActivityKt (13.866 baris
    // hasil decompile) — banner Compose di sana di luar scope minimal fix
    // K1. Pesan muncul lagi di tiap start selama data masih rusak, dan
    // rincian lengkap tercatat di log pool (terlihat di layar Diagnostik).
    private final void showDataNotice(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private final void recordServiceOpened(String id2) {
        SharedPreferences sharedPreferences = this.prefs;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString("last_service", null);
        if (Intrinsics.areEqual(string, id2)) {
            return;
        }
        SharedPreferences sharedPreferences3 = this.prefs;
        if (sharedPreferences3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            sharedPreferences2 = sharedPreferences3;
        }
        SharedPreferences.Editor editorPutString = sharedPreferences2.edit().putString("last_service", id2);
        if (string != null) {
            editorPutString.putString("previous_service", string);
            this.previousServiceState.setValue(string);
        }
        editorPutString.apply();
    }

    private final void togglePin(String id2) {
        boolean zContains = this.pinnedState.contains(id2);
        SnapshotStateList<String> snapshotStateList = this.pinnedState;
        if (zContains) {
            snapshotStateList.remove(id2);
        } else {
            snapshotStateList.add(id2);
        }
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putStringSet("pinned", CollectionsKt.toSet(this.pinnedState)).apply();
        getPool().log("setelan", "pin diubah: " + id2 + " → " + this.pinnedState.contains(id2));
    }

    private final void addService(ServiceDef def) {
        // FIX S3: tegakkan keunikan ID di sini — satu-satunya jalur tambah
        // layanan, jadi tidak bisa dilewati. uniqueId() di layar tambah
        // dihitung dari snapshot list saat komposisi, sehingga ketukan
        // ganda bisa menghasilkan ID sama; pemeriksaan ulang terhadap
        // list yang sedang dimutasi — di thread utama, tanpa jeda antara
        // cek dan tambah — menutup celah itu. Runtime juga didaftarkan
        // dengan ID final (yang mungkin baru), bukan ID asal.
        ServiceDef toAdd = def;
        if (ServiceCatalog.INSTANCE.byId(def.getId()) != null) {
            Set<String> existingIds = new LinkedHashSet<>();
            for (ServiceDef s : ServiceCatalog.INSTANCE.getServices()) {
                existingIds.add(s.getId());
            }
            String newId = ServiceTemplates.INSTANCE.uniqueId(def.getId(), existingIds);
            toAdd = def.copy(newId, def.getName(), def.getShortName(), def.getAccountLabel(), def.getUrl(), def.getDesktopUa(), def.getMonogram(), def.getTileColor(), def.getIconMode(), def.getIconText(), def.getIconImage(), def.getIconColor(), def.getIconHue(), def.getEnabled());
            getPool().log("layanan", "ID bentrok saat tambah layanan (" + def.getId() + ") — dipakai ID baru: " + newId);
        }
        ServiceCatalog.INSTANCE.getServices().add(toAdd);
        // FIX S11: konfirmasi sukses hanya bila daftar benar-benar tersimpan.
        if (persistServicesSync()) {
            showDataNotice("Layanan " + toAdd.getName() + " ditambah");
        } else {
            reportPersistFailure("Layanan " + toAdd.getName() + " ditambah di memori, tapi daftar baru GAGAL tersimpan di disk — layanan bisa hilang saat aplikasi dibuka ulang.");
        }
        getPool().getRuntimes().put(toAdd.getId(), new ServiceRuntime(toAdd));
        getPool().log("layanan", "Layanan ditambah: " + toAdd.getName() + " (" + toAdd.getUrl() + ")");
    }

    private final void applyEdit(ServiceDef serviceDef) {
        Iterator<ServiceDef> it = ServiceCatalog.INSTANCE.getServices().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), serviceDef.getId())) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            // FIX S11: ID tidak ditemukan — jangan diam; beri tahu pengguna.
            showDataNotice("Layanan tidak ditemukan, perubahan dibatalkan.");
            return;
        }
        ServiceDef serviceDef2 = ServiceCatalog.INSTANCE.getServices().get(i);
        ServiceCatalog.INSTANCE.getServices().set(i, serviceDef);
        // FIX S11: konfirmasi sukses hanya bila daftar benar-benar tersimpan.
        if (persistServicesSync()) {
            showDataNotice("Layanan " + serviceDef.getName() + " diubah");
        } else {
            reportPersistFailure("Layanan " + serviceDef.getName() + " diubah di memori, tapi daftar baru GAGAL tersimpan di disk — perubahan bisa hilang saat aplikasi dibuka ulang.");
        }
        // FIX R5: layanan yang dinonaktifkan tidak boleh tetap hidup di pool
        // — evict WebView-nya supaya berhenti berjalan dan membebaskan
        // memori. Bila layanan itu sedang tampil, penanda last_service juga
        // dibersihkan (clearStaleServiceMarkers menggantinya dengan layanan
        // aktif pertama) supaya start berikutnya tidak mencoba membukanya
        // lagi; di sesi ini pengguna memilih layanan lain dari drawer.
        if (serviceDef2.getEnabled() && !serviceDef.getEnabled()) {
            boolean wasCurrent = Intrinsics.areEqual(getPool().getCurrentServiceId(), serviceDef.getId());
            getPool().evictService(serviceDef.getId(), "layanan dinonaktifkan");
            if (wasCurrent) {
                clearStaleServiceMarkers(serviceDef.getId());
            }
        }
        if (!Intrinsics.areEqual(serviceDef2.getUrl(), serviceDef.getUrl()) || serviceDef2.getDesktopUa() != serviceDef.getDesktopUa()) {
            rebuildPool();
            getPool().log("layanan", "Layanan diubah (alamat/UA): " + serviceDef.getName() + " → " + serviceDef.getUrl() + "; pool dibangun ulang, sesi di storage tetap");
            return;
        }
        getPool().log("layanan", "Layanan diubah (tampilan): " + serviceDef.getName());
    }

    // FIX R4: bersihkan penanda last_service/previous_service yang menunjuk
    // layanan yang baru dihapus — kalau tidak, start berikutnya mencoba
    // membuka layanan yang sudah tidak ada. Bila last_service yang basi,
    // ganti dengan layanan aktif pertama yang tersisa (atau hapus key bila
    // tidak ada), dan previous_service selalu dibersihkan; bila hanya
    // previous_service yang basi, hapus key itu saja.
    private final void clearStaleServiceMarkers(String deletedId) {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String lastService = sharedPreferences.getString("last_service", null);
        String previousService = sharedPreferences.getString("previous_service", null);
        boolean lastStale = Intrinsics.areEqual(lastService, deletedId);
        boolean previousStale = Intrinsics.areEqual(previousService, deletedId);
        if (!lastStale && !previousStale) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (lastStale) {
            String fallbackId = null;
            for (ServiceDef serviceDef : ServiceCatalog.INSTANCE.getServices()) {
                if (serviceDef.getEnabled()) {
                    fallbackId = serviceDef.getId();
                    break;
                }
            }
            if (fallbackId == null) {
                editor.remove("last_service");
            } else {
                editor.putString("last_service", fallbackId);
            }
            editor.remove("previous_service");
            this.previousServiceState.setValue(null);
        } else if (previousStale) {
            editor.remove("previous_service");
            this.previousServiceState.setValue(null);
        }
        editor.apply();
    }

    private final void deleteService(final ServiceDef def, boolean wipeData) {
        WebViewPoolManager pool = getPool();
        FrameLayout frameLayout = this.webContainer;
        SharedPreferences sharedPreferences = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webContainer");
            frameLayout = null;
        }
        pool.detachCurrent(frameLayout);
        // FIX R4: hapus runtime dari pool (bukan destroy manual) — karena
        // runtime sudah tidak ada di pool, rebuildPool() di bawah tidak akan
        // menemukannya lagi, jadi tidak ada destroy ganda.
        pool.removeService(def.getId());
        WipeResult wipeResult = null;
        // FIX T2: hapus profil layanan bila ada — sesi terisolasi ikut
        // terhapus bersama profilnya. Dilakukan SETELAH wipe (wipe butuh
        // profilnya) dan HANYA bila wipe diminta: tanpa wipe, sesi memang
        // sengaja dipertahankan (I1). Bila profil gagal dihapus, datanya
        // sudah dibersihkan wipe di atas.
        if (wipeData) {
            wipeResult = wipeOriginData(def);
            if (ServiceProfilePolicy.deleteProfileFor(def.getId())) {
                getPool().log("profil", "Profil " + def.getName() + " dihapus bersama layanannya.");
            } else if (ServiceProfilePolicy.isMultiProfileSupported()) {
                getPool().log("profil", "Profil " + def.getName() + " tidak bisa dihapus (tidak ada / gagal) — datanya sudah dibersihkan wipe di atas.");
            }
        }
        // FIX R3: periksa hasil hapus ikon — nama tidak aman atau hapus gagal dicatat di log.
        if (!ServiceIconStore.INSTANCE.delete(this, def.getIconImage())) {
            getPool().log("layanan", "Ikon layanan " + def.getName() + " tidak bisa dihapus (nama file tidak aman atau penghapusan gagal)");
        }
        CollectionsKt.removeAll((List) ServiceCatalog.INSTANCE.getServices(), new Function1() { // from class: id.sodium.spike.kotlin.MainActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MainActivity.deleteService$lambda$26(def, (ServiceDef) obj));
            }
        });
        if (this.pinnedState.remove(def.getId())) {
            SharedPreferences sharedPreferences2 = this.prefs;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            sharedPreferences.edit().putStringSet("pinned", CollectionsKt.toSet(this.pinnedState)).apply();
        }
        // FIX R4: bersihkan penanda last_service/previous_service yang
        // menunjuk layanan yang baru dihapus (katalog sudah bersih di atas).
        clearStaleServiceMarkers(def.getId());
        // FIX S4: hapus memakai simpan sinkron (commit) — bila tulis gagal,
        // pengguna diberi tahu; kalau tidak, layanan yang sudah dihapus di
        // memori bisa muncul lagi saat aplikasi dibuka ulang tanpa jejak.
        // FIX S11: Toast sukses hanya bila persist OK dan wipe (bila diminta)
        // tuntas; bila persist gagal, reportPersistFailure sudah Toast.
        boolean persistOk = persistServicesSync();
        if (!persistOk) {
            reportPersistFailure("Layanan dihapus di memori, tapi daftar baru GAGAL tersimpan di disk — layanan bisa muncul lagi saat aplikasi dibuka ulang.");
        }
        rebuildPool();
        if (!wipeData) {
            getPool().log("layanan", "Layanan dihapus: " + def.getName() + " (data login dipertahankan)");
            if (persistOk) {
                showDataNotice("Layanan " + def.getName() + " dihapus");
            }
        } else if (wipeResult != null && wipeResult.complete) {
            getPool().log("layanan", "Layanan dihapus: " + def.getName() + " + data login asal situsnya dihapus (" + wipeResult.detail + ")");
            if (persistOk) {
                showDataNotice("Layanan " + def.getName() + " dihapus, data login ikut terhapus");
            }
        } else {
            // FIX S8: log tidak lagi mengklaim sukses bila wipe tidak tuntas.
            String detail = wipeResult == null ? "wipe tidak berjalan" : wipeResult.detail;
            getPool().log("layanan", "Layanan dihapus: " + def.getName() + " + data login TIDAK sepenuhnya terhapus: " + detail);
            showDataNotice("Data login " + def.getName() + " tidak sepenuhnya terhapus: " + detail);
        }
    }

    static final boolean deleteService$lambda$26(ServiceDef serviceDef, ServiceDef it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), serviceDef.getId());
    }

    // FIX S8: hasil wipe dilaporkan jujur. Sebelumnya seluruh blok dibungkus
    // catch (Throwable) {} kosong dan log selalu mengklaim data terhapus, padahal:
    //   - cookie hanya di-expire dengan Path=/ (cookie Path=/app dsb. lolos),
    //   - WebStorage.deleteOrigin hanya menghapus storage origin layanan
    //     (bukan origin autentikasi seperti accounts.google.com),
    //   - cache dan service worker tidak disentuh sama sekali,
    //   - host == null (URL tidak valid) dilewati diam-diam sebagai "sukses".
    // Sekarang wipe mengembalikan WipeResult: complete=false + rincian bila ada
    // langkah yang gagal, dan host == null dilaporkan sebagai "tidak ada origin
    // yang bisa dihapus" — BUKAN sukses. Checkbox wipe default ON
    // (MainActivityKt.java:10017) TIDAK diubah.
    //
    // Batasan yang disadari (dicatat jujur di log, bukan diklaim beres):
    //   - Service worker tidak bisa dihapus per-origin lewat API publik
    //     Android; registrasinya mungkin tetap ada.
    //   - IndexedDB tidak dihapus oleh WebStorage.deleteOrigin; tidak ada API
    //     publik per-origin untuk itu. Cookie + Web Storage + cache yang
    //     dibersihkan di sini adalah yang bisa dilakukan lewat API publik.
    //   - clearCache(true) bersifat global (seluruh cache aplikasi), bukan
    //     per-origin — layanan lain hanya kehilangan cache resource (bukan
    //     login), dan itu dicatat di log.
    private static final class WipeResult {
        final boolean complete;
        final String detail;

        private WipeResult(boolean complete, String detail) {
            this.complete = complete;
            this.detail = detail;
        }

        static WipeResult ok(String detail) {
            return new WipeResult(true, detail);
        }

        static WipeResult incomplete(String detail) {
            return new WipeResult(false, detail);
        }
    }

    private final WipeResult wipeOriginData(ServiceDef def) {
        String host = ServiceOriginPolicy.hostOf(def.getUrl());
        if (host == null) {
            // URL tidak valid: tidak ada origin yang bisa dihapus. Ini BUKAN
            // "sukses menghapus" — laporkan sebagai tidak tuntas.
            return WipeResult.incomplete("URL layanan tidak valid — tidak ada origin yang bisa dihapus");
        }
        String[] origins = ServiceOriginPolicy.wipeOriginsFor(def);
        StringBuilder problems = new StringBuilder();
        StringBuilder done = new StringBuilder();
        // FIX T2: wipe menargetkan profil layanan itu sendiri, bukan profil
        // default. CookieManager/WebStorage global adalah milik profil
        // default — setelah isolasi, sesi layanan hidup di profilnya
        // sendiri, jadi wipe global tidak akan menyentuh apa pun.
        Profile serviceProfile = ServiceProfilePolicy.getProfileFor(def.getId());
        if (serviceProfile != null) {
            wipeOriginsInManagers(serviceProfile.getCookieManager(), serviceProfile.getWebStorage(), def, origins, problems, done, "profil " + ServiceProfilePolicy.profileNameFor(def.getId()));
        } else if (ServiceProfilePolicy.isMultiProfileSupported()) {
            done.append("profil layanan belum pernah dibuat — tidak ada cookie/storage profil untuk dihapus; ");
        }
        // Sesi lama (sebelum isolasi) hidup di profil default — bersihkan
        // origin layanan itu juga di sana. Bila MULTI_PROFILE tidak
        // didukung, inilah jalur UTAMA (sesi memang di profil default).
        wipeOriginsInManagers(CookieManager.getInstance(), WebStorage.getInstance(), def, origins, problems, done, ServiceProfilePolicy.isMultiProfileSupported() ? "profil default (sesi lama)" : "profil default");
        try {
            if (clearAppCacheForProfile(def.getId())) {
                done.append("cache dibersihkan; ");
            } else {
                problems.append("cache tidak bisa dibersihkan (tidak ada WebView); ");
            }
        } catch (Throwable t) {
            problems.append("cache gagal (").append(t.getClass().getSimpleName()).append("); ");
        }
        done.append("service worker tidak dapat dihapus per-origin lewat API publik");
        if (problems.length() == 0) {
            return WipeResult.ok(done.toString());
        }
        return WipeResult.incomplete(problems.toString() + " | yang berhasil: " + done.toString());
    }

    // FIX T2: satu putaran wipe untuk sepasang CookieManager/WebStorage —
    // dipakai dua kali oleh wipeOriginData: sekali untuk profil layanan,
    // sekali untuk profil default (sesi lama). Dipindah dari badan
    // wipeOriginData tanpa mengubah perilaku per-origin (deleteOrigin +
    // expire cookie per path + flush).
    private static void wipeOriginsInManagers(CookieManager cookieManager, WebStorage webStorage, ServiceDef def, String[] origins, StringBuilder problems, StringBuilder done, String label) {
        for (int i = 0; i < origins.length; i++) {
            String origin = origins[i];
            try {
                webStorage.deleteOrigin(origin);
                done.append("storage ").append(origin).append(" di ").append(label).append("; ");
            } catch (Throwable t) {
                problems.append("storage ").append(origin).append(" di ").append(label).append(" gagal (").append(t.getClass().getSimpleName()).append("); ");
            }
            try {
                // Origin pertama adalah origin layanan itu sendiri — pakai URL
                // layanan lengkap supaya cookie dengan Path dalam (mis. /app)
                // ikut terlihat oleh getCookie(); origin autentikasi pakai "/".
                String cookieUrl = i == 0 ? def.getUrl() : origin + "/";
                int expired = expireCookiesForOrigin(cookieManager, cookieUrl);
                done.append(expired).append(" cookie di-expire di ").append(origin).append(" (").append(label).append("); ");
            } catch (Throwable t) {
                problems.append("cookie ").append(origin).append(" di ").append(label).append(" gagal (").append(t.getClass().getSimpleName()).append("); ");
            }
        }
        try {
            cookieManager.flush();
        } catch (Throwable t) {
            problems.append("flush cookie di ").append(label).append(" gagal (").append(t.getClass().getSimpleName()).append("); ");
        }
    }

    // Expire semua cookie yang terlihat untuk cookieUrl — bukan hanya Path=/:
    // tiap nama cookie di-expire untuk tiap prefix path URL-nya, masing-masing
    // dalam tiga varian domain (host-only, Domain=host, Domain=.host), karena
    // cookie host-only tidak terhapus oleh varian Domain dan sebaliknya.
    // Mengembalikan jumlah nama cookie yang di-expire. getCookie() hanya
    // mengembalikan cookie yang cocok dengan URL ini — cookie dengan Path yang
    // bukan prefix path URL ini tidak terlihat dan tidak bisa dihapus lewat API
    // publik (dicatat sebagai batasan, bukan diklaim beres).
    private static int expireCookiesForOrigin(CookieManager cookieManager, String cookieUrl) {
        String header = cookieManager.getCookie(cookieUrl);
        if (header == null || StringsKt.isBlank(header)) {
            return 0;
        }
        Uri uri = Uri.parse(cookieUrl);
        String host = uri.getHost();
        LinkedHashSet<String> names = new LinkedHashSet<>();
        for (String part : header.split(";")) {
            String name = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(part, "=", (String) null, 2, (Object) null)).toString();
            if (name.length() > 0) {
                names.add(name);
            }
        }
        // Prefix path: "/a/b/c" -> "/", "/a", "/a/b", "/a/b/c".
        ArrayList<String> paths = new ArrayList<>();
        paths.add("/");
        String path = uri.getPath();
        if (path != null && path.length() > 1) {
            String[] segments = path.split("/");
            StringBuilder prefix = new StringBuilder();
            for (String seg : segments) {
                if (seg.length() == 0) {
                    continue;
                }
                prefix.append("/").append(seg);
                paths.add(prefix.toString());
            }
        }
        String expiry = "Expires=Thu, 01 Jan 1970 00:00:00 GMT";
        for (String name : names) {
            for (String p : paths) {
                cookieManager.setCookie(cookieUrl, name + "=; " + expiry + "; Path=" + p);
                if (host != null) {
                    cookieManager.setCookie(cookieUrl, name + "=; " + expiry + "; Domain=" + host + "; Path=" + p);
                    cookieManager.setCookie(cookieUrl, name + "=; " + expiry + "; Domain=." + host + "; Path=" + p);
                }
            }
        }
        return names.size();
    }

    // Bersihkan cache HTTP aplikasi. Perlu instance WebView; pakai WebView hidup
    // mana pun dari pool, atau buat sementara bila tidak ada yang hidup (mis.
    // layanan yang dihapus adalah satu-satunya). Mengembalikan false bila tidak
    // ada WebView yang bisa dipakai.
    private final boolean clearAppCache() {
        WebView webView = null;
        for (String id : getPool().getRuntimes().keySet()) {
            webView = getPool().webViewOf(id);
            if (webView != null) {
                break;
            }
        }
        boolean temp = false;
        if (webView == null) {
            webView = new WebView(this);
            temp = true;
        }
        try {
            webView.clearCache(true);
            return true;
        } finally {
            if (temp) {
                webView.destroy();
            }
        }
    }

    // FIX T2: bersihkan cache untuk PROFIL layanan itu — cache HTTP hidup
    // di direktori data profil, jadi clearCache pada WebView profil lain
    // tidak membersihkan cache profil ini. Pakai WebView sementara yang
    // dikaitkan ke profil layanan (dibuat lalu di-destroy; tidak pernah
    // memuat konten). Bila MULTI_PROFILE tidak didukung, pakai jalur lama
    // (clearAppCache) karena cache memang di profil default.
    // Batasan yang disadari: perilaku clearCache per-profil tidak bisa
    // dipastikan tanpa perangkat — dokumentasi Android menyebut cache
    // "per-aplikasi", tetapi Chromium menyimpan cache per profil.
    private final boolean clearAppCacheForProfile(String serviceId) {
        String profileName = ServiceProfilePolicy.profileNameFor(serviceId);
        if (profileName != null && ServiceProfilePolicy.isMultiProfileSupported()) {
            WebView temp = null;
            try {
                temp = new WebView(this);
                WebViewCompat.setProfile(temp, profileName);
                temp.clearCache(true);
                return true;
            } catch (Throwable t) {
                getPool().log("layanan", "Cache profil " + profileName + " gagal dibersihkan (" + t.getClass().getSimpleName() + ") — coba jalur cache aplikasi.");
            } finally {
                if (temp != null) {
                    temp.destroy();
                }
            }
        }
        return clearAppCache();
    }

    private final void rebuildPool() {
        WebViewPoolManager pool = getPool();
        FrameLayout frameLayout = this.webContainer;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webContainer");
            frameLayout = null;
        }
        pool.detachCurrent(frameLayout);
        Iterator it = CollectionsKt.toList(pool.getRuntimes().keySet()).iterator();
        while (it.hasNext()) {
            WebView webViewWebViewOf = pool.webViewOf((String) it.next());
            if (webViewWebViewOf != null) {
                webViewWebViewOf.destroy();
            }
        }
        FrameLayout frameLayout3 = this.webContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webContainer");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.removeAllViews();
        setPool(createPool());
    }
}
