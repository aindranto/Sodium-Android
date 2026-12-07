// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1", f = "MainActivity.kt", i = {0, 0, 1, 1, 1}, l = {3528, 3545}, m = "invokeSuspend", n = {"finalMode", "bmp", "finalMode", "imageName", "oldImage"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
final class MainActivityKt$EditServiceDialog$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ServiceDef $def;
    final /* synthetic */ MutableState<Boolean> $desktopUa$delegate;
    final /* synthetic */ MutableState<Bitmap> $draftBitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $enabled$delegate;
    final /* synthetic */ MutableLongState $iconColor$delegate;
    final /* synthetic */ MutableIntState $iconHue$delegate;
    final /* synthetic */ MutableState<String> $iconMode$delegate;
    final /* synthetic */ MutableState<Boolean> $imageCleared$delegate;
    final /* synthetic */ MutableState<String> $label$delegate;
    final /* synthetic */ String $letters;
    final /* synthetic */ String $newName;
    final /* synthetic */ String $newUrl;
    final /* synthetic */ Function1<ServiceDef, Unit> $onSave;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ MutableLongState $tileColor$delegate;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$EditServiceDialog$1$1$1$1(ServiceDef serviceDef, Function1<? super ServiceDef, Unit> function1, String str, String str2, String str3, MutableState<String> mutableState, MutableState<Bitmap> mutableState2, Context context, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableLongState mutableLongState, MutableLongState mutableLongState2, MutableIntState mutableIntState, Continuation<? super MainActivityKt$EditServiceDialog$1$1$1$1> continuation) {
        super(2, (Continuation) continuation);
        this.$def = serviceDef;
        this.$onSave = (Function1<ServiceDef, Unit>) function1;
        this.$newName = str;
        this.$newUrl = str2;
        this.$letters = str3;
        this.$iconMode$delegate = mutableState;
        this.$draftBitmap$delegate = mutableState2;
        this.$context = context;
        this.$imageCleared$delegate = mutableState3;
        this.$saving$delegate = mutableState4;
        this.$label$delegate = mutableState5;
        this.$desktopUa$delegate = mutableState6;
        this.$enabled$delegate = mutableState7;
        this.$tileColor$delegate = mutableLongState;
        this.$iconColor$delegate = mutableLongState2;
        this.$iconHue$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return (Continuation<Unit>) (Object) new MainActivityKt$EditServiceDialog$1$1$1$1(this.$def, this.$onSave, this.$newName, this.$newUrl, this.$letters, this.$iconMode$delegate, this.$draftBitmap$delegate, this.$context, this.$imageCleared$delegate, this.$saving$delegate, this.$label$delegate, this.$desktopUa$delegate, this.$enabled$delegate, this.$tileColor$delegate, this.$iconColor$delegate, this.$iconHue$delegate, (Continuation) continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$EditServiceDialog$1$1$1$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x010c  */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r4 != r1) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Bitmap $bmp;
        final /* synthetic */ Context $context;
        final /* synthetic */ ServiceDef $def;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Bitmap bitmap, ServiceDef serviceDef, Continuation<? super AnonymousClass1> continuation) {
            super(2, (Continuation) continuation);
            this.$context = context;
            this.$bmp = bitmap;
            this.$def = serviceDef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return (Continuation<Unit>) (Object) new AnonymousClass1(this.$context, this.$bmp, this.$def, (Continuation) continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) (Object) create(coroutineScope, (Continuation) continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ServiceIconStore.INSTANCE.persist(this.$context, this.$bmp, this.$def.getId());
        }
    }

    /* JADX INFO: renamed from: id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$EditServiceDialog$1$1$1$1$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $oldImage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, (Continuation) continuation);
            this.$context = context;
            this.$oldImage = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return (Continuation<Unit>) (Object) new AnonymousClass2(this.$context, this.$oldImage, (Continuation) continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) (Object) create(coroutineScope, (Continuation) continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ServiceIconStore.INSTANCE.delete(this.$context, this.$oldImage);
            return Unit.INSTANCE;
        }
    }
}
