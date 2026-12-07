// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ClearKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$MainActivityKt {
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();

    /* JADX INFO: renamed from: lambda$-1988619588, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f55lambda$1988619588 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1988619588, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1988619588$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$507377317 = (Function3) ComposableLambdaKt.composableLambdaInstance(507377317, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_507377317$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-297037948, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f63lambda$297037948 = (Function3) ComposableLambdaKt.composableLambdaInstance(-297037948, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__297037948$lambda$2((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1162294803, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f46lambda$1162294803 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1162294803, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda26
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1162294803$lambda$3((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2019777932, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f59lambda$2019777932 = (Function2) ComposableLambdaKt.composableLambdaInstance(-2019777932, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda38
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__2019777932$lambda$4((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1219242379, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f48lambda$1219242379 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1219242379, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda50
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1219242379$lambda$5((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1711042634, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f53lambda$1711042634 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1711042634, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda52
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1711042634$lambda$6((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2112060961, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f61lambda$2112060961 = (Function2) ComposableLambdaKt.composableLambdaInstance(-2112060961, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda53
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__2112060961$lambda$7((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1290646895 = (Function3) ComposableLambdaKt.composableLambdaInstance(1290646895, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda54
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1290646895$lambda$8((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1999092697, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f57lambda$1999092697 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1999092697, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda56
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1999092697$lambda$9((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-446509159, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f66lambda$446509159 = (Function3) ComposableLambdaKt.composableLambdaInstance(-446509159, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__446509159$lambda$10((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1706021776 = (Function3) ComposableLambdaKt.composableLambdaInstance(1706021776, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1706021776$lambda$11((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2122437739 = (Function3) ComposableLambdaKt.composableLambdaInstance(2122437739, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_2122437739$lambda$12((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1768157660 = (Function3) ComposableLambdaKt.composableLambdaInstance(1768157660, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda44
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1768157660$lambda$13((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1356699352 = (Function3) ComposableLambdaKt.composableLambdaInstance(1356699352, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda55
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1356699352$lambda$14((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1592774122, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f52lambda$1592774122 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1592774122, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda57
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1592774122$lambda$15((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-93062713, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f71lambda$93062713 = (Function3) ComposableLambdaKt.composableLambdaInstance(-93062713, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda58
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__93062713$lambda$16((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1018710359 = (Function3) ComposableLambdaKt.composableLambdaInstance(1018710359, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda59
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1018710359$lambda$17((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1840458892 = (Function3) ComposableLambdaKt.composableLambdaInstance(1840458892, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda60
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1840458892$lambda$18((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$803448491 = (Function3) ComposableLambdaKt.composableLambdaInstance(803448491, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_803448491$lambda$19((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1557544959, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f51lambda$1557544959 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1557544959, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1557544959$lambda$20((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1789370371 = (Function3) ComposableLambdaKt.composableLambdaInstance(1789370371, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1789370371$lambda$21((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1490195225 = (Function2) ComposableLambdaKt.composableLambdaInstance(1490195225, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1490195225$lambda$22((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$397284381 = (Function3) ComposableLambdaKt.composableLambdaInstance(397284381, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_397284381$lambda$23((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-225670452, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f62lambda$225670452 = (Function2) ComposableLambdaKt.composableLambdaInstance(-225670452, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__225670452$lambda$24((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2016037885, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f58lambda$2016037885 = (Function2) ComposableLambdaKt.composableLambdaInstance(-2016037885, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__2016037885$lambda$25((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$196378052 = (Function2) ComposableLambdaKt.composableLambdaInstance(196378052, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_196378052$lambda$26((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2025303714 = (Function3) ComposableLambdaKt.composableLambdaInstance(2025303714, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_2025303714$lambda$27((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-199855724, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f56lambda$199855724 = (Function3) ComposableLambdaKt.composableLambdaInstance(-199855724, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__199855724$lambda$28((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$912301984 = (Function3) ComposableLambdaKt.composableLambdaInstance(912301984, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_912301984$lambda$29((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$847023675 = (Function2) ComposableLambdaKt.composableLambdaInstance(847023675, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_847023675$lambda$30((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1671280651 = (Function2) ComposableLambdaKt.composableLambdaInstance(1671280651, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1671280651$lambda$31((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1079146252, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f44lambda$1079146252 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1079146252, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1079146252$lambda$32((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1967183789, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f54lambda$1967183789 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1967183789, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1967183789$lambda$33((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1338128140 = (Function3) ComposableLambdaKt.composableLambdaInstance(1338128140, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1338128140$lambda$34((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1430000147 = (Function2) ComposableLambdaKt.composableLambdaInstance(1430000147, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1430000147$lambda$35((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1613596796 = (Function2) ComposableLambdaKt.composableLambdaInstance(1613596796, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1613596796$lambda$36((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1110135717, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f45lambda$1110135717 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1110135717, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda23
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1110135717$lambda$37((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$608469584 = (Function2) ComposableLambdaKt.composableLambdaInstance(608469584, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda24
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_608469584$lambda$38((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$193840244 = (Function3) ComposableLambdaKt.composableLambdaInstance(193840244, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda25
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_193840244$lambda$39((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1018816163, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f43lambda$1018816163 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1018816163, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda27
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1018816163$lambda$40((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2086515735, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f60lambda$2086515735 = (Function3) ComposableLambdaKt.composableLambdaInstance(-2086515735, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda28
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__2086515735$lambda$41((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-998781075, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f73lambda$998781075 = (Function3) ComposableLambdaKt.composableLambdaInstance(-998781075, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda29
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__998781075$lambda$42((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1428439381, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f50lambda$1428439381 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1428439381, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda30
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1428439381$lambda$43((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$748947635 = (Function2) ComposableLambdaKt.composableLambdaInstance(748947635, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda31
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_748947635$lambda$44((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$161348692 = (Function3) ComposableLambdaKt.composableLambdaInstance(161348692, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda32
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_161348692$lambda$45((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$959757905 = (Function2) ComposableLambdaKt.composableLambdaInstance(959757905, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda34
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_959757905$lambda$46((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-811973711, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f69lambda$811973711 = (Function2) ComposableLambdaKt.composableLambdaInstance(-811973711, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda35
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__811973711$lambda$47((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1767394994 = (Function2) ComposableLambdaKt.composableLambdaInstance(1767394994, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda36
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1767394994$lambda$48((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1178036195, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f47lambda$1178036195 = (Function3) ComposableLambdaKt.composableLambdaInstance(-1178036195, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda37
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__1178036195$lambda$49((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1288414531, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f49lambda$1288414531 = (Function2) ComposableLambdaKt.composableLambdaInstance(-1288414531, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda39
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__1288414531$lambda$50((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1002854878 = (Function3) ComposableLambdaKt.composableLambdaInstance(1002854878, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda40
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1002854878$lambda$51((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1270698041 = (Function2) ComposableLambdaKt.composableLambdaInstance(1270698041, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda41
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda_1270698041$lambda$52((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-428123766, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f65lambda$428123766 = (Function3) ComposableLambdaKt.composableLambdaInstance(-428123766, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda42
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__428123766$lambda$53((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-361921620, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f64lambda$361921620 = (Function2) ComposableLambdaKt.composableLambdaInstance(-361921620, false, new Function2() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda43
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MainActivityKt.lambda__361921620$lambda$54((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1450540075 = (Function3) ComposableLambdaKt.composableLambdaInstance(1450540075, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda45
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1450540075$lambda$55((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1102351881 = (Function3) ComposableLambdaKt.composableLambdaInstance(1102351881, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda46
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda_1102351881$lambda$56((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-893429830, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f70lambda$893429830 = (Function3) ComposableLambdaKt.composableLambdaInstance(-893429830, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda47
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__893429830$lambda$57((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-951068100, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f72lambda$951068100 = (Function3) ComposableLambdaKt.composableLambdaInstance(-951068100, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda48
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__951068100$lambda$58((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-480090387, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f67lambda$480090387 = (Function3) ComposableLambdaKt.composableLambdaInstance(-480090387, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda49
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__480090387$lambda$59((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-606822915, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f68lambda$606822915 = (Function3) ComposableLambdaKt.composableLambdaInstance(-606822915, false, new Function3() { // from class: id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt$$ExternalSyntheticLambda51
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$MainActivityKt.lambda__606822915$lambda$60((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1018816163$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7602getLambda$1018816163$app() {
        return f43lambda$1018816163;
    }

    /* JADX INFO: renamed from: getLambda$-1079146252$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7603getLambda$1079146252$app() {
        return f44lambda$1079146252;
    }

    /* JADX INFO: renamed from: getLambda$-1110135717$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7604getLambda$1110135717$app() {
        return f45lambda$1110135717;
    }

    /* JADX INFO: renamed from: getLambda$-1162294803$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7605getLambda$1162294803$app() {
        return f46lambda$1162294803;
    }

    /* JADX INFO: renamed from: getLambda$-1178036195$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7606getLambda$1178036195$app() {
        return f47lambda$1178036195;
    }

    /* JADX INFO: renamed from: getLambda$-1219242379$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7607getLambda$1219242379$app() {
        return f48lambda$1219242379;
    }

    /* JADX INFO: renamed from: getLambda$-1288414531$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7608getLambda$1288414531$app() {
        return f49lambda$1288414531;
    }

    /* JADX INFO: renamed from: getLambda$-1428439381$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7609getLambda$1428439381$app() {
        return f50lambda$1428439381;
    }

    /* JADX INFO: renamed from: getLambda$-1557544959$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7610getLambda$1557544959$app() {
        return f51lambda$1557544959;
    }

    /* JADX INFO: renamed from: getLambda$-1592774122$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7611getLambda$1592774122$app() {
        return f52lambda$1592774122;
    }

    /* JADX INFO: renamed from: getLambda$-1711042634$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7612getLambda$1711042634$app() {
        return f53lambda$1711042634;
    }

    /* JADX INFO: renamed from: getLambda$-1967183789$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7613getLambda$1967183789$app() {
        return f54lambda$1967183789;
    }

    /* JADX INFO: renamed from: getLambda$-1988619588$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7614getLambda$1988619588$app() {
        return f55lambda$1988619588;
    }

    /* JADX INFO: renamed from: getLambda$-199855724$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7615getLambda$199855724$app() {
        return f56lambda$199855724;
    }

    /* JADX INFO: renamed from: getLambda$-1999092697$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7616getLambda$1999092697$app() {
        return f57lambda$1999092697;
    }

    /* JADX INFO: renamed from: getLambda$-2016037885$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7617getLambda$2016037885$app() {
        return f58lambda$2016037885;
    }

    /* JADX INFO: renamed from: getLambda$-2019777932$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7618getLambda$2019777932$app() {
        return f59lambda$2019777932;
    }

    /* JADX INFO: renamed from: getLambda$-2086515735$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7619getLambda$2086515735$app() {
        return f60lambda$2086515735;
    }

    /* JADX INFO: renamed from: getLambda$-2112060961$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7620getLambda$2112060961$app() {
        return f61lambda$2112060961;
    }

    /* JADX INFO: renamed from: getLambda$-225670452$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7621getLambda$225670452$app() {
        return f62lambda$225670452;
    }

    /* JADX INFO: renamed from: getLambda$-297037948$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7622getLambda$297037948$app() {
        return f63lambda$297037948;
    }

    /* JADX INFO: renamed from: getLambda$-361921620$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7623getLambda$361921620$app() {
        return f64lambda$361921620;
    }

    /* JADX INFO: renamed from: getLambda$-428123766$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7624getLambda$428123766$app() {
        return f65lambda$428123766;
    }

    /* JADX INFO: renamed from: getLambda$-446509159$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7625getLambda$446509159$app() {
        return f66lambda$446509159;
    }

    /* JADX INFO: renamed from: getLambda$-480090387$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7626getLambda$480090387$app() {
        return f67lambda$480090387;
    }

    /* JADX INFO: renamed from: getLambda$-606822915$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7627getLambda$606822915$app() {
        return f68lambda$606822915;
    }

    /* JADX INFO: renamed from: getLambda$-811973711$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7628getLambda$811973711$app() {
        return f69lambda$811973711;
    }

    /* JADX INFO: renamed from: getLambda$-893429830$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7629getLambda$893429830$app() {
        return f70lambda$893429830;
    }

    /* JADX INFO: renamed from: getLambda$-93062713$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7630getLambda$93062713$app() {
        return f71lambda$93062713;
    }

    /* JADX INFO: renamed from: getLambda$-951068100$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7631getLambda$951068100$app() {
        return f72lambda$951068100;
    }

    /* JADX INFO: renamed from: getLambda$-998781075$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7632getLambda$998781075$app() {
        return f73lambda$998781075;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1002854878$app() {
        return lambda$1002854878;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1018710359$app() {
        return lambda$1018710359;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1102351881$app() {
        return lambda$1102351881;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1270698041$app() {
        return lambda$1270698041;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1290646895$app() {
        return lambda$1290646895;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1338128140$app() {
        return lambda$1338128140;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1356699352$app() {
        return lambda$1356699352;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1430000147$app() {
        return lambda$1430000147;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1450540075$app() {
        return lambda$1450540075;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1490195225$app() {
        return lambda$1490195225;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$161348692$app() {
        return lambda$161348692;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1613596796$app() {
        return lambda$1613596796;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1671280651$app() {
        return lambda$1671280651;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1706021776$app() {
        return lambda$1706021776;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1767394994$app() {
        return lambda$1767394994;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1768157660$app() {
        return lambda$1768157660;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1789370371$app() {
        return lambda$1789370371;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1840458892$app() {
        return lambda$1840458892;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$193840244$app() {
        return lambda$193840244;
    }

    public final Function2<Composer, Integer, Unit> getLambda$196378052$app() {
        return lambda$196378052;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2025303714$app() {
        return lambda$2025303714;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2122437739$app() {
        return lambda$2122437739;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$397284381$app() {
        return lambda$397284381;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$507377317$app() {
        return lambda$507377317;
    }

    public final Function2<Composer, Integer, Unit> getLambda$608469584$app() {
        return lambda$608469584;
    }

    public final Function2<Composer, Integer, Unit> getLambda$748947635$app() {
        return lambda$748947635;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$803448491$app() {
        return lambda$803448491;
    }

    public final Function2<Composer, Integer, Unit> getLambda$847023675$app() {
        return lambda$847023675;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$912301984$app() {
        return lambda$912301984;
    }

    public final Function2<Composer, Integer, Unit> getLambda$959757905$app() {
        return lambda$959757905;
    }

    static final Unit lambda__1988619588$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1052@46606L54:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1988619588, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1988619588.<anonymous> (MainActivity.kt:1052)");
            }
            TextKt.TextNvy7gAk("Muat Ulang", SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 54, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_507377317$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1062@47100L56:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(507377317, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$507377317.<anonymous> (MainActivity.kt:1062)");
            }
            TextKt.TextNvy7gAk("Senyap 1 Jam", SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 54, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__297037948$lambda$2(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1071@47473L51:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-297037948, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-297037948.<anonymous> (MainActivity.kt:1071)");
            }
            TextKt.TextNvy7gAk("Setting", SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 54, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2019777932$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1331@57173L18:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019777932, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-2019777932.<anonymous> (MainActivity.kt:1331)");
            }
            TextKt.TextNvy7gAk("Sodium App", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1219242379$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1337@57466L786:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219242379, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1219242379.<anonymous> (MainActivity.kt:1337)");
            }
            TextKt.TextNvy7gAk("Versi 0.7.3 — spike jalur Kotlin untuk Sodium Android.\n\nSodium App membuka layanan web favoritmu — WhatsApp, Instagram, situs apa pun — dari satu tempat, masing-masing dengan WebView dan sesinya sendiri. Ketuk tombol logo melayang untuk membuka drawer layanan; dari Kelola Layanan kamu bisa mengurutkan layanan, mengganti ikonnya, mengecualikannya dari eviksi (pin), dan menonaktifkannya tanpa menghapus data dan sesinya.\n\nIni aplikasi uji (spike), bukan produk final.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1162294803$lambda$3(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1353@58336L13:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1162294803, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1162294803.<anonymous> (MainActivity.kt:1353)");
            }
            TextKt.TextNvy7gAk("Tutup", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1711042634$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1749@74689L39,1748@74652L319:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1711042634, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1711042634.<anonymous> (MainActivity.kt:1748)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.sodium_icon, composer, 0), (String) null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, composer, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2112060961$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1870@79170L20:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2112060961, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-2112060961.<anonymous> (MainActivity.kt:1870)");
            }
            TextKt.TextNvy7gAk("Cari layanan", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1290646895$lambda$8(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1902@80630L10,1900@80531L198:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1290646895, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1290646895.<anonymous> (MainActivity.kt:1900)");
            }
            TextKt.TextNvy7gAk("Buka Kelola Layanan", null, 0L, null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 1572870, 0, 131006);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1999092697$lambda$9(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C1949@82342L10,1947@82271L154:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999092697, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1999092697.<anonymous> (MainActivity.kt:1947)");
            }
            TextKt.TextNvy7gAk("Setting", null, 0L, null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), composer, 1572870, 0, 131006);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__446509159$lambda$10(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2163@89870L14:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-446509159, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-446509159.<anonymous> (MainActivity.kt:2163)");
            }
            TextKt.TextNvy7gAk("Lewati", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1706021776$lambda$11(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2164@89937L16:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1706021776, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1706021776.<anonymous> (MainActivity.kt:2164)");
            }
            TextKt.TextNvy7gAk("Mengerti", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2122437739$lambda$12(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C2376@96526L73:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2122437739, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$2122437739.<anonymous> (MainActivity.kt:2376)");
            }
            TextKt.TextNvy7gAk("+  Tambah layanan", null, 0L, null, TextUnitKt.getSp(16), null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1768157660$lambda$13(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2389@97188L15:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1768157660, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1768157660.<anonymous> (MainActivity.kt:2389)");
            }
            TextKt.TextNvy7gAk("Tentang", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1356699352$lambda$14(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C2444@98903L133:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1356699352, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1356699352.<anonymous> (MainActivity.kt:2444)");
            }
            TextKt.TextNvy7gAk("Kelola Layanan", null, 0L, null, TextUnitKt.getSp(16), null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1592774122$lambda$15(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C2462@99580L133:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1592774122, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1592774122.<anonymous> (MainActivity.kt:2462)");
            }
            TextKt.TextNvy7gAk("Tambah layanan", null, 0L, null, TextUnitKt.getSp(16), null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__93062713$lambda$16(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2474@99995L15:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93062713, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-93062713.<anonymous> (MainActivity.kt:2474)");
            }
            TextKt.TextNvy7gAk("Tentang", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1018710359$lambda$17(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2532@101756L17:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1018710359, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1018710359.<anonymous> (MainActivity.kt:2532)");
            }
            TextKt.TextNvy7gAk("← Kembali", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1840458892$lambda$18(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C2592@104336L29,2595@104461L10,2596@104526L11,2593@104382L191,2598@104590L29:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1840458892, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1840458892.<anonymous> (MainActivity.kt:2592)");
            }
            SpacerKt.Spacer(SizeKt.height3ABfNKs(Modifier.Companion, Dp.constructorimpl(8.0f)), composer, 6);
            TextKt.TextNvy7gAk("POPULER", null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.height3ABfNKs(Modifier.Companion, Dp.constructorimpl(4.0f)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_803448491$lambda$19(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C2657@107178L30:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803448491, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$803448491.<anonymous> (MainActivity.kt:2657)");
            }
            SpacerKt.Spacer(SizeKt.height3ABfNKs(Modifier.Companion, Dp.constructorimpl(16.0f)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1490195225$lambda$22(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C2684@108215L39:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1490195225, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1490195225.<anonymous> (MainActivity.kt:2684)");
            }
            TextKt.TextNvy7gAk("Label akun (mis. Toko, Pribadi)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1557544959$lambda$20(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2707@109103L19:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1557544959, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1557544959.<anonymous> (MainActivity.kt:2707)");
            }
            TextKt.TextNvy7gAk("Tambah akun", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1789370371$lambda$21(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2710@109233L13:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1789370371, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1789370371.<anonymous> (MainActivity.kt:2710)");
            }
            TextKt.TextNvy7gAk("Batal", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_397284381$lambda$23(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2748@110510L17:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(397284381, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$397284381.<anonymous> (MainActivity.kt:2748)");
            }
            TextKt.TextNvy7gAk("← Kembali", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__225670452$lambda$24(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C2766@111123L12:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225670452, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-225670452.<anonymous> (MainActivity.kt:2766)");
            }
            TextKt.TextNvy7gAk("Nama", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2016037885$lambda$25(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C2776@111491L33:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016037885, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-2016037885.<anonymous> (MainActivity.kt:2776)");
            }
            TextKt.TextNvy7gAk("Alamat (mis. situsku.com)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_196378052$lambda$26(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C2786@111884L47:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(196378052, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$196378052.<anonymous> (MainActivity.kt:2786)");
            }
            TextKt.TextNvy7gAk("Label akun (bebas, mis. Toko / Pribadi)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_2025303714$lambda$27(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C2850@114455L14:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2025303714, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$2025303714.<anonymous> (MainActivity.kt:2850)");
            }
            TextKt.TextNvy7gAk("Simpan", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__199855724$lambda$28(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C2892@115851L17:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-199855724, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-199855724.<anonymous> (MainActivity.kt:2892)");
            }
            TextKt.TextNvy7gAk("← Kembali", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_847023675$lambda$30(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3144@127425L21:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(847023675, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$847023675.<anonymous> (MainActivity.kt:3144)");
            }
            TextKt.TextNvy7gAk("Ganti layanan", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1671280651$lambda$31(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3158@128083L12:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1671280651, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1671280651.<anonymous> (MainActivity.kt:3158)");
            }
            TextKt.TextNvy7gAk("Nama", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1079146252$lambda$32(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3169@128514L18:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1079146252, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1079146252.<anonymous> (MainActivity.kt:3169)");
            }
            TextKt.TextNvy7gAk("Label akun", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1967183789$lambda$33(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3180@128947L14:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967183789, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1967183789.<anonymous> (MainActivity.kt:3180)");
            }
            TextKt.TextNvy7gAk("Alamat", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1338128140$lambda$34(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C3194@129575L10,3191@129429L190:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338128140, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1338128140.<anonymous> (MainActivity.kt:3191)");
            }
            TextKt.TextNvy7gAk("Ikon layanan", null, 0L, null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 1572870, 0, 131006);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1430000147$lambda$35(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3239@131736L13:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1430000147, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1430000147.<anonymous> (MainActivity.kt:3239)");
            }
            TextKt.TextNvy7gAk("Huruf", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1613596796$lambda$36(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3244@131993L14:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1613596796, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1613596796.<anonymous> (MainActivity.kt:3244)");
            }
            TextKt.TextNvy7gAk("Gambar", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1110135717$lambda$37(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3249@132253L15:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1110135717, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1110135717.<anonymous> (MainActivity.kt:3249)");
            }
            TextKt.TextNvy7gAk("Favicon", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_608469584$lambda$38(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C3258@132616L32:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(608469584, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$608469584.<anonymous> (MainActivity.kt:3258)");
            }
            TextKt.TextNvy7gAk("Inisial tile (1–2 huruf)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_193840244$lambda$39(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3372@138369L11,3370@138247L232:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(193840244, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$193840244.<anonymous> (MainActivity.kt:3370)");
            }
            TextKt.TextNvy7gAk("Lepas gambar (pakai huruf)", null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError0d7_KjU(), null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572870, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1018816163$lambda$40(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3402@139647L18:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1018816163, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1018816163.<anonymous> (MainActivity.kt:3402)");
            }
            TextKt.TextNvy7gAk("Atur ulang", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2086515735$lambda$41(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3499@144019L11,3497@143917L204:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2086515735, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-2086515735.<anonymous> (MainActivity.kt:3497)");
            }
            TextKt.TextNvy7gAk("Hapus layanan…", null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError0d7_KjU(), null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572870, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_912301984$lambda$29(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3584@147996L13:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(912301984, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$912301984.<anonymous> (MainActivity.kt:3584)");
            }
            TextKt.TextNvy7gAk("Batal", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__998781075$lambda$42(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3641@150053L11,3639@149976L163:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-998781075, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-998781075.<anonymous> (MainActivity.kt:3639)");
            }
            TextKt.TextNvy7gAk("Hapus", null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError0d7_KjU(), null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572870, 0, 262074);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1428439381$lambda$43(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C3647@150237L13:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1428439381, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1428439381.<anonymous> (MainActivity.kt:3647)");
            }
            TextKt.TextNvy7gAk("Batal", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_748947635$lambda$44(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4340@180994L15:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(748947635, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$748947635.<anonymous> (MainActivity.kt:4340)");
            }
            TextKt.TextNvy7gAk("Setting", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_161348692$lambda$45(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C4343@181123L17:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(161348692, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$161348692.<anonymous> (MainActivity.kt:4343)");
            }
            TextKt.TextNvy7gAk("← Kembali", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__811973711$lambda$47(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4362@181782L20:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-811973711, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-811973711.<anonymous> (MainActivity.kt:4362)");
            }
            TextKt.TextNvy7gAk("Cari setelan", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1767394994$lambda$48(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4364@181858L137:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767394994, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1767394994.<anonymous> (MainActivity.kt:4364)");
            }
            IconKt.Iconww6aTOc(SearchKt.getSearch(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_959757905$lambda$46(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4372@182185L173:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(959757905, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$959757905.<anonymous> (MainActivity.kt:4372)");
            }
            IconKt.Iconww6aTOc(ClearKt.getClear(Icons.Filled.INSTANCE), "Hapus pencarian", (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1178036195$lambda$49(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C4502@188866L23:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1178036195, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1178036195.<anonymous> (MainActivity.kt:4502)");
            }
            TextKt.TextNvy7gAk("Hapus pencarian", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1270698041$lambda$52(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4527@189810L14:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1270698041, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1270698041.<anonymous> (MainActivity.kt:4527)");
            }
            TextKt.TextNvy7gAk("Senyap", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__428123766$lambda$53(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C4563@191324L153:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-428123766, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-428123766.<anonymous> (MainActivity.kt:4563)");
            }
            TextKt.TextNvy7gAk("Matikan Senyap", SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 54, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1288414531$lambda$50(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1288414531, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-1288414531.<anonymous> (MainActivity.kt:4571)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1002854878$lambda$51(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C4574@191711L13:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1002854878, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1002854878.<anonymous> (MainActivity.kt:4574)");
            }
            TextKt.TextNvy7gAk("Tutup", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__361921620$lambda$54(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C4603@192536L18:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-361921620, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-361921620.<anonymous> (MainActivity.kt:4603)");
            }
            TextKt.TextNvy7gAk("Diagnostik", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1450540075$lambda$55(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C4606@192668L17:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450540075, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1450540075.<anonymous> (MainActivity.kt:4606)");
            }
            TextKt.TextNvy7gAk("← Kembali", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1102351881$lambda$56(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C4631@193464L29,4632@193510L86:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1102351881, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$1102351881.<anonymous> (MainActivity.kt:4631)");
            }
            SpacerKt.Spacer(SizeKt.height3ABfNKs(Modifier.Companion, Dp.constructorimpl(4.0f)), composer, 6);
            TextKt.TextNvy7gAk("Dukungan fitur AndroidX WebKit", null, 0L, null, TextUnitKt.getSp(16), null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__893429830$lambda$57(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C4683@196040L21:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-893429830, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-893429830.<anonymous> (MainActivity.kt:4683)");
            }
            TextKt.TextNvy7gAk("Tanam Penanda", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__951068100$lambda$58(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C4687@196256L19:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-951068100, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-951068100.<anonymous> (MainActivity.kt:4687)");
            }
            TextKt.TextNvy7gAk("Cek Penanda", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__480090387$lambda$59(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C4701@196818L17:MainActivity.kt#w2tru3");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-480090387, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-480090387.<anonymous> (MainActivity.kt:4701)");
            }
            TextKt.TextNvy7gAk("Bersihkan", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__606822915$lambda$60(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C4710@197162L29:MainActivity.kt#w2tru3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606822915, i, -1, "id.sodium.spike.kotlin.ComposableSingletons$MainActivityKt.lambda$-606822915.<anonymous> (MainActivity.kt:4710)");
            }
            TextKt.TextNvy7gAk("Baca Ulang Diagnostik", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
