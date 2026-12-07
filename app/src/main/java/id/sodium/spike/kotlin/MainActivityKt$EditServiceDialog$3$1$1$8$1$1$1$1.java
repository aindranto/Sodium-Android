// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1", f = "MainActivity.kt", i = {}, l = {3310}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $draftBitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $faviconBusy$delegate;
    final /* synthetic */ MutableState<String> $iconMode$delegate;
    final /* synthetic */ MutableState<String> $iconMsg$delegate;
    final /* synthetic */ MutableState<Boolean> $imageCleared$delegate;
    final /* synthetic */ MutableState<String> $url$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Bitmap> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, Continuation<? super MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1> continuation) {
        super(2, (Continuation) continuation);
        this.$faviconBusy$delegate = mutableState;
        this.$iconMsg$delegate = mutableState2;
        this.$url$delegate = mutableState3;
        this.$draftBitmap$delegate = mutableState4;
        this.$imageCleared$delegate = mutableState5;
        this.$iconMode$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return (Continuation<Unit>) (Object) new MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1(this.$faviconBusy$delegate, this.$iconMsg$delegate, this.$url$delegate, this.$draftBitmap$delegate, this.$imageCleared$delegate, this.$iconMode$delegate, (Continuation) continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$EditServiceDialog$3$1$1$8$1$1$1$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MainActivityKt.EditServiceDialog$lambda$416(this.$faviconBusy$delegate, true);
            this.$iconMsg$delegate.setValue(null);
            this.label = 1;
            obj = FaviconFetcher.INSTANCE.fetch(ServiceTemplates.INSTANCE.normalizeUrl(MainActivityKt.EditServiceDialog$lambda$385(this.$url$delegate)), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        MainActivityKt.EditServiceDialog$lambda$416(this.$faviconBusy$delegate, false);
        if (bitmap == null) {
            this.$iconMode$delegate.setValue(IconModes.LETTERS);
            this.$iconMsg$delegate.setValue("Favicon tidak ditemukan untuk situs ini — ikon huruf dipakai.");
        } else {
            this.$draftBitmap$delegate.setValue(bitmap);
            MainActivityKt.EditServiceDialog$lambda$413(this.$imageCleared$delegate, false);
            this.$iconMsg$delegate.setValue("Favicon ditemukan dari situsnya — periksa pratinjau, lalu Simpan.");
        }
        return Unit.INSTANCE;
    }
}
